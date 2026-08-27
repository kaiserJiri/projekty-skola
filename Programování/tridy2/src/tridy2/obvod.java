package tridy2;
import java.util.*;

public class obvod 
{

void obvodd ()	
{
	
Scanner vstup = new Scanner(System.in);
System.out.println("ZADEJTE");

System.out.println("Strana A:");
int strA = vstup.nextInt();

System.out.println("Strana B:");
int strB = vstup.nextInt();

int vysledek = 2 * (strA + strB);
System.out.print("Obvod obdélníku je: ");
System.out.print(vysledek+ "cm");

}

}