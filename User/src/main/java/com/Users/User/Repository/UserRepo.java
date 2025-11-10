package com.Users.User.Repository;

import com.Users.User.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<Users,String> {
    Users findByuserCode(String userCode);
}
