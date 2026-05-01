package com.sw.todo_list.api.user.infrastructure;

import com.sw.todo_list.api.user.UserStatusType;
import com.sw.todo_list.api.user.entity.UserStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class UserStatusJpaRepository implements UserStatusRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public UserStatus save(UserStatus userStatus) {
        em.persist(userStatus);
        return userStatus;
    }

    @Override
    public UserStatus findByCode(UserStatusType userStatusType) {

        return em
                .createQuery("select u from UserStatus u where u.code = :code", UserStatus.class)
                .setParameter("code", userStatusType)
                .getSingleResult();

    }
}
