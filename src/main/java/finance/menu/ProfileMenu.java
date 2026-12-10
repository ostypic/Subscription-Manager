package finance.menu;

import finance.dao.PaymentDAO;
import finance.dao.ProfileDAO;
import finance.dao.SubscriptionDAO;

import finance.model.Profile;
import finance.model.Subscription;

import finance.utilities.TerminalUtilities;
import finance.utilities.TerminalUtils;
import main.java.finance.menu.PaymentMenu;
import main.java.finance.menu.SubscriptionMenu;

import java.util.Scanner;

public class ProfileMenu {

    private SubscriptionMenu subscriptionMenu;
    private PaymentMenu paymentMenu;
    private Profile selectedProfile;
    private SubscriptionDAO subscriptionDAO;
    private PaymentDAO paymentDAO;
    private ProfileDAO profileDAO;
    private Scanner scanner;

    private void viewProfileDetails() {
        System.out.println("Profile ID: " + selectedProfile.getId());
        System.out.println("Profile Name: " + selectedProfile.getName());
        System.out.println("Created At: " + selectedProfile.getCreatedAt());

        System.out.println("\nPress Enter to return to the profile menu...");

        scanner.nextLine(); // wait for user
    }

    public ProfileMenu(Profile selectedProfile, SubscriptionDAO subscriptionDAO, PaymentDAO paymentDAO, ProfileDAO profileDAO, Scanner scanner) {
        this.subscriptionMenu = new SubscriptionMenu(selectedProfile, subscriptionDAO, scanner);
        this.paymentMenu = new PaymentMenu(selectedProfile, paymentDAO, subscriptionDAO, scanner);
        this.selectedProfile = selectedProfile;
        this.subscriptionDAO = subscriptionDAO;
        this.paymentDAO = paymentDAO;
        this.profileDAO = profileDAO;
        this.scanner = scanner;
    }

    public void showProfileMenu() {

        while (true) {
            System.out.println("========== PROFILE: " + selectedProfile.getName() + " ==========");
            System.out.println("1. View profile details");
            System.out.println("2. Manage subscriptions");
            System.out.println("3. Manage payments");
            System.out.println("4. Financial overview");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    TerminalUtils.clearScreen();
                    viewProfileDetails();
                    TerminalUtils.pause(scanner); 
                    break;
                case 2:
                    TerminalUtils.clearScreen();
                    subscriptionMenu.displaySubscriptionMenu();
                    TerminalUtils.pause(scanner); 
                    break;
                case 3:
                    TerminalUtils.clearScreen();
                    paymentMenu.showPaymentMenu();
                    TerminalUtils.pause(scanner); 
                    break;
                case 4:
                    System.out.println("analyticsdao to be implemented later i guess");
                    TerminalUtils.pause(scanner); 
                    break;
                case 5:
                    return; // exit the profile menu and return to the main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
