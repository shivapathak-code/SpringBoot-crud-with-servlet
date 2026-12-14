package org.example.service;

import org.example.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private static Map<Integer , User> userDB;

    public UserService() {
        userDB = new HashMap<>();
    }
    public static User createUser(User userReq)
    {
        userDB.put(userReq.getId() , userReq);
        return userReq;
    }



    public static List<User> getAllUsers()
    {
        return (List<User>) userDB.values();
    }
    public static User getUserById(Integer id)
    {
        return userDB.getOrDefault(id , null);
    }
}
