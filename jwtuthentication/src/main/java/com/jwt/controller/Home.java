package com.jwt.controller;


 import com.jwt.entity.User;
 import com.jwt.services.Userservices;
 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.ui.Model;
 import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.RequestMapping;
 import org.springframework.web.bind.annotation.RestController;

 import java.util.List;

@RestController
@RequestMapping("/home")
  public class Home {

    @Autowired
    private Userservices userservices;
    @GetMapping("/welcome")
    public String welcomeO(){

     String text ="dfgns snefls  nsldf";
        return  "text";
    }


    @GetMapping("/index")
    public List<User> index1()  {


        return this.userservices.getAllUser();
    }

}