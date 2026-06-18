package com.seoulmate.app.repository;

import com.seoulmate.app.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    List<AppUser> findByGenderNotIgnoreCase(String gender);
}
