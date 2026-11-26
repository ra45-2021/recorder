package rs.ac.uns.ftn.db.jdbc.marketing.ui_handler;

import rs.ac.uns.ftn.db.jdbc.marketing.model.*;
import rs.ac.uns.ftn.db.jdbc.marketing.service.MarketingService;

import java.sql.SQLException;
import java.util.List;

public class MarketingHandler {

    private static final MarketingService service = new MarketingService();

    public void handleMarketingMenu() {
        String answer;
        do {
            System.out.println();
            System.out.println("------------- ENTITY MANAGEMENT -------------");
            System.out.println("1 - Activities (CRUD)");
            System.out.println("2 - Partners (CRUD)");
            System.out.println("3 - Budgets (Read)");
            System.out.println("4 - Funds (Read)");
            System.out.println("5 - Organizations (Read)");
            System.out.println("X - Back");
            System.out.print("> ");

            answer = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();

            switch (answer) {
                case "1" -> handleActivity();
                case "2" -> handlePartner();
                case "3" -> showBudgets();
                case "4" -> showFunds();
                case "5" -> showOrganizations();
            }
        } while (!answer.equals("X"));
    }

    private void showOrganizations() {
        try {
            List<Organization> list = service.allOrganizations();
            ConsoleTable.print(
                    "ORGANIZATIONS",
                    new String[]{"ID", "Region", "Market", "Country"},
                    list,
                    o -> new String[]{
                            String.valueOf(o.getOrgId()),
                            o.getRegion(),
                            o.getMarket(),
                            o.getCountry()
                    }
            );
            pause();
        } catch (SQLException e) { printSqlError(e); }
    }

    private void showBudgets() {
        try {
            List<Budget> list = service.allBudgets();
            ConsoleTable.print(
                    "BUDGETS",
                    new String[]{"ID", "Category", "Total", "Created date", "Timeframe ID"},
                    list,
                    b -> new String[]{
                            String.valueOf(b.getBudgetId()),
                            b.getBudgetCategory(),
                            String.format("%.2f", b.getTotalCost()),
                            b.getCreatedDate() == null ? "" : b.getCreatedDate().toString(),
                            String.valueOf(b.getTimeframeId())
                    }
            );
            pause();
        } catch (SQLException e) { printSqlError(e); }
    }

    private void showFunds() {
        try {
            List<Fund> list = service.allFunds();
            ConsoleTable.print(
                    "FUNDS",
                    new String[]{"Fund ID", "Budget ID", "Allocated cost", "Created date"},
                    list,
                    f -> new String[]{
                            String.valueOf(f.getFundId()),
                            String.valueOf(f.getBudgetId()),
                            String.format("%.2f", f.getAllocatedCost()),
                            f.getCreatedDate() == null ? "" : f.getCreatedDate().toString()
                    }
            );
            pause();
        } catch (SQLException e) { printSqlError(e); }
    }

