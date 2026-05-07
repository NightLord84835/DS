import java.util.Scanner;
public class Bully {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input number of nodes
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        int[] nodes = new int[n];
 
        // Step 2: Input node IDs
        System.out.println("Enter node IDs:");
        for (int i = 0; i < n; i++) {
            nodes[i] = sc.nextInt();
        }
 
        // Step 3: Input failed coordinator
        System.out.print("Enter failed coordinator: ");
        int failed = sc.nextInt();
 
        // Step 4: Input node initiating election
        System.out.print("Enter node initiating election: ");
        int initiator = sc.nextInt();
        System.out.println("\nNode " + initiator + " starts election...");
 
        // Step 5: Send election message to higher nodes
        int newCoordinator = initiator;
        for (int i = 0; i < n; i++) {
            if (nodes[i] > initiator && nodes[i] != failed) {
                System.out.println("Election message sent from " + initiator + " to " + nodes[i]);
 
                // Higher node responds
                System.out.println("Node " + nodes[i] + " responds");
               newCoordinator = nodes[i]; // higher node takes over
            }
        }
        // Step 6: Declare coordinator
        System.out.println("\nNode " + newCoordinator + " becomes the new coordinator");
        sc.close();
    }
}