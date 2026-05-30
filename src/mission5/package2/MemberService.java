package mission5.package2;

import role.Role;

import java.util.List;

public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public boolean register(Role member) {
        if (memberRepository.existsByName(member.getName())) {
            return false;
        }

        memberRepository.save(member);
        return true;
    }

    public boolean isDuplicateName(String name) {
        return memberRepository.existsByName(name);
    }

    public List<Role> searchByName(String name) {
        return memberRepository.findByName(name);
    }

    public List<Role> findAllMembers() {
        return memberRepository.findAll();
    }
}
