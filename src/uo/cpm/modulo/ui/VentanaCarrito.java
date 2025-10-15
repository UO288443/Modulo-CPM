package uo.cpm.modulo.ui;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import uo.cpm.modulo.model.Articulo;

import java.awt.Toolkit;
import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;

public class VentanaCarrito extends JDialog {

	private static final long serialVersionUID = -5178310196211995758L;
	private JPanel contentPane;
	private JLabel lbPedido;
	private JPanel panel;
	private JPanel panelSur;
	private JButton btnCerrar;
	private VentanaComanda ventanaComanda;
	private EventoEliminar eventoEliminar;
	public VentanaCarrito(VentanaComanda ventanaComanda) {
		this.eventoEliminar=new EventoEliminar();
		this.ventanaComanda = ventanaComanda;
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaCarrito.class.getResource("/img/logo.png")));
		setTitle("Freddy Fazbear's Pizza: Carrito");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 680, 552);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setModal(true);
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLbPedido(), BorderLayout.NORTH);
		contentPane.add(getPanel(), BorderLayout.SOUTH);
		contentPane.add(getPanelSur(), BorderLayout.CENTER);
	}
	public EventoEliminar getEventoEliminar() {
		return eventoEliminar;
	}
	private JLabel getLbPedido() {
		if (lbPedido == null) {
			lbPedido = new JLabel("Resumen de su pedido:");
			lbPedido.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 22));
			lbPedido.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbPedido;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getBtnCerrar());
		}
		return panel;
	}
	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelSur.setLayout(new GridLayout(0, 1, 0, 0));
			creaPanelesArticulos();
		}
		return panelSur;
	}
	private JButton getBtnCerrar() {
		if (btnCerrar == null) {
			btnCerrar = new JButton("Cerrar");
			btnCerrar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnCerrar;
	}
	
	
	private void creaPanelesArticulos() {
		getPanelSur().removeAll();
		PanelPedido elemento;
		for(int i =0; i<ventanaComanda.getPizzeria().getComanda().size();i++) {
			elemento = new PanelPedido(this, ventanaComanda.getPizzeria().getComanda().get(i));
			getPanelSur().add(elemento);
		}
	}
	public VentanaComanda getVentanaComanda() {
		return ventanaComanda;
	}
	
	class EventoEliminar implements ActionListener {

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        JButton button = (JButton)e.getSource();
	        String codigo = button.getActionCommand();
	        Articulo articulo = ventanaComanda.getPizzeria().getArticuloByCode(codigo);

	        // Subir la jerarquía de componentes hasta encontrar el PanelPedido
	        Component parent = button.getParent();
	        while (!(parent instanceof PanelPedido) && parent != null) {
	            parent = parent.getParent();
	        }

	        if (parent instanceof PanelPedido) {
	            PanelPedido panel = (PanelPedido) parent;
	            int cantidad = (Integer) panel.getSpUnidades().getValue(); // Obtener el valor del spinner

	            ventanaComanda.getPizzeria().eliminarDeComada(articulo, cantidad);

	            // Refrescar la interfaz
	            creaPanelesArticulos();
	            ventanaComanda.getLbPrecio().setText("Precio: " + String.format("%.2f", ventanaComanda.getPizzeria().getImporte()) + "€");
	            panelSur.revalidate();
	            panelSur.repaint();

	            if (ventanaComanda.getPizzeria().getComanda().isEmpty()) {
	                ventanaComanda.deshabilitaSiguiente();
	            }
	        }
	    }
	}

}
