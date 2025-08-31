package com.store.Store.product;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idproduct;

    private String name;

    private BigDecimal price;

    private Boolean in_stock = true;

    private String main_image_url;

    private String manufacturer_image_url;

    public Product() {}

    public Product(String name, Integer idproduct, BigDecimal price, Boolean in_stock, String main_image_url, String manufacturer_image_url) {
        this.name = name;
        this.idproduct = idproduct;
        this.price = price;
        this.in_stock = in_stock;
        this.main_image_url = main_image_url;
        this.manufacturer_image_url = manufacturer_image_url;
    }

    public Integer getIdProduct() { return idproduct; }
    public void setIdProduct(Integer idproduct) { this.idproduct = idproduct; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Boolean getInStock() { return in_stock; }
    public void setInStock(Boolean in_stock) { this.in_stock = in_stock; }

    public String getMainImageUrl() { return main_image_url; }
    public void setMainImageUrl(String main_image_url) { this.main_image_url = main_image_url; }

    public String getManufacturerImageUrl() { return manufacturer_image_url; }
    public void setManufacturerImageUrl(String manufacturer_image_url) { this.manufacturer_image_url = manufacturer_image_url; }
}