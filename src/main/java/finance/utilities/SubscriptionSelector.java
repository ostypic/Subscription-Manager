package finance.utilities;

import java.util.List;

import finance.model.Subscription;
import finance.dao.SubscriptionDAO;

import finance.util.Scanner;


public class SubscriptionSelector {

    private SubscriptionDAO subscriptionDAO;
    private Scanner scanner;

    public SubscriptionSelector(SubscriptionDAO subscriptionDAO, Scanner scanner) {
        this.subscriptionDAO = subscriptionDAO;
        this.scanner = scanner;
    }

    public Subscription selectSubscription() {
        List<Subscription> subscriptions =
                subscriptionDAO.getAllSubscriptions(selectedProfile.getId());

        if (subscriptions.isEmpty()) {
            System.out.println("No subscriptions found.");
            return null;
        }

        for (int i = 0; i < subscriptions.size(); i++) {
            Subscription s = subscriptions.get(i);

            System.out.printf("%d. %s | %.2f | %s%n",
                    i + 1, s.getName(), s.getCost(), s.getStatus());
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