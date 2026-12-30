
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // QUESTION 1: LINEAR SEARCH

        String[] ipAddresses = {
                "192.168.1.15",
                "192.168.1.10",
                "192.168.1.25",
                "192.168.1.12",
                "192.168.1.20"
        };

        System.out.println("QUESTION 1: LINEAR SEARCH");

        System.out.print("Enter IP address: ");
        String searchIP = input.nextLine();

        boolean found = false;

        for (int i = 0; i < ipAddresses.length; i++) {

            if (ipAddresses[i].equals(searchIP)) {
                System.out.println("Device found!");
                System.out.println("IP Address: " + searchIP);
                System.out.println("Position: " + (i + 1));

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Device not found in the network");
        }


        // QUESTION 2: BINARY SEARCH

        int[] ports = {
                21, 22, 25, 53, 80, 110, 143, 443, 3306
        };

        String[] services = {
                "FTP", "SSH", "SMTP", "DNS", "HTTP",
                "POP3", "IMAP", "HTTPS", "MySQL"
        };

        System.out.println("\nQUESTION 2: BINARY SEARCH");

        System.out.print("Enter port number: ");
        int searchPort = input.nextInt();

        int low = 0;
        int high = ports.length - 1;
        boolean portFound = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (ports[mid] == searchPort) {

                System.out.println("Port found!");
                System.out.println("Port Number: " + searchPort);
                System.out.println("Service: " + services[mid]);
                System.out.println("Position: " + (mid + 1));

                portFound = true;
                break;

            } else if (ports[mid] < searchPort) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        if (!portFound) {
            System.out.println("Port not found");
        }

        input.close();
    }
}
