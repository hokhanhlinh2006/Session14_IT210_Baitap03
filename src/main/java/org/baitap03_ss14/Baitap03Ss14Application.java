package org.baitap03_ss14;

import com.example.service.FlashSaleService;

public class MainApp {

    public static void main(String[] args) {

        FlashSaleService service = new FlashSaleService();

        // Giả lập nhiều người mua cùng lúc
        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                service.buyProduct(1L, 1);
            }).start();
        }
    }
}
