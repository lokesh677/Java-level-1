import java.io.*;

class Bills
{
    public static void main(String args[]) throws IOException
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Lokesh computer education");
        System.out.println("No 2/34 middle street, Mangalam");
        System.out.println("--------------------------------");
        System.out.println("Bill receipt");
        System.out.println("------------------");

        System.out.println("Enter the product no:");
        int a = Integer.parseInt(br.readLine());

        System.out.println("Enter the particular:");
        String s2 = br.readLine();

        System.out.println("Enter the rate:");
        int rate = Integer.parseInt(br.readLine());

        System.out.println("Enter the Quantity:");
        int qut = Integer.parseInt(br.readLine());

        int amt = rate * qut;
        System.out.println("Product amount: " + amt);

        int gst = amt * 12 / 100;
        System.out.println("GST (12%): " + gst);

        int total = amt + gst;
        System.out.println("Total amount: " + total);
    }
}
