import java.util.Scanner;
public class EVM {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int bjp = 0, congress = 0, cjp = 0, tvm = 0, spa = 0;
        int choice;

        do {
            System.out.println("\n===== ELECTION VOTING SYSTEM =====");
            System.out.println("1. vote for BJP");
            System.out.println("2. vote for CONGRESS");
            System.out.println("3. vote for CJP");
            System.out.println("4. vote for TVM");
            System.out.println("5. vote for SPA");
            System.out.println("0. End Voting");
            System.out.print("Cast Your Vote: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bjp++;
                    System.out.println("Voted to BJP");
                    break;

                case 2:
                    congress++;
                    System.out.println("Voted to CONGRESS");
                    break;

                case 3:
                    cjp++;
                    System.out.println("Voted to CJP");
                    break;

                case 4:
                    tvm++;
                    System.out.println("Voted to TVM");
                    break;

                case 5:
                    spa++;
                    System.out.println("Voted to SPA");
                    break;

                case 0:
                    System.out.println("Voting Closed");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);

        System.out.println("\n===== VOTING RESULTS =====");
        System.out.println("BJP Votes      : " + bjp);
        System.out.println("CONGRESS Votes : " + congress);
        System.out.println("CJP Votes      : " + cjp);
        System.out.println("TVM Votes      : " + tvm);
        System.out.println("SPA Votes      : " + spa);

        // Finding Winner
        int maxVotes = Math.max(bjp, Math.max(congress, Math.max(cjp, Math.max(tvm, spa))));

        System.out.println("\n===== WINNER =====");

        if (bjp == maxVotes)
            System.out.println("BJP Wins!");
        else if (congress == maxVotes)
            System.out.println("CONGRESS Wins!");
        else if (cjp == maxVotes)
            System.out.println("CJP Wins!");
        else if (tvm == maxVotes)
            System.out.println("TVM Wins!");
        else
            System.out.println("SPA Wins!");

        sc.close();
    }
}

