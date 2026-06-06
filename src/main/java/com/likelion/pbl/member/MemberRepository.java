package com.likelion.pbl.member;

import com.likelion.pbl.role.Role;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    void save(Role member);

    List<Role> findByName(String name);

    Optional<Role> findExactByName(String name);

    List<Role> findAll();

    void updateByName(String name, Role member);

    boolean deleteByName(String name);

    boolean existsByName(String name);
}
