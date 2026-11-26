package rs.ac.uns.ftn.db.jdbc.marketing.main;

import rs.ac.uns.ftn.db.jdbc.marketing.ui_handler.ComplexQueryUIHandler;
import rs.ac.uns.ftn.db.jdbc.marketing.ui_handler.MarketingHandler;

public class Application {
    public static void main(String[] args) {
        MarketingHandler basic = new MarketingHandler();
        ComplexQueryUIHandler complex = new ComplexQueryUIHandler();

        String choice;
        do {
            System.out.println();
            System.out.println("========================================================================");
            System.out.println("          Marketing Fund Management System       ");
            System.out.println("========================================================================");
            System.out.println("1 - Basic (CRUD)");
            System.out.println("2 - Reports / Transactions");
            System.out.println("X - Exit");
            System.out.print("> ");

            choice = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();

            switch (choice) {
                case "1" -> basic.handleMarketingMenu();
                case "2" -> complex.handleComplexQueryMenu();
            }
        } while (!choice.equals("X"));

    }
}
