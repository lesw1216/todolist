package com.sw.todo_list.api.user.infrastructure;

import com.sw.todo_list.api.user.UserRoleType;
import com.sw.todo_list.api.user.entity.UserRole;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class UserRoleJpaRepository implements UserRoleRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public UserRole save(UserRole userRole) {
        em.persist(userRole);
        return userRole;
    }

    @Override
    public UserRole findByCode(UserRoleType userRoleType) {

        return em
                .createQuery("select u from UserRole u where u.code = :code", UserRole.class)
                .setParameter("code", userRoleType)
                .getSingleResult();
    }
}
