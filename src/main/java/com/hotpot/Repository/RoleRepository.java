package com.hotpot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotpot.Entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

	public Role findByName(String name);
}
