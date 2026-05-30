package mission5.package1;

import role.Role;

import java.util.ArrayList;
import java.util.List;

public class MemberRepository {
    private final List<Role> members = new ArrayList<>();

    public void save(Role member) {
        members.add(member);
    }

    public List<Role> findByName(String name) {
        List<Role> results = new ArrayList<>();
        for (Role member : members) {
            if (member.getName().contains(name)) {
                results.add(member);
            }
        }
        return results;
    }

    public List<Role> findAll() {
        return new ArrayList<>(members);
    }

    public boolean existsByName(String name) {
        for (Role member : members) {
            if (member.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
}
