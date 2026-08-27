package cykly;

import java.util.Scanner;

public class cykly {


	public static void main(String[] args) {
		
		Scanner vstup = new Scanner(System.in);
		
		System.out.print("Zadejte číslo od 1 do 10: ");
		int j = vstup.nextInt();
		
		    if (j <= 10) 
		    {
		    	if (j > 0) 
		    	{
		    		for (int i = 1; i <= 100; i++)
		    			{
		    			int vysledek = j * i;
		    			if (i%10 == 1)
		    				{
		    				 System.out.println();	 
		    				}
		    				
		    				else
		    				{
		    					
		    				}
		    			if (vysledek > 100)
		    		           {
		    				   break;
		    		           }
		    				 else 
		    			       {
		    			
		    			       }
		    			
		    			    
		    					
		    				
		    		    
		    			
		    			
		    			System.out.print(vysledek + " ");
		    			}
		    		System.out.println();
		    	}
		    	else 
			    {
			    	System.out.println("Zadejte pouze èísla od 1 do 10!");
			    }
		    }
		    else 
		    {
		    	System.out.println("Zadejte pouze èísla od 1 do 10!");
		    }
		}
	}