package com.emmaalmer.WebService_Uppgifter_Lektion_5.controller;


import com.emmaalmer.WebService_Uppgifter_Lektion_5.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    public List<User> customUsers = new ArrayList<>();
    public UserController(){

        customUsers.add(new User(1,"eva", "321", true));
        customUsers.add(new User(2,"truls", "311", true));
        customUsers.add(new User(3,"omar", "322", true));
        customUsers.add(new User(4,"bill", "421", true));
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity <String> deleteUser (@PathVariable int id ){


        for (int i = 0; i < customUsers.size(); i++){

            if (customUsers.get(i).Id() == id){

                customUsers.remove(customUsers.get(i));

                return ResponseEntity.status(200).body("användare togs bort");
            }

        }

        return ResponseEntity.status(404).body("användare hittades inte");
    }
}
