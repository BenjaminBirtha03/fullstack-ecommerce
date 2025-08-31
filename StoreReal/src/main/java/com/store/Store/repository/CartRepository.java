package com.store.Store.repository;

import com.store.Store.cart.Carts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Carts, Integer> {
    List<Carts> findByIdacc(Integer idacc);
}
