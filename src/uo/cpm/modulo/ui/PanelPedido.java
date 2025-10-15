package uo.cpm.modulo.ui;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;

import uo.cpm.modulo.model.Articulo;
import net.miginfocom.swing.MigLayout;

public class PanelPedido extends JPanel {
	private static final long serialVersionUID = 1L;
	private VentanaCarrito vP;
	private Articulo articulo;
	private JPanel panelACI;
	private JPanel panelACC;
	private JButton btEliminar;
	private JLabel lblNewLabel;
	private JSpinner spUnidades;

	public PanelPedido(VentanaCarrito vP, Articulo a)  {
		this.vP = vP;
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
			panelACI.add(getLblNewLabel(), "cell 0 0");
		}
		return panelACI;
	}
	private JPanel getPanelACC() {
		if (panelACC == null) {
			panelACC = new JPanel();
			panelACC.setLayout(new BorderLayout(0, 0));
			panelACC.add(getBtEliminar());
			panelACC.add(getSpUnidades(), BorderLayout.SOUTH);
		}
		return panelACC;
	}
	private JButton getBtEliminar() {
		if (btEliminar == null) {
			btEliminar = new JButton("Eliminar");
			btEliminar.setMnemonic('E');
			btEliminar.addActionListener(vP.getEventoEliminar());
			btEliminar.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btEliminar.setActionCommand(articulo.getCodigo());
		}
		return btEliminar;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("New label");
			lblNewLabel.setText(articulo.stringResumen());
		}
		return lblNewLabel;
	}
	public JSpinner getSpUnidades() {
		if (spUnidades == null) {
			spUnidades = new JSpinner();
			spUnidades.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
		}
		return spUnidades;
	}
}
