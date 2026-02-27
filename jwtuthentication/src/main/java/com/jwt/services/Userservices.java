package com.jwt.services;


import com.jwt.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class Userservices {

    private List<User> store=new ArrayList<>();

    public Userservices(){

        store.add(new User(UUID.randomUUID().toString(),"Imram","imran@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(),"Amir","amir@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(),"Nalim","nalim@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(),"Sakib","sakib@gmail.com"));

    }

    public  List<User> getAllUser(){
        return  this.store;
    }


}
