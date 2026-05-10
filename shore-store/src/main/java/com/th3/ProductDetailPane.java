package com.th3;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class ProductDetailPane extends VBox {
    private ImageView imageView;
    private Label nameLbl, priceLbl, brandLbl, noteLbl;

    public ProductDetailPane() {
        setSpacing(10);
        setPrefWidth(350);
        setPadding(new Insets(10));

        imageView = new ImageView();
        imageView.setFitWidth(300);
        imageView.setFitHeight(250);
        imageView.setPreserveRatio(true);

        Separator separator = new Separator();

        nameLbl = new Label();
        nameLbl.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        nameLbl.setTextFill(Color.web("#333333"));

        priceLbl = new Label();
        priceLbl.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        priceLbl.setTextFill(Color.web("#333333"));

        brandLbl = new Label();
        brandLbl.setFont(Font.font("Arial", 14));
        brandLbl.setTextFill(Color.GRAY);

        noteLbl = new Label();
        noteLbl.setFont(Font.font("Arial", 12));
        noteLbl.setTextFill(Color.GRAY);
        noteLbl.setWrapText(true);

        getChildren().addAll(imageView, separator, nameLbl, priceLbl, brandLbl, noteLbl);
    }

    public void displayProduct(Product p) {
        nameLbl.setText(p.getName());
        priceLbl.setText(p.getPrice());
        brandLbl.setText(p.getBrand());
        noteLbl.setText(p.getNote());
        
        imageView.setImage(Helper.loadImage(p.getImagePath()));

        FadeTransition ft = new FadeTransition(Duration.millis(400), imageView);
        ft.setFromValue(0.0);
        ft.setToValue(1.0);
        ft.play();
    }
}