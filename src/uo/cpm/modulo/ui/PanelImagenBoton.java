package uo.cpm.modulo.ui;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;

import uo.cpm.modulo.model.Articulo;
import net.miginfocom.swing.MigLayout;


public class PanelImagenBoton extends JPanel {
	private static final long serialVersionUID = 1L;
	private VentanaComanda vP;
	private Articulo articulo;
	private JPanel panelACI;
	private JButton btPizza;
	private JPanel panelACC;
	private JTextPane txInfo;
	private JPanel panel;
	private JSpinner spinner;

	public PanelImagenBoton(VentanaComanda vP, Articulo a)  {
		this.vP = vP;
		this.articulo = a;
		setBorder(new LineBorder(Color.LIGHT_GRAY, 2));
		setBackground(Color.white);
		setLayout(new GridLayout(1,5,0,0));
		add(getPanelACI());
		add(getPanelACC());
	}
	
	private void adaptarImagenBtn(){
		  Image imgOriginal = (new ImageIcon (PanelImagenBoton.class.getResource("/img/"+articulo.getCodigo()+".png"))).getImage();
		  Image imgEscalada = imgOriginal.getScaledInstance((int) (90), (int) (90),Image.SCALE_SMOOTH);
		  getBtPizza().setIcon(new ImageIcon(imgEscalada));
		  
		  
	}
	private JPanel getPanelACI() {
		if (panelACI == null) {
			panelACI = new JPanel();
			panelACI.setLayout(new MigLayout("", "[207.00px,grow]", "[237.00px][33.00,grow]"));
			panelACI.add(getBtPizza(), "cell 0 0,grow");
			panelACI.add(getPanel(), "cell 0 1,grow");
		}
		return panelACI;
	}
	private JButton getBtPizza() {
		if (btPizza == null) {
			btPizza = new JButton("");
			btPizza.setToolTipText("Presione para a\u00F1adir una unidad a su pedido");
			btPizza.addActionListener(vP.getEventoAñadir());
			btPizza.setActionCommand(articulo.getCodigo());
			adaptarImagenBtn();
		}
		return btPizza;
	}
	private JPanel getPanelACC() {
		if (panelACC == null) {
			panelACC = new JPanel();
			panelACC.setLayout(new MigLayout("", "[128px,grow]", "[276px,grow]"));
			panelACC.add(getTxInfo(), "cell 0 0,grow");
		}
		return panelACC;
	}
	private JTextPane getTxInfo() {
		if (txInfo == null) {
			txInfo = new JTextPane();
			txInfo.setText(articulo.getInfo());
			txInfo.setEditable(false);
		}
		return txInfo;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
			panel.add(getSpinner());
		}
		return panel;
	}
	public JSpinner getSpinner() {
		if (spinner == null) {
			spinner = new JSpinner();
			spinner.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
		}
		return spinner;
	}
}
