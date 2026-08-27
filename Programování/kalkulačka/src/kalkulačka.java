import java.util.Scanner;

public class kalkulaèka {

	public kalkulaèka() {}
	
	public static void main(String[] args) {
	
	Scanner vstup = new Scanner(System.in);
	
	System.out.println("Zadávejte pouze celá èísla!");
	
	System.out.print("První èíslo: ");
    int a = vstup.nextInt();
    
    System.out.print("Druhé èíslo: ");
    int b = vstup.nextInt();
	
    
    int c =  a +  b;
    
    System.out.print( "Výsledek je: " );
    System.out.print( c );
    
	}

}