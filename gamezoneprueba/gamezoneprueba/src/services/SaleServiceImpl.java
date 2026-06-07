package services;

import entities.Sale;
import entities.VideoGame;
import exceptions.InsufficientStockException;
import exceptions.ValidationException;
import exceptions.VideoGameNotFoundException;
import interfaces.Sellable;
import repository.SaleRepository;
import repository.VideoGameRepository;

import java.util.List;

public class SaleServiceImpl implements SaleService {
    private final VideoGameRepository videoGameRepository;
    private final SaleRepository saleRepository;

    public SaleServiceImpl(VideoGameRepository videoGameRepository, SaleRepository saleRepository) {
        this.videoGameRepository = videoGameRepository;
        this.saleRepository = saleRepository;
    }

    @Override
    public synchronized Sale venderVideojuego(String title, int quantity)
            throws VideoGameNotFoundException, InsufficientStockException, ValidationException {
        if (title == null || title.trim().isEmpty()) {
            throw new ValidationException("El título del videojuego no puede estar vacío.");
        }
        if (quantity <= 0) {
            throw new ValidationException("La cantidad a vender debe ser mayor a 0.");
        }

        VideoGame game = videoGameRepository.getByTitle(title);
        if (game == null) {
            throw new VideoGameNotFoundException("El videojuego '" + title + "' no existe en el catálogo.");
        }

        if (game.getStock() < quantity) {
            throw new InsufficientStockException("Stock insuficiente para '" + game.getTitle() + "'. Stock disponible: " + game.getStock());
        }

        double unitPrice = game.calculateFinalPrice();

        if (game instanceof Sellable) {
            ((Sellable) game).sell(quantity);
        } else {
            game.setStock(game.getStock() - quantity);
        }

        try {
            videoGameRepository.update(game.getTitle(), game);
        } catch (VideoGameNotFoundException e) {
            throw new VideoGameNotFoundException("Error al actualizar el stock del videojuego: " + e.getMessage());
        }

        String saleId = "V-" + String.format("%03d", saleRepository.getAll().size() + 1);

        Sale sale = new Sale(saleId, game, quantity, unitPrice);
        saleRepository.add(sale);

        return sale;
    }

    @Override
    public List<Sale> getAllSales() {
        return saleRepository.getAll();
    }

    @Override
    public double getTotalRevenue() {
        double totalRevenue = 0.0;
        for (Sale s : saleRepository.getAll()) {
            totalRevenue += s.getTotal();
        }
        return totalRevenue;
    }
}
