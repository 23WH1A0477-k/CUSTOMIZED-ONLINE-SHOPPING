import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Final1{
    @SuppressWarnings("FieldMayBeFinal")
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<User> users = new ArrayList<>();
    private static boolean loggedIn = false;
    private static String username = "";
    @SuppressWarnings("FieldMayBeFinal")
    private static ArrayList<Integer> cart = new ArrayList<>();
    private static final int DELIVERY_CHARGE = 40;

    public static void main(String[] args) {
        System.out.println("\n=========================================");
        System.out.println("WELCOME TO THE CUSTOMIZED ONLINE SHOPPING");
        System.out.println("=========================================");

        // Login or Signup
        loginSignup();

        // Start customizing
        if (loggedIn) {
            startCustomizing();
        }
    }

    private static void loginSignup() {
        while (!loggedIn) {
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> signup();
                case "2" -> login();
                case "3" -> {
                    System.out.println("Thank you for visiting!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void login() {
        System.out.print("Enter Username: ");
        String inputUsername = scanner.nextLine();
        System.out.print("Enter Password: ");
        String inputPassword = scanner.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(inputUsername) && user.getPassword().equals(inputPassword)) {
                System.out.println("\nWelcome back, " + inputUsername + "!\n");
                username = inputUsername;
                loggedIn = true;
                return;
            }
        }
        System.out.println("Invalid credentials. Please try again.");
    }

    private static void signup() {
        System.out.print("Create a new Username: ");
        username = scanner.nextLine();
        System.out.print("Create a new Password: ");
        String password = scanner.nextLine();
        users.add(new User(username, password));

        System.out.println("======================================================");
        System.out.println("Account created successfully. Welcome, " + username + "!");
        System.out.println("======================================================");
        loggedIn = true;
    }

    private static void startCustomizing() {
        boolean shopping = true;
        while (shopping) {
            System.out.println("-------------------------");
            System.out.println("LET'S START CUSTOMIZING!");
            System.out.println("-------------------------");
            System.out.println("\nChoose a category to customize:");
            System.out.println("1. Dresses");
            System.out.println("2. Jewellery");

            int categoryChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (categoryChoice) {
                case 1 -> customizeDress();
                case 2 -> customizeJewellery();
                default -> System.out.println("Invalid choice. Exiting...");
            }

            shopping = askContinueShopping();
        }

        // Ask if user wants to place the order after shopping
        placeOrder();
    }

    @SuppressWarnings({"unused"})
    private static void CustomizeDress() {
        int dressCost = 0, sizeCost = 0;
        String dressName = "", size = "", clothType = "", color = "";

        System.out.println("\nChoose a dress type:");
        System.out.println("1. Frock (300 INR)");
        System.out.println("2. Churidar (450 INR)");
        System.out.println("3. Lehenga (500 INR)");
        System.out.println("4. Saree (900 INR)");
        System.out.println("5. T-shirt (400 INR)");
        System.out.println("6. Short Top (500 INR)");
        System.out.println("7. Umbrella Top (800 INR)");
        System.out.println("8. Kurta (600 INR)");

        int dressType = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (dressType) {
            case 1 -> {
                dressName = "Frock";
                dressCost = 300;
            }
            case 2 -> {
                dressName = "Churidar";
                dressCost = 450;
            }
            case 3 -> {
                dressName = "Lehenga";
                dressCost = 500;
            }
            case 4 -> {
                dressName = "Saree";
                dressCost = 900;
            }
            case 5 -> {
                dressName = "T-shirt";
                dressCost = 400;
            }
            case 6 -> {
                dressName = "Short Top";
                dressCost = 500;
            }
            case 7 -> {
                dressName = "Umbrella Top";
                dressCost = 800;
            }
            case 8 -> {
                dressName = "Kurta";
                dressCost = 600;
            }
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You chose: " + dressName + " (Cost: " + dressCost + " INR)");

        // Skip size selection for Saree
        if (!dressName.equals("Saree")) {
            System.out.println("\nChoose a size:");
            System.out.println("1. XS (200 INR)");
            System.out.println("2. S (300 INR)");
            System.out.println("3. M (350 INR)");
            System.out.println("4. L (400 INR)");
            System.out.println("5. XL (450 INR)");
            System.out.println("6. XXL (500 INR)");

            int sizeChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (sizeChoice) {
                case 1 -> {
                    size = "XS";
                    sizeCost = 250;
                }
                case 2 -> {
                    size = "S";
                    sizeCost = 300;
                }
                case 3 -> {
                    size = "M";
                    sizeCost = 350;
                }
                case 4 -> {
                    size = "L";
                    sizeCost = 400;
                }
                case 5 -> {
                    size = "XL";
                    sizeCost = 450;
                }
                case 6 -> {
                    size = "XXL";
                    sizeCost = 500;
                }
                default -> {
                    System.out.println("Invalid choice.");
                    return;
                }
            }
            System.out.println("You chose size: " + size + " (Cost: " + sizeCost + " INR)");
        } else {
            System.out.println("Size selection is not required for Saree.");
        }

        System.out.println("\nChoose a cloth type:");
        System.out.println("1. Banaras");
        System.out.println("2. Silk");
        System.out.println("3. Fancy");
        System.out.println("4. Cotton");
        System.out.println("5. Polyster");

        int clothTypeChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (clothTypeChoice) {
            case 1 -> clothType = "Banaras";
            case 2 -> clothType = "Silk";
            case 3 -> clothType = "Fancy";
            case 4 -> clothType = "Cotton";
            case 5 -> clothType = "Polyster";
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You chose cloth type: " + clothType);

        System.out.print("\nEnter your desired color for the dress: ");
        color = scanner.nextLine();
        System.out.println("You chose the color: [" + color + "]");

        // Calculate total cost
        int totalCost = dressCost + sizeCost;
        System.out.println("----------------------------------------");
        System.out.println("Dress Cost: " + dressCost + " INR");
        System.out.println("Size Cost: " + sizeCost + " INR");
        System.out.println("TOTAL COST OF THE PRODUCT: " + totalCost + " INR");
        System.out.println("----------------------------------------");

        // Add this item to the cart
        cart.add(totalCost);
    }

    private static void customizeDress() {
        int dressCost = 0, sizeCost = 0;
        String dressName = "", size = "", clothType = "", color = "";

        System.out.println("\nChoose a dress type:");
        System.out.println("1. Frock (300 INR)");
        System.out.println("2. Churidar (450 INR)");
        System.out.println("3. Lehenga (500 INR)");
        System.out.println("4. Saree (900 INR)");
        System.out.println("5. T-shirt (400 INR)");
        System.out.println("6. Short Top (500 INR)");
        System.out.println("7. Umbrella Top (800 INR)");
        System.out.println("8. Kurta (600 INR)");

        int dressType = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (dressType) {
            case 1 -> {
                dressName = "Frock";
                dressCost = 300;
            }
            case 2 -> {
                dressName = "Churidar";
                dressCost = 450;
            }
            case 3 -> {
                dressName = "Lehenga";
                dressCost = 500;
            }
            case 4 -> {
                dressName = "Saree";
                dressCost = 900;
            }
            case 5 -> {
                dressName = "T-shirt";
                dressCost = 400;
            }
            case 6 -> {
                dressName = "Short Top";
                dressCost = 500;
            }
            case 7 -> {
                dressName = "Umbrella Top";
                dressCost = 800;
            }
            case 8 -> {
                dressName = "Kurta";
                dressCost = 600;
            }
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You chose: " + dressName + " (Cost: " + dressCost + " INR)");

        System.out.println("\nChoose a size:");
        System.out.println("1. XS (200 INR)");
        System.out.println("2. S (300 INR)");
        System.out.println("3. M (350 INR)");
        System.out.println("4. L (400 INR)");
        System.out.println("5. XL (450 INR)");
        System.out.println("6. XXL (500 INR)");

        int sizeChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (sizeChoice) {
            case 1 -> {
                size = "XS";
                sizeCost = 250;
            }
            case 2 -> {
                size = "S";
                sizeCost = 300;
            }
            case 3 -> {
                size = "M";
                sizeCost = 350;
            }
            case 4 -> {
                size = "L";
                sizeCost = 400;
            }
            case 5 -> {
                size = "XL";
                sizeCost = 450;
            }
            case 6 -> {
                size = "XXL";
                sizeCost = 500;
            }
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You chose size: " + size + " (Cost: " + sizeCost + " INR)");

        System.out.println("\nChoose a cloth type:");
        System.out.println("1. Banaras");
        System.out.println("2. Silk");
        System.out.println("3. Fancy");
        System.out.println("4. Cotton");
        System.out.println("5. Polyster");

        int clothTypeChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (clothTypeChoice) {
            case 1 -> clothType = "Banaras";
            case 2 -> clothType = "Silk";
            case 3 -> clothType = "Fancy";
            case 4 -> clothType = "Cotton";
            case 5 -> clothType = "Polyster";
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You chose cloth type: " + clothType);

        System.out.print("\nEnter your desired color for the dress: ");
        color = scanner.nextLine();
        System.out.println("You chose the color: [" + color + "]");

        // Calculate total cost
        int totalCost = dressCost + sizeCost;
        System.out.println("----------------------------------------");
        System.out.println("Dress Cost: " + dressCost + " INR");
        System.out.println("Size Cost: " + sizeCost + " INR");
        System.out.println("TOTAL COST OF THE PRODUCT: " + totalCost + " INR");
        System.out.println("----------------------------------------");

        // Add this item to the cart
        cart.add(totalCost);

        // ... Your existing dress customization code here ...
    }

    @SuppressWarnings("unused")
    private static void customizeJewellery() {
        int jewelleryCost = 0, styleCost = 0;
        String jewelleryType = "", style = "", color = "";

        System.out.println("\nChoose a jewellery type:");
        System.out.println("1. Earrings");
        System.out.println("2. Necklace");

        int jewelleryChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (jewelleryChoice) {
            case 1 -> jewelleryType = "Earrings";
            case 2 -> jewelleryType = "Necklace";
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You chose: " + jewelleryType);

        System.out.println("\nChoose a style:");
        System.out.println("1. Simple (80 INR)");
        System.out.println("2. Heavy (100 INR)");

        int styleChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (styleChoice) {
            case 1 -> {
                style = "Simple";
                styleCost = 80;
            }
            case 2 -> {
                style = "Heavy";
                styleCost = 100;
            }
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You choose style: " + style + " (Cost: " + styleCost + " INR)");

        System.out.println("\nChoose a sub-type:");
        System.out.println("1. Elegant (90 INR)");
        System.out.println("2. Rich (120 INR)");
        System.out.println("3. Classy (80 INR)");

        int subTypeChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        int subTypeCost = 0;
        switch (subTypeChoice) {
            case 1 -> subTypeCost = 90;
            case 2 -> subTypeCost = 120;
            case 3 -> subTypeCost = 80;
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }
        System.out.println("You choose  subtype is: " +  subTypeChoice + " (Cost: " + subTypeCost + " INR)");

        // Ask for color of the jewelry
        System.out.print("\nEnter your desired color for the jewelry: ");
        color = scanner.nextLine();
        System.out.println("You choose the color: [" + color + "]");

        // Calculate and display the total cost
        int totalCost = styleCost + subTypeCost;
        System.out.println("----------------------------------------");
        System.out.println("Jewellery Cost: " + styleCost + " INR");
        System.out.println("Sub-type Cost: " + subTypeCost + " INR");
        System.out.println("TOTAL COST OF THE JEWELLERY : " + totalCost + " INR");
        System.out.println("----------------------------------------");

        // Add this item to the cart
        cart.add(totalCost);
        // ... Your existing jewellery customization code here ...
    }

    private static boolean askContinueShopping() {
        System.out.print("\nDo you want to continue shopping? (yes/no): ");
        String continueShopping = scanner.nextLine();
        return continueShopping.equalsIgnoreCase("yes");
    }

    private static void placeOrder() {
        if (!cart.isEmpty()) {
            int grandTotal = cart.stream().mapToInt(Integer::intValue).sum();
            System.out.println("\nYour cart subtotal is: " + grandTotal + " INR");
            System.out.println("Delivery Charge: " + DELIVERY_CHARGE + " INR");

            int finalAmount = grandTotal + DELIVERY_CHARGE;
            System.out.println("----------------------------------------");
            System.out.println("GRAND TOTAL (Including Delivery): " + finalAmount + " INR");
            System.out.println("----------------------------------------");

            System.out.print("Payment Mode : Only Cash On Delivery Available (COD) "); 
            System.out.print("\nDo you want to place the order? (yes/no): ");
            String placeOrder = scanner.nextLine();
            if (placeOrder.equalsIgnoreCase("yes")) {
                // Collect Address and Phone Number
                System.out.print("Enter your address with House No: ");
                String address = scanner.nextLine();

                System.out.print("Enter your phone number: ");
                String phoneNumber = scanner.nextLine();

                // Generate OTP
                String otp = generateOTP();
                System.out.println("OTP sent to your phone number: " + otp);

                System.out.print("Enter the OTP to verify: ");
                String enteredOtp = scanner.nextLine();

                if (otp.equals(enteredOtp)) {
                    // Ask for delivery date and time
                    String deliveryDate = getValidDeliveryDate();

                    System.out.print("Enter your preferred delivery time (HH:mm): ");
                    String deliveryTime = scanner.nextLine();

                    System.out.println("\n=====================================");
                    System.out.println("ORDER PLACED SUCCESSFULLY!");
                    System.out.println("Total Amount: " + finalAmount + " INR");
                    System.out.println("Delivery Date: " + deliveryDate);
                    System.out.println("Delivery Time: " + deliveryTime);
                    System.out.println("Delivery Boy's Contact: 9089045780");
                    System.out.println("=====================================");

                    System.out.print("\n Your Choice Is Our Happiness! ");

                    // Ask for rating
                    System.out.println("\nPlease rate us:");
                    System.out.println("1. Excellent");
                    System.out.println("2. Good");
                    System.out.println("3. Poor");
                    System.out.println("4. Need to Improve");
                    int rating = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    switch (rating) {
                        case 1 -> System.out.println("Thank you.That Sounds Great !");
                        case 2 -> System.out.println("Thank you for your positive feedback!");
                        case 3 -> System.out.println("Sorry for the inconvenience caused. We'll try to improve.");
                        case 4 -> System.out.println("Thank you for the feedback. We will work on improvements.");
                        default -> System.out.println("Invalid rating.");
                    }
                } else {
                    System.out.println("Incorrect OTP. Order not placed.");
                }
            } else {
                System.out.println("Order cancelled.");
            }
        } else {
            System.out.println("Your cart is empty. No items to place an order.");
        }
    }

    private static String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    @SuppressWarnings("unused")
    private static String getValidDeliveryDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate minDate = currentDate.plusDays(5); // Minimum delivery date is 5 days ahead

        while (true) {
            System.out.print("Enter your preferred delivery date (dd-MM-yyyy): ");
            String deliveryDateStr = scanner.nextLine();

            try {
                LocalDate deliveryDate = LocalDate.parse(deliveryDateStr, formatter);
                long daysBetween = ChronoUnit.DAYS.between(currentDate, deliveryDate);

                if (daysBetween >= 5) {
                    return deliveryDateStr; // Valid delivery date
                } else {
                    System.out.println("You must choose a date at least 5 days from today. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid date format. Please enter the date in dd-MM-yyyy format.");
            }
        }
    }

    public static ArrayList<Integer> getCart() {
        return cart;
    }

    public static void setCart(ArrayList<Integer> cart) {
        Final1.cart = cart;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }

    public static void setUsers(ArrayList<User> users) {
        Final1.users = users;
    }

    public static Scanner getScanner() {
        return scanner;
    }

    public static void setScanner(Scanner scanner) {
        Final1.scanner = scanner;
    }
}

class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
