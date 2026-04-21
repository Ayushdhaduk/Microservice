package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	 @Autowired
	 private UserRepository userRepository;
	 
	 
	 public User insert(User user) {
		 return userRepository.save(user);
	}
	 
	 public User update(User user) {
		 return userRepository.save(user);
	 }
	 
	 public User getById(Integer id) {
		 return userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found with id: " + id));
	 }
	 
	 public void deleteById(Integer id) {
		 userRepository.deleteById(id);
	 }
	 public List<User> selectall() {
		List<User> list = new ArrayList<>();
		userRepository.findAll().forEach(list::add);
		return list;
	}
	 
}
