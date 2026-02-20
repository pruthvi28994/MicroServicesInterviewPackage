package com.pruthvi.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pruthvi.demo.entity.UserInfo;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserInfo, Integer> {

	Optional<UserInfo> findByEmail(String username);

}
