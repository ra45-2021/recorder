package rs.ac.uns.ftn.db.jdbc.marketing.ui_handler;

import rs.ac.uns.ftn.db.jdbc.marketing.dto.ActivitiesByPartnerDTO;
import rs.ac.uns.ftn.db.jdbc.marketing.dto.BudgetOrgFundDTO;
import rs.ac.uns.ftn.db.jdbc.marketing.dto.ActivityOverviewDTO;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Activity;
import rs.ac.uns.ftn.db.jdbc.marketing.service.MarketingService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ComplexQueryUIHandler {

    private static final MarketingService service = new MarketingService();
    public static final Scanner sc = new Scanner(System.in);

    public void handleComplexQueryMenu() {
        String answer;
        do {
            System.out.println();
            System.out.println("--------- REPORTS AND TRANSACTIONS ---------");
            System.out.println("1 - Activities by partner (total/paid) (Simple)");
            System.out.println("2 - Budgets: org + timeframe + funds + paid activities (Complex 1)");
            System.out.println("3 - Activities: approval + tracking + metrics/costs (Complex 2)");
            System.out.println("4 - Create activity with fund allocation and budget update (Transaction)");
            System.out.println("X - Back");
            System.out.print("> ");

            answer = sc.nextLine().trim().toUpperCase();

            switch (answer) {
                case "1" -> showActivitiesByPartner();
                case "2" -> showBudgetOrgFundPayments();
                case "3" -> showActivityOverview();
                case "4" -> addActivityAndPaymentTx();
            }
        } while (!answer.equals("X"));
    }

    private void showActivitiesByPartner() {
        try {
            List<ActivitiesByPartnerDTO> dtos = service.getActivitiesByPartner();
            ConsoleTable.print(
                    "ACTIVITIES BY PARTNER",
                    new String[]{"Partner ID", "Partner", "Activity count", "Paid"},
                    dtos,
                    d -> new String[]{
                            String.valueOf(d.getPartnerId()),
                            d.getCompanyName(),
                            String.valueOf(d.getActivityCount()),
                            String.valueOf(d.getPaidCount())
                    }
            );
            pause();
        } catch (SQLException e) { printSqlError(e); }
    }

    private void showBudgetOrgFundPayments() {
        try {
            List<BudgetOrgFundDTO> dtos = service.getBudgetOrgFundReport();
            ConsoleTable.print(
                    "BUDGETS / ORG / TIMEFRAME / FUNDS / PAID ACTIVITIES",
                    new String[]{
                            "Year", "Timeframe", "Region", "Market", "Country",
                            "Budget ID", "Category", "Total", "Fund total", "Paid activities"
                    },
                    dtos,
                    d -> new String[]{
                            String.valueOf(d.getFiscalYear()),
                            d.getTimeframeName(),
                            d.getRegion(),
                            d.getMarket(),
                            d.getCountry(),
                            String.valueOf(d.getBudgetId()),
                            d.getBudgetCategory(),
                            String.format("%.2f", d.getTotalCost()),
                            String.format("%.2f", d.getFundTotal()),
                            String.valueOf(d.getPaidActivityCount())
                    }
            );
            pause();
        } catch (SQLException e) { printSqlError(e); }
    }

    private void showActivityOverview() {
        try {
            List<ActivityOverviewDTO> dtos = service.getActivityOverview();
            ConsoleTable.print(
                    "ACTIVITY OVERVIEW",
                    new String[]{
                            "Activity ID", "Type", "Status", "Executing partner",
                            "Approved by", "Tracking users", "Metrics", "Costs"
                    },
                    dtos,
                    d -> new String[]{
                            String.valueOf(d.getActivityId()),
                            d.getActivityType(),
                            d.getStatus(),
                            d.getExecutingPartner(),
                            d.getApprovingPartner(),
                            d.getTrackingUsers(), // LISTAGG ili '-'
                            String.valueOf(d.getMetricCount()),
                            String.valueOf(d.getCostCount())
                    }
            );
            pause();
        } catch (SQLException e) { printSqlError(e); }
    }

    private void addActivityAndPaymentTx() {
        try {
            System.out.println("Create activity + fund payment (TRANSACTION)");

            System.out.print("Activity ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Status (PAID / IN PROGRESS / NOT STARTED / CANCELLED): ");
            String st = sc.nextLine().trim().toUpperCase();

            System.out.print("Activity type (DIGITAL / EVENTS / PRINT): ");
            String type = sc.nextLine().trim().toUpperCase();

            System.out.print("Executing partner ID: ");
            int pId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Fund ID: ");
            int fId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Amount to add to fund allocated cost: ");
            double amount = Double.parseDouble(sc.nextLine().trim());

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
                pause();
                return;
            }

            System.out.print("Confirm activity creation and fund payment? (YES/NO): ");
            String confirmation = sc.nextLine().trim().toUpperCase();
            if (!confirmation.equals("YES")) {
                System.out.println("Cancelled. Nothing was saved.");
                pause();
                return;
            }

            Activity a = new Activity(id, st, null, LocalDate.now(), type, pId);

            boolean ok = service.createCompleteActivity(a, fId, amount);

            if (ok) {
                System.out.println("Transaction successful. Activity created and fund updated.");
            } else {
                System.out.println("Transaction failed.");
                System.out.println("Possible reasons:");
                System.out.println("- Total fund allocations exceed the budget");
                System.out.println("- Fund or budget does not exist");
                System.out.println("- SQL error occurred (rolled back)");
            }

            pause();

        } catch (SQLException e) {
            printSqlError(e);
            pause();
        } catch (Exception e) {
            System.out.println("Invalid input.");
            pause();
        }
    }

    private void pause() {
        System.out.print("Press Enter to continue...");
        sc.nextLine();
    }

    private void printSqlError(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}
