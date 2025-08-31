package com.store.Store.UserDetailsService;

import com.store.Store.account.accounts;
import com.store.Store.repository.AccountsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AccountsRepository accountsRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //user retrieved from database based on username
        accounts account = accountsRepository.findByName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        //Return a UserDetails object
        return new org.springframework.security.core.userdetails.User(account.getName(), account.getPassword(), new ArrayList<>());
    }
}
