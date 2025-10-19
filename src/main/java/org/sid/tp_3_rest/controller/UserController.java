package org.sid.tp_3_rest.controller;

import org.sid.tp_3_rest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.sid.tp_3_rest.service.UserService;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") Integer id){
        User user= userService.getUser(id);
        if(user!=null){
            return user;
        }
        return null;
    }
    @GetMapping("/users")
    public List<User> getUsers(){
        return userService.getUsers();
    }
    @PostMapping("adduser")
    public String addUtilisateur( @RequestBody User user){
        return userService.addUser(user);
    }
    @DeleteMapping("/deleteuser")
    public void SupprimerUser(@RequestParam("p") Integer id){
        userService.suppUser(id);
    }
    @PutMapping("/update/{p}")
    public String UpdateUser(@PathVariable int id,@RequestBody User user){
        return userService.updateUser(id,user);
    }
}