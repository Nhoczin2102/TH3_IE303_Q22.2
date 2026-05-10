package com.th3;

import javafx.scene.image.Image;
import java.io.InputStream;

public class Helper {
    public static Image loadImage(String path) {
        try {
            InputStream imageStream = Helper.class.getResourceAsStream(path);
            
            if (imageStream != null) {
                return new Image(imageStream);
            } else {
                System.out.println("Hệ thống không tìm thấy tài nguyên tại không gian hiện hành: " + path);
            }
        } catch (Exception e) {
            System.out.println("Lỗi nạp luồng dữ liệu: " + e.getMessage());
        }
        return null;
    }
}