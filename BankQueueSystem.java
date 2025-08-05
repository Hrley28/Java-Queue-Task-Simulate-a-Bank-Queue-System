import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
        
public class BankQueueSystem {
    public static Queue <Customer> queue = new LinkedList<>();
    public static int customerCounter = 1;
    public static Scanner scanner = new Scanner(System.in);
    
    public static void pause(){
        System.out.println("PRESS ENTER TO CONTINUE...");
        scanner.nextLine();
        scanner.nextLine();
    }
    public static void main(String[] args) {

       int choose;
       
       do {
           displayMenu();
           choose = getChoose();
           
           switch(choose){
            case 1:
               addCustomer();
               break;
            case 2:
                serveCustomer();
                break;
            case 3:
                viewQueue();
                break;
            case 4:
                System.out.println("Thank you for using the Bank Queue System, Come again! BYE");
                break;
            default:
                System.out.println("Invalid option. Try it again!" );
                   
           }
       
     }while (choose !=4);
    
}
private static void displayMenu(){
    System.out.println("\nBA. BANK QUEUE SYSTEM");
    
    System.out.println("1.) Add customer to queue");
    System.out.println("2.) Serve next customer");
    System.out.println("3.) View queue");
    System.out.println("4.) Exit");
    System.out.println("Enter our choice: ");
}

public static int getChoose(){
    while (!scanner.hasNextInt()){
        System.out.println("Invalid input. Enter a number: ");
        scanner.next();
    }
    return scanner.nextInt();
}
public static void addCustomer(){
    scanner.nextLine();
    System.out.println("Enter customer name: ");
    String name = scanner.nextLine();
    Customer newCustomer = new Customer(name, customerCounter++);
    queue.add(newCustomer);
    System.out.println(newCustomer + " added to the queue");
    viewQueue();  
    pause();
}

public static void serveCustomer(){
    if (queue.isEmpty()){
        System.out.println("No customers in queue.");
    }else{
        Customer Serve = queue.poll();
        System.out.println("Serving:" + Serve);
    }
    viewQueue();
    pause();
}
public static void viewQueue(){
    if (queue.isEmpty()) {
        System.out.println("No current customer in the list");
    }else{
        for (Customer c : queue){
            System.out.println(c);
            }
        }
    pause();
    }
}
