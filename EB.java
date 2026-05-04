import java.io.*;

class EB {
    public static void main(String args[]) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Government of Tamil Nadu");
        System.out.println("Electricity Board");
        System.out.println("-----------------");
        System.out.println("Bill Receipt");
        System.out.println("------------------");

        System.out.println("Enter the EB no:");
        String s1 = br.readLine();
        int ebNo = Integer.parseInt(s1);

        System.out.println("Enter the customer name:");
        String customerName = br.readLine();

        System.out.println("Enter the previous unit:");
        String s3 = br.readLine();
        int prevUnit = Integer.parseInt(s3);

        System.out.println("Enter the current unit:");
        String s4 = br.readLine();
        int currUnit = Integer.parseInt(s4);

        System.out.println("Report");
        int unitsConsumed = currUnit - prevUnit;
        System.out.println("Units consumed this month: " + unitsConsumed);

        int amount = unitsConsumed * 5;
        System.out.println("Amount to be paid: " + amount);
    }
}