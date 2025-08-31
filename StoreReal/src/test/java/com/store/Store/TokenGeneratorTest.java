package com.store.Store;

import com.store.Store.token.TokenGenerator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TokenGeneratorTest {

    @Autowired
    private TokenGenerator tokenGenerator;

    @Test
    void testGenerateToken() {
        String token = tokenGenerator.generateToken("example", 1);
        assertNotNull(token, "Token sollte nicht null sein");
        //feel free to add here more assertions to test
    }

    @Test
    void testSomeOtherMethod() {
    }
}
