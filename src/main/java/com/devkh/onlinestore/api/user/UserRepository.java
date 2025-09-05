package com.devkh.onlinestore.api.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    // SQL = SELECT * FROM users WHERE uuid = #{uuid}

    //JPQL = Jakarta or Java Persistent Query Language
    //JPQL is Spring Data feature for DAO implementation with SQL-concept
    //JPQL is based-on Entity
    //There are 2 ways for binding parameter

        // 1. ':' Named Binding parameter
        // 2. '?' Positional Binding parameter

    @Query("SELECT u FROM User AS u WHERE u.uuid = ?1")
    Optional<User> selectUserByUuid(String uuid);


    //Native SQL
    @Query(value = "SELECT  * FROM users WHERE uuid = ?1 AND is_deleted = ?2", nativeQuery = true)
    Optional<User> selectUserByUuidAndIsDeleted(String uuid,Boolean isDeleted);

    @Query("SELECT EXISTS (SELECT u FROM User AS u WHERE u.uuid = ?1)")
    Boolean   checkUserByUui(String uuid);
    @Modifying
    @Query("UPDATE User AS u SET u.isDeleted = :isDeleted WHERE u.uuid = :uuid")

    void updateIsDeletedStatusByUuid(String uuid,Boolean isDeleted);

    //Derived Query Method
    Boolean existsByUsernameAndIsDeletedFalse(String username);

    Boolean existsByEmailAndIsDeletedFalse(String email);
}
