import java.io.*;

class Takshak {
    public static void main(String args[]) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("TAKSHASHILA UNIVERSITY");
        System.out.println("ONGUR, TINDIVANAM");
        System.out.println("-----------------------");
        System.out.println("STUDENT MARK LIST:");
        System.out.println("-----------------------");

        System.out.println("Enter Enrollment no:");
        String s1 = br.readLine();
        int a = Integer.parseInt(s1);

        System.out.println("Enter student name:");
        String s2 = br.readLine();

        System.out.println("Enter Java mark:");
        String s3 = br.readLine();
        int m1 = Integer.parseInt(s3);

        System.out.println("Enter OS mark:");
        String s4 = br.readLine();
        int m2 = Integer.parseInt(s4);

        System.out.println("Enter CWS mark:");
        String s5 = br.readLine();
        int m3 = Integer.parseInt(s5);

        int total = m1 + m2 + m3;
        double avg = total / 3.0;   
        System.out.println("Total mark: " + total);
        System.out.println("Average mark: " + avg);
        System.out.println("-----------------------");
    }
}