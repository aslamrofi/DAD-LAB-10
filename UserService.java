package org.springdemo.lab10;


public interface UserService {
    void saveUser(UserDto userDto);
    User findUserByEmail(String email);
}
