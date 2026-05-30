package com.likelion.pbl.role;

import com.likelion.pbl.policy.StaffSubmissionPolicy;
import com.likelion.pbl.policy.SubmissionPolicy;

public class Staff extends Role {
    private final String position;

    public Staff(String name, String major, int generation, String part, String position) {
        super(name, major, generation, part);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    @Override
    protected SubmissionPolicy getSubmissionPolicy() {
        return new StaffSubmissionPolicy();
    }

    @Override
    public String getRoleInfo() {
        return "역할: 운영진\n" +
                "이름: " + name + " | 전공: " + major +
                " | 기수: " + generation + " | 파트: " + part + "\n" +
                "직책: " + position;
    }
}
