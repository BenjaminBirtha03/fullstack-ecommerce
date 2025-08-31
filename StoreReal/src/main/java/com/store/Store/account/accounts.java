package com.store.Store.account;

import jakarta.persistence.*;


@Entity
@Table(name = "accounts")
public class accounts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idacc;


    private String name;
    private String password;

    public accounts() {
    }

    public accounts(String name, String password) {
        this.name=name;
        this.password =password;
    }


    public Integer getId() {
        return idacc;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }





}
