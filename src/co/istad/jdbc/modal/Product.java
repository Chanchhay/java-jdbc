package co.istad.jdbc.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private Integer id;
    private String code;
    private String name;
    private BigDecimal price;
    private Integer qty;
    private Boolean status;

    public Product(String code, String name, BigDecimal price, Integer qty, boolean b) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.status = b;
    }
}
