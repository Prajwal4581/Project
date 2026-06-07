package com.group.storeratingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.group.storeratingsystem.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}