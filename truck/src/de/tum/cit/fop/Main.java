package de.tum.cit.fop;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Part 1: Uncomment the following code block to test your implementation in Part 1

        Crate<String> stringCrate = new Crate<>(5, "Goods");
        Crate<Integer> integerCrate = new Crate<>(3, 42);

        StorageTruck<String> stringTruck = new StorageTruck<>();
        try {
            stringTruck.load(stringCrate);
            // Uncommenting the line below will result in a compile-time error due to generics
            // stringTruck.load(integerCrate);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Crate<String> unloadedCrate = stringTruck.unload();
            System.out.println("Unloaded crate with content: " + unloadedCrate.getContent());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }


        // Part 2: Uncomment the following code block to test your implementation in Part 2

        List<Member> members = new ArrayList<>();
        Member member1 = new Member("Ansat", "12345");
        Member member2 = new Member("Boryana", "54321");
        Member member3 = new Member("Fabian", "67890");
        Member engineer = new Engineer("John", "666");
        members.add(member1);
        members.add(member2);
        members.add(member3);

        TeamHub teamHub = new TeamHub(50, members);
        try {
            teamHub.removeMember(member3);
        } catch (MemberNotFoundException e) {
            throw new RuntimeException(e);
        }

        try {
            teamHub.assignTask(engineer);
        } catch (RoleNotSupportedException e) {
            throw new RuntimeException(e);
        }

    }
}
