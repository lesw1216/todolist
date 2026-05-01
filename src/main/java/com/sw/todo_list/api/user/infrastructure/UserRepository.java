package com.sw.todo_list.api.user.infrastructure;

import com.sw.todo_list.api.user.entity.Users;
import org.springframework.stereotype.Repository;

public interface UserRepository {

    Users save(Users user);
}
