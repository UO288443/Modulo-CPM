package uo.cpm.modulo.ui;


import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import uo.cpm.modulo.model.Articulo;
import uo.cpm.modulo.service.Pizzeria;

import java.awt.Toolkit;
import java.util.List;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.GridLayout;

public class VentanaPremios extends JDialog {
	private static final long serialVersionUID = -4547474007551445539L;
	private JPanel contentPane;

	private VentanaJuego ventanaJuego;
	private JPanel panelPremios;
	private JLabel lbPremios;
	
	public VentanaPremios(VentanaJuego ventanaJuego) {
		setTitle("Freddy Fazbear's Pizza: Premios obtenido");
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaPremios.class.getResource("/img/logo.png")));
		this.ventanaJuego=ventanaJuego;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 709, 497);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setModal(true);
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelPremios(), BorderLayout.CENTER);
		contentPane.add(getLbPremios(), BorderLayout.NORTH); 
	}

	private JPanel getPanelPremios() {
		if (panelPremios == null) {
			panelPremios = new JPanel();
			panelPremios.setLayout(new GridLayout(0, 1, 0, 0));
			creaPanelesArticulos();

		}
		return panelPremios;
	}
	private JLabel getLbPremios() {
		if (lbPremios == null) {
			lbPremios = new JLabel("Premios obtenidos:");
			lbPremios.setHorizontalAlignment(SwingConstants.CENTER);
			lbPremios.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 28));
		}
		return lbPremios;
	}
	
	
	private void creaPanelesArticulos() {
		getPanelPremios().removeAll();
		PanelPremio elemento;
//		for (int i = 0; i < pizzeria.getArticulosCarta().length; i++) {
//			elemento = new PanelImagenBoton(this, pizzeria.getArticulo(i));
//			getPnArticulos().add(elemento);
//		}
		Pizzeria pizzeria = ventanaJuego.getFinalizarComanda().getVentanaComanda().getvP().getPizzeria();
		List<Articulo> a = pizzeria.getPremiosList(ventanaJuego.getJuego());
		if(a==null) {
			JOptionPane.showMessageDialog(this, "No has obtenido ningun premio");
			this.dispose();
		}else {
			for(int i =0; i<a.size();i++) {
				elemento = new PanelPremio(a.get(i));
				getPanelPremios().add(elemento);
			}
		}
		
	}
}
