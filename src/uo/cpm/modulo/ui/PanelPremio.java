package uo.cpm.modulo.ui;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;

import uo.cpm.modulo.model.Articulo;
import net.miginfocom.swing.MigLayout;

public class PanelPremio extends JPanel {
	private static final long serialVersionUID = 1L;
	private Articulo articulo;
	private JPanel panelACI;
	private JPanel panelACC;
	private JLabel lbImagen;
	private JLabel lbPremio;

	public PanelPremio( Articulo a)  {
		this.articulo = a;
		setBorder(new LineBorder(Color.LIGHT_GRAY, 2));
		setBackground(Color.white);
		setLayout(new GridLayout(1,5,0,0));
		add(getPanelACI());
		add(getPanelACC());
	}
	
	private JPanel getPanelACI() {
		if (panelACI == null) {
			panelACI = new JPanel();
			panelACI.setLayout(new MigLayout("", "[207.00px]", "[276px]"));
			panelACI.add(getLbImagen(), "cell 0 0");
		}
		return panelACI;
	}
	private JPanel getPanelACC() {
		if (panelACC == null) {
			panelACC = new JPanel();
			panelACC.setLayout(new BorderLayout(0, 0));
			panelACC.add(getLbPremio());
		}
		return panelACC;
	}
	private void adaptarImagenBtn(){
		  Image imgOriginal = (new ImageIcon (PanelImagenBoton.class.getResource("/img/"+articulo.getCodigo()+".png"))).getImage();
		  Image imgEscalada = imgOriginal.getScaledInstance((int) (90), (int) (90),Image.SCALE_SMOOTH);
		  getLbImagen().setIcon(new ImageIcon(imgEscalada));
		  
		  
	}
	private JLabel getLbImagen() {
		if (lbImagen == null) {
			lbImagen = new JLabel("");
			adaptarImagenBtn();
		}
		return lbImagen;
	}
	private JLabel getLbPremio() {
		if (lbPremio == null) {
			lbPremio = new JLabel(articulo.getDenomincacion());
			lbPremio.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbPremio;
	}
}
