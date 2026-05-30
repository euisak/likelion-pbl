package mission5.package2;

import role.Role;

import java.util.List;

public interface MemberRepository {
    void save(Role member);

    List<Role> findByName(String name);

    List<Role> findAll();

    boolean existsByName(String name);
}
