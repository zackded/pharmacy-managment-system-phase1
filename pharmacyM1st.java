import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;//implemention class for list interface
import java.util.HashMap;//implemention class for map interface
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class pharmacyM1st {
    public static class drug {
        String name;
        int id;
        String description;
        double price;
        int quantity;
        LocalDate edate;

        // constructor drug
        drug(String name, int id, String description, double price, int quantity, LocalDate edate) {
            this.name = name;
            this.id = id;
            this.description = description;
            this.price = price;
            this.quantity = quantity;
            this.edate = edate;
        }

        public String toString() {
            return "drug{ " + "name: " + name + ", id: " + id + ", description: " + description + ", price: " + price
                    + ", quantity: " + quantity + ", edate: " + edate + '}';
        }// this method was created for view formatting
    }

    static class pharmacy {
        private Map<Integer, drug> storage = new HashMap<>();
        private List<String> saleslog = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public void add() {
            int id, quantity;
            String name, description;
            double price;
            LocalDate edate = null;
            System.out.print("enter medicine id:");
            id = input.nextInt();
            input.nextLine();
            System.out.print("enter medicine name: ");
            name = input.nextLine();
            System.out.print("enter medicine description: ");
            description = input.nextLine();
            System.out.print("enter medicine price: ");
            price = input.nextDouble();
            System.out.print("enter the medicine quantity: ");
            quantity = input.nextInt();
            input.nextLine();
            // we used exception handling if the user entered a wrong date format.
            try {
                System.out.print("enter expire date (yyyy-MM-dd):");
                edate = LocalDate.parse(input.nextLine(), formatter);
                if (edate.isBefore(today.plusMonths(1))) {
                    System.out.println("About to expire or already expired");
                    return;
                }
                System.out.println("medicne have been added");
            } catch (Exception e) {
                System.out.println("invalid date format");
                return;
            } // we used try and catch exceptions for catching an error if the user entered
              // wrong format of date
            drug drugg = new drug(name, id, description, price, quantity, edate);
            storage.put(id, drugg);
        }

        public void update() {
            System.out.print("Enter medicine ID to update: ");
            int id = input.nextInt();
            input.nextLine();
            drug drugg = storage.get(id);
            if (drugg == null) {
                System.out.println("medicine unavailable");
                return;
            }
            System.out.print("enter new medicine name: ");
            drugg.name = input.nextLine();
            System.out.print("enter medicine description: ");
            drugg.description = input.nextLine();
            System.out.print("enter the price: ");
            drugg.price = input.nextDouble();
            System.out.print("enter new medicine quantity: ");
            drugg.quantity = input.nextInt();
            System.out.print("enter new expire Date(yyyy-MM-dd): ");
            input.nextLine();
            try {
                drugg.edate = LocalDate.parse(input.nextLine(), formatter);
                if (drugg.edate.isBefore(today.plusMonths(1))) {
                    System.out.println("About to expire or already expired");
                    return;
                }
            } catch (Exception e) {
                System.out.println("invalid date format");
            }

            System.out.println("updated successfully.");
        }

        public void view() {
            System.out.println("\n--- medicine storage ---");
            if (storage.isEmpty()) {
                System.out.println("no medicine available.");
            } else {
                for (drug drugg : storage.values()) {
                    System.out.println(drugg);
                }
            }

        }

        public void delete() {
            System.out.println("Enter medicine id to delete:");
            int id = input.nextInt();
            if (storage.remove(id) != null) {
                System.out.println("deleted successfully.");
            } else {
                System.out.println("not found");
            }
        }

        public void sells() {
            System.out.print("enter medicine id:");
            int id = input.nextInt();
            System.out.print("enter quantiy to sell:");
            int quantity = input.nextInt();
            drug drugg = storage.get(id);
            if (drugg == null) {
                System.out.println("medicine not found.");
                return;
            }
            if (drugg.quantity < quantity) {
                System.out.println("insufficient stoinput");
                return;
            }
            drugg.quantity -= quantity;
            double total = quantity * drugg.price;
            saleslog.add(String.format("sold %d units of %s for %.2f", quantity, drugg.name, total));
            System.out.printf("%d units of %s sold.Total:%2f Ebirr", quantity, drugg.name, total);
            if (drugg.quantity == 0) {
                storage.remove(id);
                System.out.println("medicine in the stoinput has finished");
            }
        }

        public void viewSaleLogs() {

            System.out.println("\n--- sales log ---");
            if (saleslog.isEmpty()) {
                System.out.println("no sales made yet");
            } else {
                for (String log : saleslog) {
                    System.out.println(log);
                }
            }
        }

        public void CheckStorageAlerts() {
            System.out.println("\n storage Alerts:   ");
            for (drug drugg : storage.values()) {
                if (drugg.quantity < 5) {
                    System.out.println("low stock:" + drugg);
                }
                if (drugg.edate.isBefore(today)) {
                    System.out.println("expired medicine:" + drugg);
                } else if (drugg.edate.isBefore(today.plusMonths(1))) {
                    System.out.println("30 days left for before expiring :" + drugg);
                }
            }
        }
    }

    static class Authentication {
        private static String ADMIN_USERNAME = "admin";
        private static String ADMIN_PASSWORD = "admin";

        public static void account() {
            Scanner input = new Scanner(System.in);
            System.out.println("enter username");
            ADMIN_USERNAME = input.nextLine();
            System.out.println("enter password");
            ADMIN_PASSWORD = input.nextLine();
            System.out.println(" *profile changed successfully*");
            input.close();
        }

        public static boolean loggedin = true;

        public static boolean login() {
            Scanner input = new Scanner(System.in);
            System.out.println("enter username");
            String UM = input.nextLine();
            System.out.println("enter password");
            String PW = input.nextLine();
            if (ADMIN_USERNAME.equals(UM) && ADMIN_PASSWORD.equals(PW)) {
                System.out.println("wellcome :" + UM);
                return loggedin;
            } else {
                System.out.println("wrong password or username");
                input.close();
                return loggedin = false;
            }
        }

        public static void logout() {
            if (loggedin) {
                System.out.println("logging out.....");
                loggedin = false;
            } else
                System.out.println("no user logged in");
        }

        public static void logging() {

            logout();
            login();
        }
    }

    @SuppressWarnings("resource")
    public static void main(String[] a) {
        Scanner accept = new Scanner(System.in);
        pharmacy ph = new pharmacy();
        if (!Authentication.login()) {
            System.out.println("Exiting system");
            return;
        }
        int choice = -1;

        do {
            System.out.println("\n--- pharmacy managment system ---");
            System.out.println("1.add medicine");
            System.out.println("2.update medicine");
            System.out.println("3.Delete medicine");
            System.out.println("4.view medicines");
            System.out.println("5.sell medicine");
            System.out.println("6.view sales log");
            System.out.println("7.check inventory alerts");
            System.out.println("8.change account profile");
            System.out.println("9.logout");
            System.out.println("10.exit");
            System.out.println("enter your choice");
            choice = accept.nextInt();
            switch (choice) {
                case 1:
                    ph.add();
                    break;
                case 2:
                    ph.update();
                    break;
                case 3:
                    ph.delete();
                    break;
                case 4:
                    ph.view();
                    break;
                case 5:
                    ph.sells();
                    break;
                case 6:
                    ph.viewSaleLogs();
                    break;
                case 7:
                    ph.CheckStorageAlerts();
                    break;
                case 8:
                    Authentication.account();
                    break;
                case 9:
                    Authentication.logging();
                    break;
                case 10:
                    System.out.println("process executed");
                    break;
                default:
                    System.out.println("invalid choice.please try again.");
            }
        } while (choice != 10);
        accept.close();
    }
}
