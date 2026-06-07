package services;

import entities.Sale;
import exceptions.InsufficientStockException;
import exceptions.ValidationException;
import exceptions.VideoGameNotFoundException;
import java.util.List;

public interface SaleService {
    Sale venderVideojuego(String title, int quantity)
            throws VideoGameNotFoundException, InsufficientStockException, ValidationException;
    List<Sale> getAllSales();
    double getTotalRevenue();
}
