package com.sw.todo_list.api.user.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class NewUser {
    private String email;
    private String password;
    private String nickname;
}
