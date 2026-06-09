// 회원 데이터 저장 & 조회
package com.example.community.repository;

import com.example.community.domain.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class UserRepository {

    private final Map<Long, User> store = new HashMap<>();
    private long sequence = 1L;

    public User save(User user) {
        store.put(user.getId(), user);
        return user;
    }

    public Long nextId() {
        return sequence++;
    }

    public Optional<User> findByEmail(String email) {
        return store.values().stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }
}