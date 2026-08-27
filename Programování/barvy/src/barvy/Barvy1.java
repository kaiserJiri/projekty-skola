package barvy;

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

public class Barvy1 {

	private JFrame frame;
	private JTextField R;
	private JTextField G;
	private JTextField B;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Barvy1 window = new Barvy1();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Barvy1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.WEST);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[]{32, 0, 0};
		gbl_panel.rowHeights = new int[]{0, 0, 80, 0, 0, 0, 0, 0};
		gbl_panel.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
		gbl_panel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		panel.setLayout(gbl_panel);
		
		JLabel lblNewLabel = new JLabel("R");
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel.anchor = GridBagConstraints.EAST;
		gbc_lblNewLabel.gridx = 0;
		gbc_lblNewLabel.gridy = 3;
		panel.add(lblNewLabel, gbc_lblNewLabel);
		
		R = new JTextField();
		GridBagConstraints gbc_R = new GridBagConstraints();
		gbc_R.insets = new Insets(0, 0, 5, 0);
		gbc_R.fill = GridBagConstraints.HORIZONTAL;
		gbc_R.gridx = 1;
		gbc_R.gridy = 3;
		panel.add(R, gbc_R);
		R.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("G");
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_1.anchor = GridBagConstraints.EAST;
		gbc_lblNewLabel_1.gridx = 0;
		gbc_lblNewLabel_1.gridy = 4;
		panel.add(lblNewLabel_1, gbc_lblNewLabel_1);
		
		G = new JTextField();
		GridBagConstraints gbc_G = new GridBagConstraints();
		gbc_G.insets = new Insets(0, 0, 5, 0);
		gbc_G.fill = GridBagConstraints.HORIZONTAL;
		gbc_G.gridx = 1;
		gbc_G.gridy = 4;
		panel.add(G, gbc_G);
		G.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("B");
		GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
		gbc_lblNewLabel_2.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_2.anchor = GridBagConstraints.EAST;
		gbc_lblNewLabel_2.gridx = 0;
		gbc_lblNewLabel_2.gridy = 5;
		panel.add(lblNewLabel_2, gbc_lblNewLabel_2);
		
		B = new JTextField();
		GridBagConstraints gbc_B = new GridBagConstraints();
		gbc_B.insets = new Insets(0, 0, 5, 0);
		gbc_B.fill = GridBagConstraints.HORIZONTAL;
		gbc_B.gridx = 1;
		gbc_B.gridy = 5;
		panel.add(B, gbc_B);
		B.setColumns(10);
		
		
		
		JPanel panel_1 = new JPanel();
		FlowLayout flowLayout_1 = (FlowLayout) panel_1.getLayout();
		flowLayout_1.setVgap(25);
		frame.getContentPane().add(panel_1, BorderLayout.CENTER);
		
		JPanel blok = new JPanel();
		blok.setBackground(Color.LIGHT_GRAY);
		FlowLayout fl_blok = (FlowLayout) blok.getLayout();
		fl_blok.setHgap(100);
		fl_blok.setVgap(100);
		panel_1.add(blok);
		
		JButton buton = new JButton("P\u0159eve\u010F");
		buton.setBackground(Color.PINK);
		buton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int RED = Integer.parseInt(R.getText());  //ukládá hodnotu z textového pole R
				int GREEN = Integer.parseInt(G.getText());  //ukládá hodnotu z textového pole G
				int BLUE = Integer.parseInt(B.getText());   //ukládá hodnotu z textového pole B
				
				Color barva = new Color(RED, GREEN, BLUE);  //pøevádí zadané hodnoty na RGB spektrum
				blok.setBackground(barva);  //nastaví pozadí na urèité RGB spektrum
			}
		});
		GridBagConstraints gbc_buton = new GridBagConstraints();
		gbc_buton.gridx = 1;
		gbc_buton.gridy = 6;
		panel.add(buton, gbc_buton);
	}

}
