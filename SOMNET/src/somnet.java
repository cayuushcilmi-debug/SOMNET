import java.util.Scanner;

public class somnet {
    // Scanner: Waxaa loo isticmaalaa akhrinta xogta uu user-ku geliyo
    static Scanner input = new Scanner(System.in);

    // PIN default ah oo lagu galo system-ka
    static int pin = 4545;

    // Lacagta ku jirta account-ka SOMNET
    static double balance = 1000.0;

    // Lacagta ku jirta Salaam Bank
    static double bankBalance = 50000.0;

    public static void main(String[] args) {
        // User-ka waxaa la weydiinayaa inuu galiyo USSD code
        System.out.print("Dial *810#: ");
        String codeEntered = input.nextLine();

        // Haddii code-ka sax yahay
        if (codeEntered.equalsIgnoreCase("*810#")) {
            // Hubinta PIN-ka
            if (!loginSystem()) return;

            int option;
            // Menu-ga ayaa soo noqnoqonaya ilaa user-ku ka baxo
            do {
                showMenu();
                option = input.nextInt();
                handleOption(option);
            } while (option != 0);

            System.out.println("Mahadsanid isticmaalka SOMNET. Nabadgelyo 👋");
        } else {
            // Haddii code-ka khaldan yahay
            System.out.println("USSD Code Khaldan!");
        }
    }

    // Habka login-ka oo leh 3 isku day
    public static boolean loginSystem() {
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("Fadlan geli PIN-kaaga: ");
            int enteredPin = input.nextInt();

            if (enteredPin == pin) {
                System.out.println("\nSoo dhawoow SOMNET\n");
                return true;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("PIN waa khalad. Waxaa kuu haray " + attempts + " isku day.");
                } else {
                    System.out.println("Akoonka waa la xiray.");
                }
            }
        }
        return false;
    }

    // Menu-ga ugu weyn
    public static void showMenu() {
        System.out.println("\n====== SOMNET ======");
        System.out.println("1. Itus Haragga"); // Itus haraaga
        System.out.println("2. Kaarka Hadalka"); // Ku shub airtime
        System.out.println("3. Kaarka Internet"); // Xirmo internet
        System.out.println("4. Lacag Dirid"); // Dir lacag
        System.out.println("5. Bixi Bil"); // Bixi biil
        System.out.println("6. VIP Numbers"); // Adeeg VIP
        System.out.println("7. Salaam Bank"); // Adeeg banki
        System.out.println("8. TAAJ"); // Adeeg Taaj
        System.out.println("9. Maareynta (PIN Change)"); // Bedel PIN
        System.out.println("0. Ka bax"); // Exit
        System.out.print("Dooro: ");
    }

    // Qaybta xulashada menu-ga
    public static void handleOption(int option) {
        switch (option) {
            case 1 -> checkBalance(); // Itus haraaga
            case 2 -> airtimeRecharge(); // Ku shub airtime
            case 3 -> internetBundle(); // Xirmo internet
            case 4 -> sendMoney(); // Dir lacag
            case 5 -> payBill(); // Bixi biil
            case 6 -> vipNumbers(); // VIP numbers
            case 7 -> salaamBank(); // Salaam Bank
            case 8 -> taajService(); // Taaj service
            case 9 -> changePin(); // Bedel PIN
            case 0 -> exitApp(); // Ka bax
            default -> System.out.println("Doorasho khaldan.");
        }
    }

    // Itus haraaga account-ka
    public static void checkBalance() {
        System.out.println("Haraagaagu waa $" + balance);
    }

    // Ku shub airtime
    public static void airtimeRecharge() {
        System.out.print("Geli lacagta kaarka hadalka: ");
        double amount = input.nextDouble();
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Waxaad ku shubtay $" + amount + " kaarka hadalka.");
            System.out.println("Haraaga cusub: $" + balance);
        } else {
            System.out.println("Haraagaaga kuma filna.");
        }
    }

    // Doorashada xirmo internet
    public static void internetBundle() {
        System.out.print("Dooro xirmada internet-ka (e.g. 1GB, 5GB): ");
        String bundle = input.next();
        System.out.println("Waxaad dooratay xirmada: " + bundle);
    }

    // Dir lacag
    public static void sendMoney() {
        System.out.print("Geli numberka aad lacag u dirayso: ");
        String mobileNumber = input.next();
        System.out.print("Geli lacagta: ");
        double amount = input.nextDouble();
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Waxaad u dirtay $" + amount + " numberka " + mobileNumber);
            System.out.println("Haraaga cusub: $" + balance);
        } else {
            System.out.println("Haraagaaga kuma filna.");
        }
    }

    // Bixi biil
    public static void payBill() {
        System.out.print("Geli Bill Number: ");
        String billNumber = input.next();
        System.out.print("Geli lacagta: ");
        double amount = input.nextDouble();
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Bill-ka " + billNumber + " si guul leh ayaa loo bixiyay.");
            System.out.println("Haraaga cusub: $" + balance);
        } else {
            System.out.println("Haraagaaga kuma filna.");
        }
    }

    // Adeeg VIP
    public static void vipNumbers() {
        System.out.println("1. Golden VIP");
        System.out.println("2. Silver VIP");
        int choice = input.nextInt();
        if (choice == 1) System.out.println("Waxaad dooratay Golden VIP");
        else if (choice == 2) System.out.println("Waxaad dooratay Silver VIP");
        else System.out.println("Doorasho khaldan.");
    }

    // Adeeg Salaam Bank
    public static void salaamBank() {
        System.out.println("\n--- Salaam Bank ---");
        System.out.println("1. Deposit"); // Dhig lacag
        System.out.println("2. Withdraw"); // Kala bax lacag
        System.out.println("3. Check Balance"); // Itus haraaga
        System.out.print("Dooro: ");
        int bankOption = input.nextInt();

        if (bankOption == 1) {
            System.out.print("Geli lacagta aad dhigeyso: ");
            double deposit = input.nextDouble();
            bankBalance += deposit;
            System.out.println("Waxaad dhigatay $" + deposit);
        } else if (bankOption == 2) {
            System.out.print("Geli lacagta aad kala baxayso: ");
            double withdraw = input.nextDouble();
            if (withdraw <= bankBalance) {
                bankBalance -= withdraw;
                System.out.println("Waxaad kala baxday $" + withdraw);
            } else {
                System.out.println("Bank balance kuma filna.");
            }
        } else if (bankOption == 3) {
            System.out.println("Haraagaaga Salaam Bank waa $" + bankBalance);
        } else {
            System.out.println("Doorasho khaldan.");
        }
    }

    // Adeeg Taaj
    public static void taajService() {
        System.out.print("Geli numberka Taaj: ");
        String taajNumber = input.next();
        System.out.print("Geli lacagta: ");
        double amount = input.nextDouble();
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Waxaad u dirtay $" + amount + " (Taaj) numberka " + taajNumber);
            System.out.println("Haraaga cusub: $" + balance);
        } else {
            System.out.println("Haraagaaga kuma filna.");
        }
    }

    // Bedel PIN
    public static void changePin() {
        System.out.print("Geli PIN cusub: ");
        pin = input.nextInt();
        System.out.println("PIN-kaaga cusub waa la beddelay.");
    }

    // Ka bax app-ka
    public static void exitApp() {
        System.out.println("Waad ku mahadsan tahay isticmaalka SOMNET.");
    }
}

