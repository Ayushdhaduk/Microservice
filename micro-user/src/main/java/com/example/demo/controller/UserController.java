package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	
	@Autowired
    private UserService userService;

    @PostMapping
    public User insert(@RequestBody User user) {
        return userService.insert(user);
    }

    @PutMapping
    public User update(@RequestBody User user) {
        return userService.update(user);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        userService.deleteById(id);
        return "Deleted Successfully";
    }

    @GetMapping("/{id}")
    public User fetch(@PathVariable int id) {
        return userService.getById(id);
    }

    @GetMapping
    public List<User> fetchAll() {
        return userService.selectall();
    }
}
