package com.jwtutil.springsecuritypractice.repositories;


import com.jwtutil.springsecuritypractice.model.AppRole;
import com.jwtutil.springsecuritypractice.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(AppRole appRole);
}