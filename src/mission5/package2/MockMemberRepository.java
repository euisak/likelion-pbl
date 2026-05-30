package mission5.package2;

import role.Lion;
import role.Role;
import role.Staff;

import java.util.ArrayList;
import java.util.List;

public class MockMemberRepository implements MemberRepository {
    private final List<Role> dummyMembers = List.of(
            new Lion("김사자", "컴퓨터공학과", 14, "백엔드", "202020202"),
            new Staff("박운영", "경영학과", 13, "기획", "대표")
    );

    @Override
    public void save(Role member) {
        // Mock 저장소는 저장 동작을 흉내만 내고 실제 데이터는 변경하지 않는다.
    }

    @Override
    public List<Role> findByName(String name) {
        List<Role> results = new ArrayList<>();
        for (Role member : dummyMembers) {
            if (member.getName().contains(name)) {
                results.add(member);
            }
        }
        return results;
    }

    @Override
    public List<Role> findAll() {
        return new ArrayList<>(dummyMembers);
    }

    @Override
    public boolean existsByName(String name) {
        for (Role member : dummyMembers) {
            if (member.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
}
