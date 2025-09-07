package org.example;

import org.example.entity.Employee;

import java.util.*;

public class Main {


    private static final LinkedList<Employee> employees = new LinkedList<>();

    public static void main(String[] args) {

        employees.add(new Employee(1, "Deniz", "Açay"));
        employees.add(new Employee(2, "Kubra", "Tekin"));
        employees.add(new Employee(3, "Orcun", "Dogan"));
        employees.add(new Employee(1, "Deniz", "Açay"));   // duplicate by id
        employees.add(new Employee(2, "Kubra", "Tekin"));  // duplicate by id
        employees.add(new Employee(4, "Burak", "Civelek"));


        System.out.println("duplicates: " + findDuplicates(employees));
        System.out.println("uniquesMap size: " + findUniques(employees).size());
        System.out.println("onlySingles: " + removeDuplicates(employees));
    }


    public static List<Employee> findDuplicates(List<Employee> input) {
        List<Employee> duplicates = new LinkedList<>();
        if (input == null) return duplicates;

        Set<Integer> seenIds = new HashSet<>();
        for (Employee e : input) {
            if (e == null) continue;                 // <-- null guard
            if (!seenIds.add(e.getId())) {
                duplicates.add(e);
            }
        }
        return duplicates;
    }


    public static Map<Integer, Employee> findUniques(List<Employee> input) {
        Map<Integer, Employee> map = new HashMap<>();
        if (input == null) return map;

        for (Employee e : input) {
            if (e == null) continue;                 // <-- null guard
            map.putIfAbsent(e.getId(), e);           // ilk görüleni koru
        }
        return map;
    }



    public static List<Employee> removeDuplicates(List<Employee> input) {
        List<Employee> singles = new LinkedList<>();
        if (input == null) return singles;

        Map<Integer, Integer> idCounts = new HashMap<>();
        for (Employee e : input) {
            if (e == null) continue;                 // <-- null guard
            idCounts.put(e.getId(), idCounts.getOrDefault(e.getId(), 0) + 1);
        }

        for (Employee e : input) {
            if (e == null) continue;                 // <-- null guard
            if (idCounts.get(e.getId()) == 1) {
                singles.add(e);
            }
        }
        return singles;
    }

}
