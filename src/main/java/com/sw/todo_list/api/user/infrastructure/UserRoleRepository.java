package com.sw.todo_list.api.user.infrastructure;

import com.sw.todo_list.api.user.UserRoleType;
import com.sw.todo_list.api.user.entity.UserRole;

public interface UserRoleRepository {

    UserRole save(UserRole userRole);

    UserRole findByCode(UserRoleType userRoleType);
}
