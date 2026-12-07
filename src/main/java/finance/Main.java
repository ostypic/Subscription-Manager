package finance;

import finance.dao.ProfileDAO;
import finance.dao.SubscriptionDAO;
import finance.dao.PaymentDAO;

import finance.daoImpl.ProfileDAOMySql;
import finance.daoImpl.SubscriptionDAOMySql;
import finance.daoImpl.PaymentDAOMySql;

import finance.model.Profile;

import finance.menu.ProfileMenu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        try {
            ProfileDAO profileDAO = new ProfileDAOMySql();
            SubscriptionDAO subscriptionDAO = new SubscriptionDAOMySql();
            PaymentDAO paymentDAO = new PaymentDAOMySql();
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n========== SUBSCRIPTION MANAGER v1.0 - Made by Ahmed Yassine Lamrani==========");
            System.out.println("1. Create profile");
            System.out.println("2. Select profile");
            System.out.println("3. View profiles");
            System.out.println("4. Delete profile");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                   try {
                        System.out.print("Enter profile name: ");
                        String name = scanner.nextLine();
                        profileDAO.createProfile(name);
                        System.out.println("Profile created successfully.");
                    } catch (SQLException e) {
                        System.out.println("Error creating profile: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter profile ID to select: ");
                        int profileId = scanner.nextInt();
                        scanner.nextLine();
                        Profile selectedProfile = profileDAO.getProfileById(profileId);
                        if (selectedProfile != null) {
                            System.out.println("Selected Profile: ID: " + selectedProfile.getId() + ", Name: " + selectedProfile.getName() + ", Created At: " + selectedProfile.getCreatedAt());
                        } else {
                            System.out.println("Profile not found.");
                            continue;
                        }
                    } catch (SQLException e) {
                        System.out.println("Error selecting profile: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        List<Profile> profiles = profileDAO.getAllProfiles();
                        System.out.println("Profiles:");
                        for (Profile p : profiles) {
                            System.out.println("ID: " + p.getId() + ", Name: " + p.getName() + ", Created At: " + p.getCreatedAt());
                        }
                    } catch (SQLException e) {
                        System.out.println("Error retrieving profiles: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Enter profile ID to delete: ");
                    int deleteProfileId = scanner.nextInt();
                    scanner.nextLine();
                    try {
                        profileDAO.deleteProfile(deleteProfileId);
                        System.out.println("Profile deleted successfully.");
                    } catch (SQLException e) {
                        System.out.println("Error deleting profile: " + e.getMessage());
                    }


            }

        }

    }
}