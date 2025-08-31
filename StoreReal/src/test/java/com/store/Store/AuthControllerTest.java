//package com.store.Store;
//
//import com.store.Store.account.accounts;
//import com.store.Store.controller.AuthController;
//import com.store.Store.repository.AccountsRepository;
//import com.store.Store.token.TokenGenerator;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//
//@WebMvcTest(AuthController.class)
//public class AuthControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Mock
//    private TokenGenerator tokenGenerator;
//
//    @Mock
//    private AccountsRepository accountsRepository;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void testLogin_Success() throws Exception {
//        accounts mockAccount = new accounts();
//        mockAccount.setName("testUser");
//        mockAccount.setPassword("testPassword");
//        mockAccount.setId(1);
//
//        when(accountsRepository.findByName("testUser")).thenReturn(Optional.of(mockAccount));
//        when(tokenGenerator.generateToken("testUser", 1)).thenReturn("mockToken");
//
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/login")
//                        .param("name", "testUser")
//                        .param("password", "testPassword"))
//                .andExpect(MockMvcResultMatchers.status().isOk())
//                .andExpect(MockMvcResultMatchers.content().string("Login successful"))
//                .andDo(MockMvcResultHandlers.print());
//    }
//
//    @Test
//    void testLogin_Failure() throws Exception {
//        when(accountsRepository.findByName("testUser")).thenReturn(Optional.empty());
//
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/login")
//                        .param("name", "testUser")
//                        .param("password", "testPassword"))
//                .andExpect(MockMvcResultMatchers.status().isUnauthorized())
//                .andExpect(MockMvcResultMatchers.content().string("Invalid credentials"))
//                .andDo(MockMvcResultHandlers.print());
//    }
//}
