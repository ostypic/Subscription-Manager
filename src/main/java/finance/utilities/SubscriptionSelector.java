package finance.utilities;

import java.util.List;

import finance.model.Profile;
import finance.model.Subscription;
import finance.dao.SubscriptionDAO;

import java.util.Scanner;

import java.sql.SQLException;


public class SubscriptionSelector{

    private SubscriptionDAO subscriptionDAO;
    private Scanner scanner;
    private Profile selectedProfile;

    public SubscriptionSelector(SubscriptionDAO subscriptionDAO, Scanner scanner, Profile selectedProfile) {
        this.subscriptionDAO = subscriptionDAO;
        this.scanner = scanner;
    }

    public Subscription selectSubscription() throws SQLException{
        List<Subscription> subscriptions =
                subscriptionDAO.getAllSubscriptions(selectedProfile.getId());

        if (subscriptions.isEmpty()) {
            System.out.println("No subscriptions found.");
            return null;
        }

        for (int i = 0; i < subscriptions.size(); i++) {
            Subscription s = subscriptions.get(i);

            System.out.printf("%d. %s | %.2f | %s%n",
                    i + 1, s.getName(), s.getPrice(), s.getStatus());
        }

        System.out.print("Select a subscription: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice < 1 || choice > subscriptions.size()) {
            System.out.println("Invalid selection.");
            return null;
        }

        return subscriptions.get(choice - 1);
    }
}

// added this here instead of subscriptionmenu just to prevent paymentmenu from depending on submenu

//
//       SubscriptionSelector
//         ↑          ↑
//         |          |
// SubscriptionMenu  PaymentMenu