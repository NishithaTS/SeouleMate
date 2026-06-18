package com.seoulmate.app.repository;

import com.seoulmate.app.model.Interest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface InterestRepository extends JpaRepository<Interest, Long> {
    List<Interest> findByReceiverId(Long receiverId);
    List<Interest> findBySenderId(Long senderId);
    Optional<Interest> findBySenderIdAndReceiverId(Long senderId, Long receiverId);
}
