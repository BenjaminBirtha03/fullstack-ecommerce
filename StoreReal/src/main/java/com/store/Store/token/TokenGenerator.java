package com.store.Store.token;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Base64;

@Component
public class TokenGenerator {

    private KeyPair keyPair;

    @PostConstruct
    public void init() {
        keyPairing();

    }

    private void keyPairing(){
        try {
            // read the Keystore of Classpath-Ressource
            ClassPathResource resource = new ClassPathResource("FILL_FILE"); //(e.g. "localhost.p12")
            InputStream inputStream = resource.getInputStream();

            // initialise the KeyStore
            KeyStore keyStore = KeyStore.getInstance("FILL_TYPE"); //(e.g. "PKCS12")
            keyStore.load(inputStream, "FILL_PASS".toCharArray()); // Pass for Keystore

            // read the key and the certificate from Keystore
            X509Certificate certificate = (X509Certificate) keyStore.getCertificate("FILL_ALIAS"); //(e.g. "localhost")
            PublicKey pubKey = certificate.getPublicKey();

            final Key privKey = keyStore.getKey("FILL_ALIAS", "FILL_PASS".toCharArray());  //(e.g. "localhost", "FILL_PASS")
            this.keyPair = new KeyPair(pubKey, (PrivateKey) privKey);


        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize KeyPair", e);
        }

    }


    public String generateToken(final String username, final Integer userId) {
        Algorithm algorithm = Algorithm.ECDSA256((ECPublicKey) keyPair.getPublic(), (ECPrivateKey) keyPair.getPrivate());
        return JWT.create()
                .withIssuer("auth0")
                .withClaim("username", username)
                .withClaim("userId", userId)
                .withKeyId(Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded()))
                .sign(algorithm);
    }


    public DecodedJWT verifyToken(String token) {
        Algorithm algorithm = Algorithm.ECDSA256((ECPublicKey) keyPair.getPublic(), (ECPrivateKey) keyPair.getPrivate());
        JWTVerifier verifier = JWT.require(algorithm)
                .withIssuer("auth0")
                .build();
        return verifier.verify(token);
    }

    public KeyPair getKeyPair() {
        return keyPair;
    }

    public int getUserId(){
        return 0;
    }
}
