package com.sw.todo_list.api.user.entity;

import com.sw.todo_list.api.user.UserStatusType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Table(name = "user_status")
@Entity
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatusType code;
}