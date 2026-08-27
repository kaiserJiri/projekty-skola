package tridy2;
import java.util.*;

public class obsah 
{

void obsahh ()	
{
	
Scanner vstup = new Scanner(System.in);
System.out.println("ZADEJTE");

System.out.println("Strana A:");
int strA = vstup.nextInt();

System.out.println("Strana B:");
int strB = vstup.nextInt();

int vysledek = strA * strB;
System.out.print("Obsah obdélníku je: ");
System.out.print(vysledek+ " cm");

}

}