package com.devkh.onlinestore.api.user;

import com.devkh.onlinestore.api.user.web.NewUserDto;
import com.devkh.onlinestore.api.user.web.UpdateUserDto;
import com.devkh.onlinestore.api.user.web.UserDto;

public interface UserService {

    // Create a new User
    void createNew(NewUserDto createUserDto);

    // Update an exiting by user UUID
    void updateByUuid(String uuid, UpdateUserDto updateUserDto);

    // Find User by pagination and filter

    // Find a User by UUID
    UserDto findByUuid(String uuid);

    // Delete a User by UUID(Permanently)
    void deleteByUuid(String uuid);

    //Update status : is_deleted by UUID
    void updateIsDeletedByUuid(String uuid, Boolean isDeleted);

}