    private void handleActivity() {
        String choice;
        do {
            System.out.println();
            System.out.println("------------- ACTIVITIES -------------");
            System.out.println("1 - Show all");
            System.out.println("2 - Add");
            System.out.println("3 - Delete");
            System.out.println("4 - Update status");
            System.out.println("5 - Find by ID");
            System.out.println("X - Back");
            System.out.print("> ");

            choice = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();

            try {
                switch (choice) {
                    case "1" -> {
                        var list = service.allActivities();
                        ConsoleTable.print(
                                "ACTIVITIES",
                                new String[]{"ID", "Status", "Approval date", "Created date", "Type", "Partner ID"},
                                list,
                                a -> new String[]{
                                        String.valueOf(a.getActivityId()),
                                        a.getStatus(),
                                        a.getApprovalDate() == null ? "" : a.getApprovalDate().toString(),
                                        a.getCreatedDate() == null ? "" : a.getCreatedDate().toString(),
                                        a.getActivityType(),
                                        String.valueOf(a.getPartnerId())
                                }
                        );
                        pause();
                    }
                    case "2" -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());
                        System.out.print("Status (PAID/NOT STARTED/CANCELLED/IN PROGRESS): ");
                        String st = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();
                        System.out.print("Type (DIGITAL/EVENTS/PRINT): ");
                        String type = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();
                        System.out.print("Partner ID: ");
                        int pid = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());

                        boolean ok = service.addActivity(new Activity(id, st, null, java.time.LocalDate.now(), type, pid));
                        System.out.println(ok ? "Added." : "Not added.");
                        pause();
                    }
                    case "3" -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());
                        boolean ok = service.deleteActivity(id);
                        System.out.println(ok ? "Deleted." : "Not deleted (record missing?).");
                        pause();
                    }
                    case "4" -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());
                        Activity a = service.findActivity(id);
                        if (a == null) {
                            System.out.println("No activity with that ID.");
                        } else {
                            System.out.print("New status: ");
                            String ns = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();
                            a.setStatus(ns);
                            boolean ok = service.updateActivity(a);
                            System.out.println(ok ? "Updated." : "Not updated.");
                        }
                        pause();
                    }
                    case "5" -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());
                        Activity a = service.findActivity(id);
                        if (a == null) {
                            System.out.println("Not found.");
                        } else {
                            ConsoleTable.print(
                                    "ACTIVITY",
                                    new String[]{"ID", "Status", "Approval date", "Created date", "Type", "Partner ID"},
                                    List.of(a),
                                    x -> new String[]{
                                            String.valueOf(x.getActivityId()),
                                            x.getStatus(),
                                            x.getApprovalDate() == null ? "" : x.getApprovalDate().toString(),
                                            x.getCreatedDate() == null ? "" : x.getCreatedDate().toString(),
                                            x.getActivityType(),
                                            String.valueOf(x.getPartnerId())
                                    }
                            );
                        }
                        pause();
                    }
                }
            } catch (SQLException e) { printSqlError(e); }
            catch (Exception e) { System.out.println("Invalid input."); pause(); }

        } while (!choice.equals("X"));
    }

    private void handlePartner() {
        String choice;
        do {
            System.out.println();
            System.out.println("------------- PARTNERS -------------");
            System.out.println("1 - Show all");
            System.out.println("2 - Add");
            System.out.println("3 - Delete");
            System.out.println("X - Back");
            System.out.print("> ");

            choice = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();

            try {
                switch (choice) {
                    case "1" -> {
                        var list = service.allPartners();
                        ConsoleTable.print(
                                "PARTNERS",
                                new String[]{"ID", "Company name", "Type", "Parent ID"},
                                list,
                                p -> new String[]{
                                        String.valueOf(p.getPartnerId()),
                                        p.getCompanyName(),
                                        p.getPartnerType(),
                                        String.valueOf(p.getParentPartnerId())
                                }
                        );
                        pause();
                    }
                    case "2" -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());
                        System.out.print("Company name: ");
                        String name = ComplexQueryUIHandler.sc.nextLine().trim();
                        System.out.print("Type (DISTRIBUTOR/COMMERCIAL/RESELLER): ");
                        String type = ComplexQueryUIHandler.sc.nextLine().trim().toUpperCase();
                        System.out.print("Parent ID (or 0 for NULL/root): ");
                        int parent = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());

                        int parentId = parent == 0 ? id : parent;

                        boolean ok = service.addPartner(new Partner(id, name, type, parentId));
                        System.out.println(ok ? "Added." : "Not added.");
                        pause();
                    }
                    case "3" -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(ComplexQueryUIHandler.sc.nextLine().trim());
                        boolean ok = service.deletePartner(id);
                        System.out.println(ok ? "Deleted." : "Not deleted (foreign key or missing record).");
                        pause();
                    }
                }
            } catch (SQLException e) { printSqlError(e); }
            catch (Exception e) { System.out.println("Invalid input."); pause(); }

        } while (!choice.equals("X"));
    }

    private void pause() {
        System.out.print("Press Enter to continue...");
        ComplexQueryUIHandler.sc.nextLine();
    }

    private void printSqlError(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}
