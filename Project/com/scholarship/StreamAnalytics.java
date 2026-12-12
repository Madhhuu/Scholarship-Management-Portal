package com.scholarship;

import java.util.*;
import java.util.stream.Collectors;

public class StreamAnalytics {

    public static void main(String[] args) {

        // Sample application data
        List<Application> applications = new ArrayList<>();

        Application a1 = new Application("APP001", "STU001", "SCH001");
        Application a2 = new Application("APP002", "STU002", "SCH002");
        Application a3 = new Application("APP003", "STU003", "SCH001");
        Application a4 = new Application("APP004", "STU004", "SCH002");

        a1.setStatus("VERIFIED");
        a2.setStatus("CORRECTION_REQUIRED");
        a3.setStatus("SUBMITTED");
        a4.setStatus("VERIFIED");

        applications.add(a1);
        applications.add(a2);
        applications.add(a3);
        applications.add(a4);

        // TASK 1: Filter verified applications
        System.out.println("=== VERIFIED APPLICATIONS ===");

        applications.stream()
                .filter(a -> a.getStatus().equals("VERIFIED"))
                .forEach(a -> System.out.println(a.getApplicationId()));

        // TASK 2: Group applications by status
        System.out.println("\n=== GROUP APPLICATIONS BY STATUS ===");

        Map<String, List<Application>> grouped =
                applications.stream()
                        .collect(Collectors.groupingBy(Application::getStatus));

        grouped.forEach((status, list) ->
                System.out.println(status + " : " + list.size()));

        // TASK 3: Sort applications by application ID
        System.out.println("\n=== SORT APPLICATIONS ===");

        applications.stream()
                .sorted(Comparator.comparing(Application::getApplicationId))
                .forEach(a -> System.out.println(a.getApplicationId()));
    }
}