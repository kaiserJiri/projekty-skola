package tlacitko;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JTextPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.CardLayout;
import java.awt.BorderLayout;
import javax.swing.BoxLayout;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import net.miginfocom.swing.MigLayout;
import java.awt.GridLayout;

public class tlacitko2 {

	private JFrame HollyMolly;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tlacitko2 window = new tlacitko2();
					window.HollyMolly.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public tlacitko2() {
		initialize();
	}

	private void initialize() {
		HollyMolly = new JFrame();
		HollyMolly.setBackground(Color.GRAY);
		HollyMolly.setTitle("Holly Molly");
		HollyMolly.getContentPane().setBackground(Color.GRAY);
		HollyMolly.setBounds(100, 100, 450, 754);
		HollyMolly.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JButton tlacak = new JButton("Holly Molly");
		tlacak.setBounds(127, 11, 162, 38);
		tlacak.setForeground(Color.BLACK);
		tlacak.setBackground(Color.WHITE);
		tlacak.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
				
				JTextPane textak = new JTextPane();
				textak.setBounds(20, 60, 359, 168);
				HollyMolly.getContentPane().add(textak);
				textak.setText("Abe Beats\r\n" + 
						"Milion\r\n" + 
						"Holly Molly, Koka Kola, koala (hey)\r\n" + 
						"Holly Molly, Koka Kola, koala\r\n" + 
						"Holly Molly, Koka Kola, koala\r\n" + 
						"Holly Molly, Koka Kola, koala\r\n" + 
						"Holly Molly, Koka Kola, koala\r\n" + 
						"Holly Molly, Koka Kola, Koka Kola, koka koala\r\n" + 
						"Holly Molly (hey)\r\n" + 
						"Holly Hannah Montana (Miley, kush)\r\n" + 
						"Ganja, Marihuana\r\n" + 
						"Sedim vysoko, pomalu nas·v·m\r\n" + 
						"To je, to je Koka Kola, koala\r\n" + 
						"Holly Molly (hey)\r\n" + 
						"Holly Hannah Montana (Miley, kush)\r\n" + 
						"Ganja, Marihuana\r\n" + 
						"Sedim vysoko, pomalu nas·v·m\r\n" + 
						"To je, to je Koka Kola, koala\r\n" + 
						"Z kluka je chlap (chlap)\r\n" + 
						"Ale m·m furt stejnej hlad (hlad)\r\n" + 
						"Chci cash, cash, cash, ûe ho nespoËÌt·ö jak m·k (m·k)\r\n" + 
						"Jestli ty nechceö, jsi cock (cock)\r\n" + 
						"Jsem soudce, porota i kat (kat)\r\n" + 
						"Po¯·d bavÌ mÏ ti dÏlat tlak (ej)\r\n" + 
						"Fabie Ëernej lak (lak)\r\n" + 
						"Lambo bude pak (pak)\r\n" + 
						"Meleö jak ûensk·, kvak (kvak)\r\n" + 
						"Jakube dÏl·ö to jak?\r\n" + 
						"Jakube dÏl·ö to jak?\r\n" + 
						"Ty mazej do pr·ce h·kovat\r\n" + 
						"Nem˘ûeö dejchat, vakuum, ay\r\n" + 
						"Zmrdi fuck off\r\n" + 
						"Zmrdi, zmrdi fuck off\r\n" + 
						"Do hrobu chci Gucci, Gucci, Gucci, Gucci frak (frak)\r\n" + 
						"A zlat˝ zuby flex (flex)\r\n" + 
						"Na mou ex (ex)\r\n" + 
						"Ona je p¯Ìliö dope (dope)\r\n" + 
						"Kolem mÏ kush cloud (cloud)\r\n" + 
						"Asi jsem cantare\r\n" + 
						"Pak si d·m restart\r\n" + 
						"A r·no zase snÌd·me pan·ky a kafe (kafe)\r\n" + 
						"Fendi, Gucci, Bape (Bape hey)\r\n" + 
						"Moje SL bylo za pade (pade hey)\r\n" + 
						"Moje flow teËe jak Labe (Labe)\r\n" + 
						"More navûdy budu tady (ej)\r\n" + 
						"Nalej mi sake\r\n" + 
						"Anebo öÛ\r\n" + 
						"Holly Molly (hey)\r\n" + 
						"Holly Hannah Montana (Miley, kush)\r\n" + 
						"Ganja, marihuana\r\n" + 
						"Sedim vysoko, pomalu nas·v·m\r\n" + 
						"To je, to je Koka Kola, koala\r\n" + 
						"Holly Molly (hey)\r\n" + 
						"Holly Hannah Montana (Miley, kush)\r\n" + 
						"Ganja, marihuana\r\n" + 
						"Sedim vysoko, pomalu nas·v·m\r\n" + 
						"To je, to je Koka Kola, koala\r\n" + 
						"Dope, dope, dope, dope, dope (ay)\r\n" + 
						"ProË ta tvoje flow uû tak nekope? (ay)\r\n" + 
						"OtaznÌky, dozvÌte se potÈ (kdy?)\r\n" + 
						"Miluju to, kdyû je plnej kotel (ay)\r\n" + 
						"A vûdycky jedu tok myölenek a nikdy shit (shit)\r\n" + 
						"Ta pr·ce nese body mi, chci vöechno nebo nic (ay)\r\n" + 
						"Nebude velkej profit, tak jebu to do huby (fuck you)\r\n" + 
						"»asu nem·m nekoneËno\r\n" + 
						"Jedu skrz Hollyweed, to je m˘j svÏt (ay)\r\n" + 
						"éiju raplife, jdu si pro sv˘j cash\r\n" + 
						"Kaûd˝ r·no dÏkuju ti, feel so blessed\r\n" + 
						"Za to, ûe tu ûijeme d·l no stress\r\n" + 
						"Jedu skrz Hollyweed, to je m˘j svÏt (skrrt)\r\n" + 
						"éiju rap life, jdu si pro sv˘j cash (ay)\r\n" + 
						"Kaûd˝ r·no dÏkuju ti, feel so blessed\r\n" + 
						"Za to, ûe tu ûijeme\r\n" + 
						"Holly Molly (hey)\r\n" + 
						"Holly Hannah Montana (Miley, kush)\r\n" + 
						"Ganja, marihuana\r\n" + 
						"Sedim vysoko, pomalu nas·v·m\r\n" + 
						"To je, to je Koka Kola, koala\r\n" + 
						"Holly Molly (hey)\r\n" + 
						"Holly Hannah Montana (Miley, kush)\r\n" + 
						"Ganja, marihuana\r\n" + 
						"Sedim vysoko, pomalu nas·v·m\r\n" + 
						"To je, to je Koka Kola, koala\r\n" + 
						"Ay, ay (S-club 27)\r\n" + 
						"Zmrdi si nevidÏj nos (nos)\r\n" + 
						"Prej fetuju fakt moc (moc)\r\n" + 
						"Jakube co si to snÏd\r\n" + 
						"Tak cos (cos)\r\n" + 
						"Jakube co si to snÏd\r\n" + 
						"Tak co sis dal\r\n" + 
						"Nenuù Kanabis aby kanibal\r\n" + 
						"A mÏ bejt Kalibos\r\n" + 
						"Nenuù Kanabis aby kanibal\r\n" + 
						"A mÏ bejt Kalibos\r\n" + 
						"G·dûo, g·dûo, g·dûo mluvÌme o muzice\r\n" + 
						"ProjÌûdÌme mezitÌm noËnÌ ulice\r\n" + 
						"Dope m· nabito spoustu munice\r\n" + 
						"Top grade kanabis, ganja, kytice\r\n" + 
						"V noci to zaËÌn·\r\n" + 
						"V noci je end\r\n" + 
						"NÏkdy aû na t¯etÌ den\r\n" + 
						"NechtÏj n·s potkat\r\n" + 
						"Kdyû vyjdeme ven\r\n" + 
						"Logic je den jeden\r\n" + 
						"Jako J.one\r\n" + 
						"NevÌm\r\n" + 
						"Co to je\r\n" + 
						"No, klidnÏ si d·m\r\n" + 
						"Piju jak D·n\r\n" + 
						"Neptej se mÏ\r\n" + 
						"Jestli m·m\r\n" + 
						"Jestli m·m, no tak ti stejnÏ ned·m\r\n" + 
						"S·m m·lo m·m\r\n" + 
						"Dej mi moje love\r\n" + 
						"P¯Ìmo do ruky ty gec\r\n" + 
						"M˘j rap je palivo pro zmrdy, ty ne\r\n" + 
						"VidÌö mi do ruky\r\n" + 
						"Tak ¯ekni mi, voco ti de\r\n" + 
						"Prej m·me tady bejt navûdy a ty ne\r\n" + 
						"änyyyt (nyyyt, nyyyt, nyyyt)");
						
						textak.setSize(300 , 1200);
			}
		});
		HollyMolly.getContentPane().setLayout(null);
		HollyMolly.getContentPane().add(tlacak);
		
		
	}
}
