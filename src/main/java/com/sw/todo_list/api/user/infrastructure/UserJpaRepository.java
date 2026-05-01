package com.sw.todo_list.api.user.infrastructure;

import com.sw.todo_list.api.user.entity.Users;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class UserJpaRepository implements UserRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Users save(Users user) {
        em.persist(user);
        return user;
    }
}