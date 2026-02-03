package com.niquow.task.dao;

import com.niquow.task.model.User;

import java.util.List;

public interface UserDao {
    public List<User> getUsersList();
    public void addUser(User user);
    public void updateUser(User user);
    public void removeUser(Long id);
    public User findUser(Long id);
}
