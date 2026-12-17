package de.tum.cit.fop;

public class Manager extends Member {
    public Manager(String name, String memberId) {
        super(name, memberId);
    }

    public void runMeeting() {
        System.out.println("I'm so busy!");
    }
}
