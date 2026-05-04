import java.io.*;
class Income
{
public static void main(String args[])throws IOException
{
InputStreamReader isr=new InputStreamReader(System.in);
BufferedReader br=new BufferedReader(isr);
System.out.println("Sankar International Pvt ltd");
System.out.println("T.nagar,chennai,tamilnadu");
System.out.println("-----------------------------");
System.out.println("Employee payroll system");
System.out.println("-----------------------------");

System.out.println("Enter Employee id:");
String s1=br.readLine();
int a=Integer.parseInt(s1);

System.out.println("Enter the Employee name:");
String s2=br.readLine();

System.out.println("Enter the salary:");
String s3=br.readLine();
int m1=Integer.parseInt(s3);

int Bo=m1*20/100;
System.out.println("Bonus(20% of Salary):" +Bo);

int In=m1*10/100;
System.out.println("Increment(10% of salary):" +In);

int Gp=m1+Bo+In;
System.out.println("Grosspay:" +Gp);

System.out.println("Expenditure:");

int Re=m1*3/100;
System.out.println("Rental(3% of salary):" +Re);

int Lic=m1*2/100;
System.out.println("Lic(2% of Salary):" +Lic);

int Nt=Gp - (Re+Lic);
System.out.println("Netpay(Intake Home):" +Nt);

}
}

