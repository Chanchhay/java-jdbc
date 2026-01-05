package co.istad.jdbc;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.modal.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.view.View;

import java.math.BigDecimal;
import java.util.List;

public class JdbcApp {
    public static void main(String[] args) {

        DatabaseConfig.init();
        ProductService productService = new ProductServiceImpl();

            View.printMenu();
            do {
                int menu = InputUtil.getInteger("Enter menu option: ");
                switch (menu) {
                    case 1 -> {
                        try {
                            List<Product> productList = productService.findAll();
                            View.printProductList(productList);
                        } catch (RuntimeException e) {
                            View.printHeader(e.getMessage());
                        }
                    }

                    case 3 -> {
                        String code = InputUtil.getText("Enter product code: ");
                        String name = InputUtil.getText("Enter product name: ");
                        BigDecimal price = InputUtil.getMoney("Enter product price: ");
                        Integer qty = InputUtil.getInteger("Enter product qty: ");
                        Product product = new Product(code, name, price, qty, true);

                        try {
                            productService.save(product);
                            View.printHeader("Product saved...");
                        } catch (RuntimeException e) {
                            System.out.println("Saved errored: " + e.getMessage());
                            throw new RuntimeException(e.getMessage());
                        }
                    }
                    case 0 -> {
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid input");
                }
            }while (true);


    }
}
