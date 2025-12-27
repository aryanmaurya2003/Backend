package com.project.cloudKeeper.repository;
import com.project.cloudKeeper.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
//    @Query("select p from")
    Optional<User> findByEmail(String email);

}
