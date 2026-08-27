package color_generator;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.FlowLayout;
import java.awt.Color;


public class index 
	{
	private JFrame okno;
	private JTextField R;
	private JTextField G;
	private JTextField B;
	
	public static void main(String[] args)
		{
		EventQueue.invokeLater(new Runnable()
			{
			public void run()
				{
				try
					{
					index okno2 = new index();
					okno2.okno.setVisible(true);
					}
				catch (Exception e) 
					{
					e.printStackTrace();
					}
				}
			});
		}
	
		public index() 
			{
			initialize();
			}

		private void initialize()
			{
			okno = new JFrame();
			okno.setTitle("Generátor barev");
			okno.setBounds(200, 200, 350, 500);
			okno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			JPanel panel = new JPanel();
			okno.getContentPane().add(panel, BorderLayout.CENTER);
			GridBagLayout pole = new GridBagLayout();

			pole.columnWidths = new int[]{32, 0, 0};
			pole.rowHeights = new int[]{0, 0, 80, 0, 0, 0, 0, 0};
			pole.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
			pole.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
			panel.setLayout(pole);

			JLabel barvaR = new JLabel("R");
			GridBagConstraints gridR = new GridBagConstraints();
			gridR.insets = new Insets(0, 0, 8, 8);
			gridR.anchor = GridBagConstraints.CENTER;
			gridR.gridx = 1;
			gridR.gridy = 3;
			panel.add(barvaR, gridR);
		
			R = new JTextField();
			GridBagConstraints gridR2 = new GridBagConstraints();
			gridR2.insets = new Insets(0, 0, 8, 0);
			gridR2.fill = GridBagConstraints.CENTER;
			gridR2.gridx = 1;
			gridR2.gridy = 3;
			panel.add(R, gridR2);
			R.setColumns(15);


			JLabel barvaG = new JLabel("G");
			GridBagConstraints gridG = new GridBagConstraints();
			gridG.insets = new Insets(0, 0, 8, 8);
			gridG.anchor = GridBagConstraints.CENTER;
			gridG.gridx = 1;
			gridG.gridy = 4;
			panel.add(barvaG, gridG);
		
			G = new JTextField();
			GridBagConstraints gridG2 = new GridBagConstraints();
			gridG2.insets = new Insets(0, 0, 8, 0);
			gridG2.fill = GridBagConstraints.CENTER;
			gridG2.gridx = 1;
			gridG2.gridy = 4;
			panel.add(G, gridG2);
			G.setColumns(15);


			JLabel barvaB = new JLabel("B");
			GridBagConstraints gridB = new GridBagConstraints();
			gridB.insets = new Insets(0, 0, 8, 8);
			gridB.anchor = GridBagConstraints.CENTER;
			gridB.gridx = 1;
			gridB.gridy = 5;
			panel.add(barvaB, gridB);
		
			B = new JTextField();
			GridBagConstraints gridB2 = new GridBagConstraints();
			gridB2.insets = new Insets(0, 0, 8, 0);
			gridB2.fill = GridBagConstraints.CENTER;
			gridB2.gridx = 1;
			gridB2.gridy = 5;
			panel.add(B, gridB2);
			B.setColumns(15);
		
			JPanel panel3 = new JPanel();
			FlowLayout flowLayout_1 = (FlowLayout) panel3.getLayout();
			flowLayout_1.setVgap(30);
			okno.getContentPane().add(panel3, BorderLayout.SOUTH);
		
			JPanel vysledek = new JPanel();
			vysledek.setBackground(Color.gray);
			FlowLayout blok1 = (FlowLayout) vysledek.getLayout();
			blok1.setHgap(100);
			blok1.setVgap(100);
			panel3.add(vysledek);
		
			JButton tlacitko = new JButton("Generovat");
			tlacitko.setBackground(Color.LIGHT_GRAY);
			tlacitko.addActionListener(new ActionListener() 
				{
				public void actionPerformed(ActionEvent e) 
					{
					int cervena = Integer.parseInt(R.getText());  				//èíslo v poli R
					int zelena = Integer.parseInt(G.getText());  				//èíslo v poli G
					int modra = Integer.parseInt(B.getText());   				//èíslo v poli B
					Color barva = new Color(cervena, zelena, modra);
					vysledek.setBackground(barva);  								//výsledná barva
					}
				});
		
			GridBagConstraints grid_tlacitko = new GridBagConstraints();
			grid_tlacitko.gridx = 1;
			grid_tlacitko.gridy = 6;
			panel.add(tlacitko, grid_tlacitko);
			}
	}