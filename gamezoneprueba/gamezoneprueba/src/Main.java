import repository.SaleRepository;
import repository.VideoGameRepository;
import services.SaleService;
import services.VideoGameService;
import services.SaleServiceImpl;
import services.VideoGameServiceImpl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        VideoGameRepository gameRepo = new VideoGameRepository();
        SaleRepository saleRepo = new SaleRepository();
        VideoGameService gameService = new VideoGameServiceImpl(gameRepo);
        SaleService saleService = new SaleServiceImpl(gameRepo, saleRepo);

        MainController controller = new MainController(gameService, saleService);
        controller.init(primaryStage);
    }
}