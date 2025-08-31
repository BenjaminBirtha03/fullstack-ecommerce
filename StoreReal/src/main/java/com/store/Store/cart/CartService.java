package com.store.Store.cart;

import com.store.Store.product.Product;
import com.store.Store.repository.CartRepository;
import com.store.Store.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<Carts> getCartItems(Integer idacc) {
        return cartRepository.findByIdacc(idacc);
    }


    // NEW: liefert DTOs mit Produktname & -preis
    public List<CartItemDTO> getCartItemsDto(Integer idacc) {
        List<Carts> carts = cartRepository.findByIdacc(idacc);
        List<CartItemDTO> result = new ArrayList<>();

        for (Carts c : carts) {
            Optional<Product> pOpt = productRepository.findById(c.getIdproduct());
            if (pOpt.isPresent()) {
                var p = pOpt.get();
                result.add(new CartItemDTO(
                        p.getIdProduct(),
                        p.getName(),
                        p.getPrice(),
                        c.getQuantity(),
                        p.getMainImageUrl()
                ));
            }
        }
        return result;
    }




    public Carts addItemToCart(Integer idacc, Integer idproduct, Integer quantity) {

        Optional<Carts> existingCartItem = cartRepository.findByIdacc(idacc).stream()
                .filter(cart -> cart.getIdproduct().equals(idproduct))
                .findFirst();

        if (existingCartItem.isPresent()) {
            Carts cart = existingCartItem.get();
            cart.setQuantity(cart.getQuantity() + quantity);
            return cartRepository.save(cart);
        } else {
            Carts newCart = new Carts(idacc, idproduct, quantity);
            return cartRepository.save(newCart);
        }
    }

    public void removeItemFromCart(Integer idcart) {
        cartRepository.deleteById(idcart);
    }

    public void clearCart(Integer idacc) {
        List<Carts> cartItems = cartRepository.findByIdacc(idacc);
        cartRepository.deleteAll(cartItems);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
}
