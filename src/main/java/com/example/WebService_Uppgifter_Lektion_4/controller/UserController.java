package com.example.WebService_Uppgifter_Lektion_4.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.example.WebService_Uppgifter_Lektion_4.model.User;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    public List <User> customUsers = new ArrayList<>();
    public UserController(){

        customUsers.add(new User(1,"eva", "321", true));
        customUsers.add(new User(2,"truls", "311", true));
        customUsers.add(new User(3,"omar", "322", true));
        customUsers.add(new User(4,"bill", "421", true));
    }



    @GetMapping("/user/{username}")

    public User getUser(@PathVariable String username){

        return new User(0, username,"123", true);
    }

    @DeleteMapping("/user/{username}")
    public User deleteUser(@PathVariable String username){

        User u = null;
        for (int i = 0; i < customUsers.size(); i++){

            if(customUsers.get(i).Username().equals(username)){
                u = customUsers.get(i);
            }
        }
        customUsers.remove(u);
        return u;
    }
}
