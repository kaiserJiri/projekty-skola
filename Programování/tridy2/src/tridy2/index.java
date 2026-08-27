package tridy2;
import java.util.*;

public class index 
{
	
public static void main(String[] args)
{
	
System.out.println("VÝPOÈET OBVODU/OBSAHU OBDÉLNÍKU");	
System.out.println("");
System.out.println("Zadejte jednu z možností");
System.out.println("1 Obvod");
System.out.println("2 Obsah");

Scanner vstup = new Scanner(System.in);

switch (vstup.nextInt())
{

case 1: obvod obvod = new obvod();
obvod.obvodd();
break;

case 2: obsah obsah = new obsah();
obsah.obsahh();
break;	

}

}

}