package com.jeanelbeainy.userregistration.Repositories;

import com.jeanelbeainy.userregistration.models.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AppUserRepository extends JpaRepository<AppUser, Integer> {
    AppUser findByEmail(String email);
}
