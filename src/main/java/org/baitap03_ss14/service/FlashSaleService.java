package org.baitap03_ss14.service;

import com.example.config.HibernateUtils;
import com.example.entity.Order;
import com.example.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.persistence.LockModeType;

public class FlashSaleService {

    public void buyProduct(Long productId, int quantity) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, productId, LockModeType.PESSIMISTIC_WRITE);

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại!");
            }

            if (product.getStock() < quantity) {
                throw new RuntimeException("Hết hàng!");
            }

            product.setStock(product.getStock() - quantity);
            session.update(product);

            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(quantity);
            order.setStatus("SUCCESS");

            session.save(order);

            tx.commit();
            System.out.println("Mua thành công!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Hệ thống đang bận hoặc hết hàng!");
        } finally {
            session.close();
        }
    }
}