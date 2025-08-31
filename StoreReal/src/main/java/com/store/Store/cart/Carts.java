package com.store.Store.cart;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class Carts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idcart;

    private Integer idacc;
    private Integer idproduct;
    private Integer quantity;

    public Carts() {
    }

    public Carts(Integer idacc, Integer idproduct, Integer quantity) {
        this.idacc = idacc;
        this.idproduct = idproduct;
        this.quantity = quantity;
    }

    public Integer getIdcart() {
        return idcart;
    }

    public Integer getIdacc() {
        return idacc;
    }

    public void setIdacc(Integer idacc) {
        this.idacc = idacc;
    }

    public Integer getIdproduct() {
        return idproduct;
    }

    public void setIdproduct(Integer idproduct) {
        this.idproduct = idproduct;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
