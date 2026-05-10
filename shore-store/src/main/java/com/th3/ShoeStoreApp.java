package com.th3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class ShoeStoreApp extends Application {

    private List<ProductCard> cardComponents = new ArrayList<>();
    private ProductDetailPane detailPane;

    @Override
    public void start(Stage primaryStage) {
        List<Product> products = loadMockData();

        detailPane = new ProductDetailPane();
        TilePane gridPane = createCardGrid();

        for (Product product : products) {
            ProductCard card = new ProductCard(product);
            cardComponents.add(card);
            gridPane.getChildren().add(card);

            card.setOnMouseClicked(e -> handleCardSelection(card));
        }

        if (!cardComponents.isEmpty()) {
            handleCardSelection(cardComponents.get(0));
        }

        ScrollPane scrollPane = new ScrollPane(gridPane);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: white;");
        scrollPane.setPrefWidth(700);

        HBox root = new HBox(30);
        root.setPadding(new Insets(20));
        root.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
        root.getChildren().addAll(detailPane, scrollPane);

        Scene scene = new Scene(root, 1100, 600);
        primaryStage.setTitle("Adidas Shoe Store Enterprise Architecture");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleCardSelection(ProductCard selectedCard) {
        for (ProductCard c : cardComponents) {
            c.setSelected(false);
        }
        selectedCard.setSelected(true);
        detailPane.displayProduct(selectedCard.getProduct());
    }

    private TilePane createCardGrid() {
        TilePane gridPane = new TilePane();
        gridPane.setHgap(15);
        gridPane.setVgap(15);
        gridPane.setPrefColumns(3);
        gridPane.setAlignment(Pos.TOP_LEFT);
        return gridPane;
    }

    private List<Product> loadMockData() {
        List<Product> list = new ArrayList<>();
        list.add(new Product("4DFWD PULSE SHOES", "$160.00", "Adidas", "This product is excluded from all\npromotional discounts and offers.", "img1.png"));
        list.add(new Product("FORUM MID SHOES", "$100.00", "Adidas", "This product is excluded from...", "img2.png"));
        list.add(new Product("SUPERNOVA SHOES", "$150.00", "Adidas", "NMD City Stock 2", "img3.png"));
        list.add(new Product("4DFWD PULSE SHOES", "$160.00", "Adidas", "This product is excluded from...", "img4.png"));
        list.add(new Product("NMD CITY STOCK 2", "$120.00", "Adidas", "NMD City Stock 2", "img5.png"));
        list.add(new Product("4DFWD PULSE RED", "$160.00", "Adidas", "This product is excluded from...", "img6.png"));
        return list;
    }

    public static void main(String[] args) {
        launch(args);
    }
}