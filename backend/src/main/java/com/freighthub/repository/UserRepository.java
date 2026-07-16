package com.freighthub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.freighthub.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}