package sort;

public class index 
{

 public static void main(String[]args)
 {
 
	 
	 int [] vysky = new int [] {190, 180, 210, 170, 185, 195};
	 int temp;
	 
	 
	 for (int i=0; i<vysky.length; i++)
	 {
		 	for (int j=i; j<vysky.length; j++)
		 	{
		 		if (vysky [i] < vysky [j])
		 		{
		 			temp = vysky [i];
		 			vysky [i] = vysky [j];
		 			vysky [j] = temp;
		 		}
		 	}	
	 }
	 
	 
	 for (int vysledek : vysky)
	 {
		 	System.out.println(vysledek + "cm");
	 }
	
	 
 }
}