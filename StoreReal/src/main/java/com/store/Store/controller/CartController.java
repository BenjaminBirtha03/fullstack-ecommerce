package com.store.Store.controller;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.store.Store.cart.CartItemDTO;
import com.store.Store.cart.Carts;
import com.store.Store.cart.CartService;
import com.store.Store.product.Product;
import com.store.Store.token.TokenGenerator;
import com.store.Store.token.ValidateToken;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ValidateToken validateToken;

    @Autowired
    private TokenGenerator tokenGenerator;


    @PostMapping("/items")
    public ResponseEntity<List<CartItemDTO>> getCartItemsDto(HttpServletRequest request) {
        String token = validateToken.resolveToken(request);
        if (token==null || !validateToken.validateToken(token)){
            //not logged in OR jwt expired
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Collections.emptyList());
        }

        DecodedJWT decodedJWT = tokenGenerator.verifyToken(token);
        int IdAcc = decodedJWT.getClaim("userId").asInt();
        return ResponseEntity.ok(cartService.getCartItemsDto(IdAcc));
    }

    // Add a cart Item (JWT)
    @PostMapping("/add")
    public ResponseEntity<String> addItemToCart(@RequestBody Carts carts, HttpServletRequest request) {
        String token = validateToken.resolveToken(request);
        if (token==null || !validateToken.validateToken(token)){
            //not logged in OR jwt expired
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("User not logged in");
        }

        DecodedJWT decodedJWT = tokenGenerator.verifyToken(token);
        int IdAcc = decodedJWT.getClaim("userId").asInt();
        cartService.addItemToCart(IdAcc, carts.getIdproduct(), carts.getQuantity());
        return ResponseEntity.ok("Item added to cart");
    }

    // Delete a cart Item
    @PostMapping("/remove")
    public ResponseEntity<String> removeItemFromCart(@RequestBody Carts carts) {
        cartService.removeItemFromCart(carts.getIdcart());
        return ResponseEntity.ok("Item removed from cart");
    }

    // Clear cart of User (JWT)
    @PostMapping("/clear")
    public ResponseEntity<String> clearCart(HttpServletRequest request) {
        String token = validateToken.resolveToken(request);
        if (token==null || !validateToken.validateToken(token)){
            //not logged in OR jwt expired
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("User not logged in.");
        }

        DecodedJWT decodedJWT = tokenGenerator.verifyToken(token);
        int IdAcc = decodedJWT.getClaim("userId").asInt();
        cartService.clearCart(IdAcc);
        return ResponseEntity.ok("Cart cleared");
    }

    //showAllPrdocuts
    @GetMapping("/allProducts")
    public ResponseEntity<List<Product>> allProducts(){
        return ResponseEntity.ok(cartService.getAllProducts());
    }

}
