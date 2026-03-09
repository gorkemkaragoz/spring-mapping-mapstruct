package com.gorkem.mapstruct.repo;

import com.gorkem.mapstruct.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}