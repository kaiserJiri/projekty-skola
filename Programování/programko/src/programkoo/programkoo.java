package programkoo;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.JTextField;

public class programkoo
	{
	private JFrame frame;
	private JTextField text;
	public static void main(String[] args) 
		{
		EventQueue.invokeLater(new Runnable() 
			{
			public void run() 
				{
				try 
					{
					programkoo window = new programkoo();
					window.frame.setVisible(true);
					}
				catch (Exception e) 
					{
					e.printStackTrace();
					}
				}
			});
		}



	public programkoo() 
		{
		initialize();
		}



	private void initialize() 
		{
		frame = new JFrame();
		frame.setTitle("Gardena s.r.o.");
		frame.setBounds(100, 100, 500, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

//program okno

		JPanel okno = new JPanel();        																//hlavní okno
		okno.setBackground(Color.LIGHT_GRAY);
		okno.setBounds(0, 0, 500, 260);
		frame.getContentPane().add(okno);
		okno.setLayout(null);

//velké textové pole

		JTextArea textpole = new JTextArea();															//textové pole
		textpole.setBackground(Color.WHITE);
		textpole.setBounds(180, 21, 275, 157);
		okno.add(textpole);

//1

		JPanel pozadi1 = new JPanel();
		pozadi1.setBackground(Color.GREEN);
		pozadi1.setBounds(10, 21, 150, 45);
		okno.add(pozadi1);
		
		JButton zakaznici = new JButton("Zákazníci");  													//výpis seznamu zákazníkù
		pozadi1.add(zakaznici);
		zakaznici.setFont(new Font("Arial", Font.BOLD, 13));
		zakaznici.setBackground(Color.GREEN);
		
//2

		JPanel pozadi2 = new JPanel();
		pozadi2.setBackground(Color.GREEN);
		pozadi2.setBounds(10, 77, 150, 45);
		okno.add(pozadi2);

		JButton prirazeni = new JButton("Pøiøazení položky");  											//zapis položek do souboru
		pozadi2.add(prirazeni);
		prirazeni.addActionListener(new ActionListener()
			{
			public void actionPerformed(ActionEvent e)
				{
				String položka=text.getText();
				try (BufferedWriter zapis = new BufferedWriter(new FileWriter("položky.txt", true)))  	//zápis položek do souboru
					{		
					zapis.write(položka+", ");	      													//zadaná položka
					JOptionPane.showMessageDialog(null, "Zápis byl úspìšnì zapsán"); 					//hláška úspìšného zápisu
						}
				catch (Exception e1)
					{
					JOptionPane.showMessageDialog(null, "Vyskytla se chyba v zápisu!");
					}
				}
			});
		prirazeni.setFont(new Font("Arial", Font.BOLD, 13));
		prirazeni.setBackground(Color.GREEN);

//3

		JPanel pozadi3 = new JPanel();
		pozadi3.setBackground(Color.GREEN);
		pozadi3.setBounds(10, 133, 150, 45);
		okno.add(pozadi3);

		JButton informace = new JButton("Informace");  													//zobrazení informací o firmì
		pozadi3.add(informace);
		informace.addActionListener(new ActionListener() 
			{
			public void actionPerformed(ActionEvent e) 
				{
				try (BufferedReader br = new BufferedReader(new FileReader("info.txt")))     			//konec cteni ze souboru
					{
				    String s;
				    while ((s = br.readLine()) != null)
				    	{
				        System.out.println(s);
				    	}
					}
				catch (Exception e1)
					{
				    System.err.println("Chyba pøi ètení ze souboru.");
					}
				}
			});
		informace.setFont(new Font("Arial", Font.BOLD, 13));
		informace.setBackground(Color.GREEN);

//4

		JPanel pozadi4 = new JPanel();
		pozadi4.setBackground(Color.GREEN);
		pozadi4.setBounds(10, 189, 150, 45);
		okno.add(pozadi4);
		
		JButton konec = new JButton("Konec");  															//výpis informací o autorovi programu
		pozadi4.add(konec);
		konec.addActionListener(new ActionListener()
			{
			public void actionPerformed(ActionEvent e)
				{
				try (BufferedReader br = new BufferedReader(new FileReader("ukonceni.txt")))     		//konec cteni ze souboru
					{
				    String s;
				    while ((s = br.readLine()) != null)
				    	{
				        System.out.println(s);
				    	}
					}
				catch (Exception e1)
					{
				    System.err.println("Chyba pøi ètení!");
					}
				}
			});
		konec.setFont(new Font("Arial", Font.BOLD, 13));
		konec.setBackground(Color.GREEN);

//polozky

		text = new JTextField();   																		//zapsání položek
		text.setText("Pøiøazení položky: ");
		text.setBackground(Color.WHITE);
		text.setBounds(180, 189, 275, 45);
		okno.add(text);
		}
	}