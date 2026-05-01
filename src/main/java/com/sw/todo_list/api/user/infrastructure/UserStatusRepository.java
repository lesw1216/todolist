package com.sw.todo_list.api.user.infrastructure;

import com.sw.todo_list.api.user.UserStatusType;
import com.sw.todo_list.api.user.entity.UserStatus;

public interface UserStatusRepository {

    UserStatus save(UserStatus userStatus);

    UserStatus findByCode(UserStatusType userStatusType);
}
