package kaiser_citac_timer;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Programek
{
	int cas = 0;
	Timer timer = new Timer();
	TimerTask task = new TimerTask()
	{
		public void run()
		{
			cas ++;
			System.out.println(cas);
			if (cas == 99)
			{
				timer.cancel();
				System.out.println("Vše pøipoèítáno: "+jmeno+" "+prijmeni);
			}
		}
	};

	private String jmeno;
	private String prijmeni;

	public void zacatek ()
	{
		System.out.println("Jméno: ");
		Scanner vstup1 = new Scanner (System.in);
		jmeno = vstup1.nextLine();
		
		System.out.println("Pøíjmení: ");
		Scanner vstup2 = new Scanner (System.in);
		prijmeni = vstup2.nextLine();

		timer.scheduleAtFixedRate(task, 100, 100);
	}
}