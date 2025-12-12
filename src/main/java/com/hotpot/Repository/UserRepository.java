package com.hotpot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotpot.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	public User findByEmail(String email);
}
