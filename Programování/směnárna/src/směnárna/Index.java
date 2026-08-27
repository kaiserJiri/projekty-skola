package smìnárna;
import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Component;
import javax.swing.Box;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Index
	{
	private JFrame Prevodnik;
	private JTextField zmeny;

	public static void main(String[] args) 
		{
		EventQueue.invokeLater(new Runnable() 
			{
			public void run() 
				{
				try 
					{
					Index okno = new Index();
					okno.Prevodnik.setVisible(true);
					} 
				catch (Exception e) 
					{
					e.printStackTrace();
					}
				}
			});
		}
	
	public Index() 
		{
		initialize();
		}

	@SuppressWarnings({"rawtypes","unchecked"})
	private void initialize() {
	Prevodnik = new JFrame();
	Prevodnik.setTitle("SMÌNÁRNA");
	Prevodnik.setResizable(false);
	Prevodnik.setSize(400,250);
		
	JPanel name = new JPanel();
	name.setBackground(Color.LIGHT_GRAY);
	Prevodnik.getContentPane().add(name, BorderLayout.NORTH);
	name.setLayout(new FlowLayout(FlowLayout.CENTER, 2, 2));
		
	JPanel menu = new JPanel();
	Prevodnik.getContentPane().add(menu, BorderLayout.CENTER);
		
	JLabel mnozstvi = new JLabel("Množství: ");
	mnozstvi.setBounds(63, 8, 66, 14);	
	zmeny = new JTextField();
	zmeny.setBounds(154, 5, 86, 20);
	zmeny.setColumns(10);
		
	JComboBox mena1 = new JComboBox();												//základní menu
	mena1.setBackground(new Color(0, 150, 255));
	mena1.setModel(new DefaultComboBoxModel(new String[] {"CZK", "USD", "GBP", "EUR", "RUB", "JPY", "CUP"}));
	JComboBox mena2 = new JComboBox();												//menu výsledek
	mena2.setBackground(new Color(0, 210, 0));
	mena2.setModel(new DefaultComboBoxModel(new String[] {"CZK", "USD", "GBP", "EUR", "RUB", "JPY", "CUP"}));
		
	JLabel text = new JLabel("Množství: ");											//zadání množství mìny
	menu.add(text);
	menu.add(zmeny);
		
	Component vertical1 = Box.createVerticalStrut(0);
	menu.add(vertical1);
	menu.add(mena1);
	menu.add(mena2);
		
	JButton vypocet = new JButton("VYPOÈÍTAT");
	vypocet.addActionListener(new ActionListener() 
		{
		public void actionPerformed(ActionEvent args0) 
			{																		//akce po stisknutí tlaèítka "vypoèítat"
			int mnozstvi = Integer.parseInt(zmeny.getText());
			String vyber1 = String.valueOf(mena1.getSelectedItem());
			String vyber2 = String.valueOf(mena2.getSelectedItem());
			JPanel panel = new JPanel();											//panel s výsledkem
			Prevodnik.getContentPane().add(panel, BorderLayout.SOUTH);		
			
			if (mnozstvi > 0)														//do øádku 489 výpoèet hodnoty vybrané mìny na druhou mìnu
				{
				if (vyber1=="CZK")
					{
					if (vyber2 =="GBP")
						{
						double vysledek = mnozstvi * 0.032608;
						JLabel konec = new JLabel();
						panel.add(konec);
						konec.setText(mnozstvi+" CZK je "+vysledek+" GBP");
						konec.setVisible(true);					
						}
					else if (vyber2=="USD")
						{
						double vysledek = mnozstvi * 0.045230;
						JLabel konec = new JLabel();
						panel.add(konec);
						konec.setText(mnozstvi+"CZK je "+vysledek+" USD");
						konec.setVisible(true);											
						}
					else if (vyber2=="EUR")
						{
						double vysledek = mnozstvi * 0.038132;
						JLabel konec = new JLabel();
						panel.add(konec);
						konec.setText(mnozstvi+"CZK je "+vysledek+" EUR");
						konec.setVisible(true);											
						}
					else if (vyber2=="RUB")
						{
						double vysledek = mnozstvi * 0.298770;
						JLabel konec = new JLabel();
						panel.add(konec);
						konec.setText(mnozstvi+" CZK je "+vysledek+" RUB");
						konec.setVisible(true);											
						}
					else if (vyber2=="JPY")
						{
						double vysledek = mnozstvi * 0.202920;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CZK je "+vysledek+" JPY");
						end.setVisible(true);											
						}
					else if (vyber2=="CUP")
						{
						double vysledek = mnozstvi * 1.0884;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CZK je "+vysledek+" CUP");
						end.setVisible(true);											
						}
					}
				
				else if (vyber1=="GBP")					
					{
					if (vyber2=="CZK")
						{
						double vysledek = mnozstvi * 30.51;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" GBP je "+vysledek+" CZK");
						end.setVisible(true);					
						}
					else if (vyber2=="USD")
						{
						double vysledek = mnozstvi * 1.39;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" GBP je "+vysledek+" USD");
						end.setVisible(true);											
						}
					else if (vyber2=="EUR")
						{
						double vysledek = mnozstvi * 1.17;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" GBP je "+vysledek+" EUR");
						end.setVisible(true);											
						}
					else if (vyber2=="RUB")
						{
						double vysledek = mnozstvi * 102.4;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" GBP je "+vysledek+" RUB");
						end.setVisible(true);											
						}
					else if (vyber2=="JPY")
						{
						double vysledek = mnozstvi * 151.3;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" GBP je "+vysledek+" JPY");
						end.setVisible(true);											
						}
					else if (vyber2=="CUP")
						{
						double vysledek = mnozstvi * 33.47;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" GBP je "+vysledek+" CUP");
						end.setVisible(true);											
						}
					}
				
				else if (vyber1=="USD")					
					{
					if (vyber2=="CZK")
						{
						double vysledek = mnozstvi * 21.88;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" USD je "+vysledek+" CZK");
						end.setVisible(true);					
						}
					else if (vyber2=="GBP")
						{
						double vysledek = mnozstvi * 0.72;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" USD je "+vysledek+" GBP");
						end.setVisible(true);											
						}
					else if (vyber2=="EUR")
						{
						double vysledek = mnozstvi * 0.84;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" USD je "+vysledek+" EUR");
						end.setVisible(true);											
						}
					else if (vyber2=="RUB")
						{
						double vysledek = mnozstvi * 73.42;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" USD je "+vysledek+" RUB");
						end.setVisible(true);											
						}
					else if (vyber2=="JPY")
						{
						double vysledek = mnozstvi * 108.47;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" USD je "+vysledek+" JPY");
						end.setVisible(true);											
						}
					else if (vyber2=="CUP")
						{
						double vysledek = mnozstvi * 24;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" USD je "+vysledek+" CUP");
						end.setVisible(true);											
						}
					}
				
				else if (vyber1=="EUR")					
					{
					if (vyber2=="CZK")
						{
						double vysledek = mnozstvi * 26.18;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" EUR je "+vysledek+" CZK");
						end.setVisible(true);					
						}
					else if (vyber2=="GBP")
						{
						double vysledek = mnozstvi * 0.86;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" EUR je "+vysledek+" GBP");
						end.setVisible(true);											
						}
					else if (vyber2=="USD")
						{
						double vysledek = mnozstvi * 1.2;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" EUR je "+vysledek+" USD");
						end.setVisible(true);											
						}
					else if (vyber2=="RUB")
						{
						double vysledek = mnozstvi * 87.86;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" EUR je "+vysledek+" RUB");
						end.setVisible(true);											
						}
					else if (vyber2=="JPY")
						{
						double vysledek = mnozstvi * 129.73;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" EUR je "+vysledek+" JPY");
						end.setVisible(true);											
						}
					else if (vyber2=="CUP")
						{
						double vysledek = mnozstvi * 28.71;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" EUR je "+vysledek+" CUP");
						end.setVisible(true);											
						}
					}
				
				else if (vyber1=="RUB")					
					{
					if (vyber2=="CZK")
						{
						double vysledek = mnozstvi * 0.3;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" RUB je "+vysledek+" CZK");
						end.setVisible(true);					
						}
					else if (vyber2=="GBP")
						{
						double vysledek = mnozstvi * 0.0098;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" RUB je "+vysledek+" GBP");
						end.setVisible(true);											
						}
					else if (vyber2=="USD")
						{
						double vysledek = mnozstvi * 0.014;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" RUB je "+vysledek+" USD");
						end.setVisible(true);											
						}
					else if (vyber2=="EUR")
						{
						double vysledek = mnozstvi * 0.011;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" RUB je "+vysledek+" EUR");
						end.setVisible(true);											
						}
					else if (vyber2=="JPY")
						{
						double vysledek = mnozstvi * 1.47628;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" RUB je "+vysledek+" JPY");
						end.setVisible(true);											
						}
					else if (vyber2=="CUP")
						{
						double vysledek = mnozstvi * 0.33;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" RUB je "+vysledek+" CUP");
						end.setVisible(true);											
						}
					}
				
				else if (vyber1=="JPY")					
					{
					if (vyber2=="CZK")
						{
						double vysledek = mnozstvi * 0.2;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" JPY je "+vysledek+" CZK");
						end.setVisible(true);					
						}
					else if (vyber2=="GBP")
						{
						double vysledek = mnozstvi * 0.0066;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" JPY je "+vysledek+" GBP");
						end.setVisible(true);											
						}
					else if (vyber2=="USD")
						{
						double vysledek = mnozstvi * 0.0092;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" JPY je "+vysledek+" USD");
						end.setVisible(true);											
						}
					else if (vyber2=="EUR")
						{
						double vysledek = mnozstvi * 0.0077;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" JPY je "+vysledek+" EUR");
						end.setVisible(true);											
						}
					else if (vyber2=="RUB")
						{
						double vysledek = mnozstvi * 0.68;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" JPY je "+vysledek+" RUB");
						end.setVisible(true);											
						}
					else if (vyber2=="CUP")
						{
						double vysledek = mnozstvi * 0.22;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" JPY je "+vysledek+" CUP");
						end.setVisible(true);											
						}
					}
				
				else if (vyber1=="CUP")					
					{
					if (vyber2=="CZK")
						{
						double vysledek = mnozstvi * 0.91;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CUP je "+vysledek+" CZK");
						end.setVisible(true);					
						}
					else if (vyber2=="GBP")
						{
						double vysledek = mnozstvi * 0.03;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CUP je "+vysledek+" GBP");
						end.setVisible(true);											
						}
					else if (vyber2=="USD")
						{
						double vysledek = mnozstvi * 0.042;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CUP je "+vysledek+" USD");
						end.setVisible(true);											
						}
					else if (vyber2=="EUR")
						{
						double vysledek = mnozstvi * 0.035;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CUP je "+vysledek+" EUR");
						end.setVisible(true);											
						}
					else if (vyber2=="RUB")
						{
						double vysledek = mnozstvi * 3.06;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CUP je "+vysledek+" RUB");
						end.setVisible(true);											
						}
					else if (vyber2=="JPY")
						{
						double vysledek = mnozstvi * 4.52;
						JLabel end = new JLabel();
						panel.add(end);
						end.setText(mnozstvi+" CUP je "+vysledek+" JPY");
						end.setVisible(true);											
						}
					}
				}
			
			else
				{
				JLabel konec = new JLabel();
				panel.add(konec);
				konec.setText("Zadejte kladné hodnoty!");
				konec.setVisible(true);	
				}
			}
		});
		
		vypocet.setBackground(new Color(50, 205, 50));
		menu.add(vypocet);
		
		Component vertical2 = Box.createVerticalStrut(100);
		menu.add(vertical2);
		
		JButton smazat = new JButton("SMAZAT");														//smazání množství mìny
		smazat.addActionListener(new ActionListener() 
			{
			public void actionPerformed(ActionEvent e) 
				{
				zmeny.setText(null);
				}
			});
		
		smazat.setBackground(new Color(255, 0, 0));
		menu.add(smazat);
		}
	}