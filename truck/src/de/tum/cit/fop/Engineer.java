package de.tum.cit.fop;

public class Engineer extends Member {
    public Engineer(String name, String memberId) {
        super(name, memberId);
    }

    public void refactorCode() {
        System.out.println("Method refactorCode() called (and ignored)!");
    }
}
