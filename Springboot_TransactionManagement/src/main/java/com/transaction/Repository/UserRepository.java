package com.transaction.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transaction.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{

}
