import java.io.*;
class Arith
{
public static void main(String args[])throws IOException

{
InputStreamReader isr= new InputStreamReader(System.in);
BufferedReader br= new BufferedReader(isr);
System.out.println("arithmetic operator");
System.out.println("--------------------");
System.out.println("enter the first number");
String s1=br.readLine();
int a=Integer.parseInt(s1);
System.out.println("enter the second number");
String s2=br.readLine();
int b=Integer.parseInt(s2);
System.out.println("result");
int c=a+b;
System.out.println("add="+c);
int d=a-b;
System.out.println("sub="+d);
int e=a*b;
System.out.println("mul="+e);
int f=a/b;
System.out.println("div="+f);
}
}

