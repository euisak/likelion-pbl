package com.likelion.pbl.role;

import com.likelion.pbl.policy.LionSubmissionPolicy;
import com.likelion.pbl.policy.SubmissionPolicy;

public class Lion extends Role {
    private final String studentId;

    public Lion(String name, String major, int generation, String part, String studentId) {
        super(name, major, generation, part);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    protected SubmissionPolicy getSubmissionPolicy() {
        return new LionSubmissionPolicy();
    }

    @Override
    public String getRoleInfo() {
        return "역할: 아기사자\n" +
                "이름: " + name + " | 전공: " + major +
                " | 기수: " + generation + " | 파트: " + part + "\n" +
                "학번: " + studentId;
    }
}
