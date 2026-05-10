package com.th3;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ProductCard extends VBox {
    private Product product;

    public ProductCard(Product p) {
        this.product = p;
        setSpacing(5);
        setPadding(new Insets(15));
        setPrefWidth(200);
        setPrefHeight(250);
        setSelected(false);

        Label nameLbl = new Label(p.getName());
        nameLbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nameLbl.setTextFill(Color.web("#333333"));

        Label noteLbl = new Label(p.getNote().replace("\n", " "));
        noteLbl.setFont(Font.font("Arial", 11));
        noteLbl.setTextFill(Color.GRAY);

        ImageView imgView = new ImageView(Helper.loadImage(p.getImagePath()));
        imgView.setFitWidth(170);
        imgView.setFitHeight(120);
        imgView.setPreserveRatio(true);
        
        HBox imgContainer = new HBox(imgView);
        imgContainer.setAlignment(Pos.CENTER);
        imgContainer.setPrefHeight(130);

        HBox bottomBox = new HBox();
        Label brandLbl = new Label(p.getBrand());
        brandLbl.setFont(Font.font("Arial", 12));
        brandLbl.setTextFill(Color.GRAY);
        
        Label priceLbl = new Label(p.getPrice());
        priceLbl.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        priceLbl.setTextFill(Color.web("#333333"));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        bottomBox.getChildren().addAll(brandLbl, spacer, priceLbl);
        bottomBox.setAlignment(Pos.BOTTOM_CENTER);

        getChildren().addAll(nameLbl, noteLbl, imgContainer, bottomBox);
    }

    public Product getProduct() {
        return product;
    }

    public void setSelected(boolean isSelected) {
        if (isSelected) {
            setStyle("-fx-background-color: #f0f4ff; -fx-border-color: #0056b3; -fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 10; -fx-cursor: hand;");
        } else {
            setStyle("-fx-background-color: #f5f5f5; -fx-border-color: transparent; -fx-border-width: 2; -fx-background-radius: 10; -fx-cursor: hand;");
        }
    }
}