package com.example.graphql.service;

import com.example.graphql.entity.User;
import com.example.graphql.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public boolean saveUser(User user){
        try{
            userRepository.save(user);
            return true;
        }
        catch(Exception e){
            return false;
        }
    }
}
