package com.example.springsecurity.demo.service;

import com.example.springsecurity.demo.entity.User;
import com.example.springsecurity.demo.entity.UserPrincipal;
import com.example.springsecurity.demo.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailService implements UserDetailsService {
    //this class implement UserDetailsService joki ek interface he
    //springsecurtu wil call loadUserByUsername to fecth userdetails jb authentication karegi tab

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepo.findByUsername(username);
        if(user.isEmpty()){
            System.out.println("user not found");
            throw new UsernameNotFoundException("User not found b");
        }


        //directly user return ni krskte kyuki return type UserDetails he
        // solution - custom wrapper class userPricnicple joki userdetail ko implement kare
        return  new UserPrincipal(user.orElse(null));
    }
}
