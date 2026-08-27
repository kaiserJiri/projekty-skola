package vspisovani;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class vspisovani extends JFrame 
{
	private JFrame okno;
	private JTextField text1;
	private JTextField text2;
	private JTextField text3;
	private JTextField text4;

	public static void main(String[] args) 
	{
		EventQueue.invokeLater(new Runnable() 
		{
			public void run() 
			{
				try 
				{
					vspisovani window = new vspisovani();
					window.okno.setVisible(true);
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
				}
			}
		});
	}


	public vspisovani()
	{
		initialize();
	}

	private void initialize()
	{
		okno = new JFrame();
		okno.setBounds(150, 150, 500, 350);
		okno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		okno.getContentPane().setLayout(null);
		okno.setTitle("Vpisování do souboru");
		okno.setBackground(Color.GRAY);

																									//úprava textù na levé stranì
		JLabel mojefirmaas = new JLabel("Mojefirma a. s.");
		mojefirmaas.setFont(new Font("Ariel", Font.BOLD, 20));
		mojefirmaas.setBounds(40, 11, 150, 24);
		okno.getContentPane().add(mojefirmaas);

		JLabel zadaninovehopracovnika = new JLabel("Zadání nového pracovníka");
		zadaninovehopracovnika.setFont(new Font("Ariel", Font.BOLD, 16));
		zadaninovehopracovnika.setBounds(40, 33, 220, 27);
		okno.getContentPane().add(zadaninovehopracovnika);

		JLabel jmenoaprijmeni = new JLabel("Jméno a pøíjmení");
		jmenoaprijmeni.setFont(new Font("Ariel", Font.PLAIN, 15));
		jmenoaprijmeni.setBounds(73, 71, 119, 14);
		okno.getContentPane().add(jmenoaprijmeni);

		JLabel pracovnizarazeni = new JLabel("Pracovní zaøazení");
		pracovnizarazeni.setFont(new Font("Ariel", Font.PLAIN, 15));
		pracovnizarazeni.setBounds(64, 102, 119, 14);
		okno.getContentPane().add(pracovnizarazeni);

		JLabel nastupdozamestnani = new JLabel("Nástup do zamìstnání");
		nastupdozamestnani.setFont(new Font("Ariel", Font.PLAIN, 15));
		nastupdozamestnani.setBounds(38, 137, 154, 14);
		okno.getContentPane().add(nastupdozamestnani);

		JLabel pohlavi = new JLabel("Pohlaví");
		pohlavi.setFont(new Font("Ariel", Font.PLAIN, 15));
		pohlavi.setBounds(143, 162, 49, 18);
		okno.getContentPane().add(pohlavi);

																									//nastavení políèek do kterých budeme psát
		text1 = new JTextField();
		text1.setBounds(197, 70, 196, 20);
		okno.getContentPane().add(text1);
		text1.setColumns(10);

		text2 = new JTextField();
		text2.setColumns(10);
		text2.setBounds(197, 101, 196, 20);
		okno.getContentPane().add(text2);

		text3 = new JTextField();
		text3.setColumns(10);
		text3.setBounds(197, 132, 196, 20);
		okno.getContentPane().add(text3);

		text4 = new JTextField();
		text4.setBounds(197, 163, 196, 20);
		okno.getContentPane().add(text4);
		text4.setColumns(10);


		JButton tlacitko = new JButton("Odeslat");
		tlacitko.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)											//proces výpisu do textového souboru
			{
				String jmeno=text1.getText();
				String zarazeni=text2.getText();
				String nastup=text3.getText();
				String pohlavi=text4.getText();

			try (BufferedWriter vypis = new BufferedWriter(new FileWriter("Zamìstnanci.txt", true)))
				{
					vypis.write(jmeno + ", ");
					vypis.write(zarazeni + ", ");
					vypis.write(nastup + ", ");
					vypis.write(pohlavi);
					vypis.newLine();
					JOptionPane.showMessageDialog(null, "Zápis úspìšnì proveden!");
				}
				catch (Exception e1)
				{
					JOptionPane.showMessageDialog(null, "Zápis nelze provézt!");
				}
			}
		});
		tlacitko.setBounds(170, 214, 89, 23);
		okno.getContentPane().add(tlacitko);
	}
}