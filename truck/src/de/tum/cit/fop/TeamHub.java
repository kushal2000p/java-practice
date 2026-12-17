package de.tum.cit.fop;

import java.util.List;

public class TeamHub extends Vehicle<Member> {
    private List<Member> members;

    public TeamHub(int capacity, List<Member> members) {
        super(capacity, VehicleType.CREW);
        this.members = members;
    }

    public void removeMember(Member member)
            throws MemberNotFoundException {

        if (!members.remove(member)) {
            throw new MemberNotFoundException();
        }
    }

    public void assignTask(Member member)
            throws RoleNotSupportedException {

        if (member instanceof Manager) {
            Manager manager = (Manager) member;
            manager.runMeeting();
        } else if (member instanceof Engineer) {
            Engineer engineer = (Engineer) member;
            engineer.refactorCode();
        } else {
            throw new RoleNotSupportedException();
        }
    }
}