package com.likelion.pbl.role;

import com.likelion.pbl.policy.SubmissionPolicy;

public abstract class Role {
    protected String name;
    protected String major;
    protected int generation;
    protected String part;

    public Role(String name, String major, int generation, String part) {
        this.name = name;
        this.major = major;
        this.generation = generation;
        this.part = part;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public int getGeneration() {
        return generation;
    }

    public String getPart() {
        return part;
    }

    protected abstract SubmissionPolicy getSubmissionPolicy();

    public abstract String getRoleInfo();

    public boolean canSubmitAssignment() {
        return getSubmissionPolicy().canSubmit();
    }

    public void printInfo() {
        System.out.println(getRoleInfo());
        String status = canSubmitAssignment() ? "가능" : "불가능";
        System.out.println("과제 제출 가능 여부: " + status);
    }
}
