package com.movie.services;

import com.movie.Entities.User;
import com.movie.convertor.UserConvertor;
import com.movie.exceptions.UserExist;
import com.movie.repositories.UserRepository;
import com.movie.request.UserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public String addUser(UserRequest userRequest){
        if (userRepository.findById(userRequest.getEmailId()) != null){
            try {
                throw new UserExist();
            } catch (UserExist e) {
                e.printStackTrace();
            }
        }
        User user = UserConvertor.userDtoToUser(userRequest);
        userRepository.save(user);

        return "User saved successfully.";
    }
}
