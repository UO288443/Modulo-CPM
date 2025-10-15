package uo.cpm.modulo.ui;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextPane;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FinalizarComanda extends JDialog {

	private static final long serialVersionUID = -7770767551487818162L;
	private JPanel contentPane;
	private JPanel panelNorte;
	private JPanel panelCentral;
	private JPanel panelSur;
	private JButton btConfirmar;
	private JLabel lbEncabezado;
	private JPanel panelCentroCento;
	private JPanel panelCentroSur;
	private JTextPane txtpnObvservaciones;
	private JTextPane textPaneResumenComanda;
	private VentanaComanda ventanaComanda;

	public FinalizarComanda(VentanaComanda ventanaComanda) {
//		setModal(true);
		this.ventanaComanda = ventanaComanda;
		setIconImage(Toolkit.getDefaultToolkit().getImage(FinalizarComanda.class.getResource("/img/logo.png")));
		setTitle("Freddy Fazbear's Pizza: Finalizar la comanda");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 726, 517);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelNorte(), BorderLayout.NORTH);
		contentPane.add(getPanelCentral(), BorderLayout.CENTER);
		contentPane.add(getPanelSur(), BorderLayout.SOUTH);
	}

	public VentanaComanda getVentanaComanda() {
		return ventanaComanda;
	}

	private JPanel getPanelNorte() {
		if (panelNorte == null) {
			panelNorte = new JPanel();
			panelNorte.add(getLbEncabezado());
		}
		return panelNorte;
	}

	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(0, 1, 0, 0));
			panelCentral.add(getPanelCentroCento());
			panelCentral.add(getPanelCentroSur());
		}
		return panelCentral;
	}

	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelSur.add(getBtConfirmar());
		}
		return panelSur;
	}

	private JButton getBtConfirmar() {
		if (btConfirmar == null) {
			btConfirmar = new JButton("Confirmar");
			btConfirmar.setMnemonic('C');
			btConfirmar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					pasarAFinalizar();
				}
			});
		}
		return btConfirmar;
	}

	private JLabel getLbEncabezado() {
		if (lbEncabezado == null) {
			lbEncabezado = new JLabel("Resumen de su comanda:");
			lbEncabezado.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		}
		return lbEncabezado;
	}

	private JPanel getPanelCentroCento() {
		if (panelCentroCento == null) {
			panelCentroCento = new JPanel();
			panelCentroCento.setLayout(new GridLayout(0, 1, 0, 0));
			panelCentroCento.add(getTextPaneResumenComanda());
		}
		return panelCentroCento;
	}

	private JPanel getPanelCentroSur() {
		if (panelCentroSur == null) {
			panelCentroSur = new JPanel();
			panelCentroSur.setLayout(new GridLayout(0, 1, 0, 0));
			panelCentroSur.add(getTxtpnObvservaciones());
		}
		return panelCentroSur;
	}

	private JTextPane getTxtpnObvservaciones() {
		if (txtpnObvservaciones == null) {
			txtpnObvservaciones = new JTextPane();
			txtpnObvservaciones.setEnabled(true);
			txtpnObvservaciones.setEditable(true);
			txtpnObvservaciones.setText("Obvservaciones:");
		}
		return txtpnObvservaciones;
	}

	private JTextPane getTextPaneResumenComanda() {
		if (textPaneResumenComanda == null) {
			textPaneResumenComanda = new JTextPane();
			textPaneResumenComanda.setEditable(false);
			textPaneResumenComanda.setText(ventanaComanda.getPizzeria().getResumenComanda());
		}
		return textPaneResumenComanda;
	}

	private void pasarAFinalizar() {
		JOptionPane.showMessageDialog(this, "Pedido realizado correctamente");
		grabarPedido();
		ventanaComanda.deshabilitaSiguiente();
		if (!ventanaComanda.getPizzeria().seHaJugado()) {
			int respuesta = JOptionPane.showConfirmDialog(this,
					"¿Desea jugar a nuestro juego? Solo puede realizar una partida por reserva.");

			if (respuesta == JOptionPane.YES_OPTION) {
				mostrarJuego();
				inicializarComanda();
			} else {
				inicializarComanda();
				dispose();
			}
		} else {
			inicializarComanda();
			dispose();
		}
	}

	private void inicializarComanda() {
		ventanaComanda.getPizzeria().reiniciarComanda();
		ventanaComanda.getLbPrecio().setText("0");
	}

	private void mostrarJuego() {
		ventanaComanda.getvP().getPizzeria().jugar();
		VentanaJuego ventanaJuego = new VentanaJuego(this);
		ventanaJuego.setLocationRelativeTo(this);
		ventanaJuego.setModal(false);
		
		this.setEnabled(false);
		
		ventanaJuego.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosed(java.awt.event.WindowEvent e) {
				setEnabled(true);
				toFront();
			}
		});
		ventanaJuego.setVisible(true);
	}

	private void grabarPedido() {
		ventanaComanda.getvP().getPizzeria().grabarPedido(getTxtpnObvservaciones()
				.getText()
				, ventanaComanda.getvP().getNumeroDeReserva());
	}
}
