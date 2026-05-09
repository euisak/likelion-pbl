package member;

import policy.StaffSubmissionPolicy;
import policy.SubmissionPolicy;

public class Staff extends Member {
    private String position;

    public Staff(String name, String major, int generation, String part, String position) {
        super(name, major, generation, part);
        this.position = position;
    }

    @Override
    protected SubmissionPolicy getSubmissionPolicy() {
        return new StaffSubmissionPolicy();
    }

    @Override
    public String getRoleInfo() {
        return "🧑‍💼 역할: 운영진\n" +
                "👤 이름: " + name + " | 🎓 전공: " + major +
                " | 🚀 기수: " + generation + " | 🖥 파트: " + part + "\n" +
                "⭐ 직책: " + position;
    }
}