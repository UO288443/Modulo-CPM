package uo.cpm.modulo.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import uo.cpm.modulo.model.Reserva;
import uo.cpm.modulo.service.Pizzeria;

import java.awt.Toolkit;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;

import java.awt.event.ActionEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JSeparator;
import javax.swing.KeyStroke;
import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;
import javax.help.*;
import java.net.*;
import java.io.*;
import java.awt.Color;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = -196155815904383497L;
	private JPanel contentPane;
	private JPanel panelNorte;
	private JPanel panelCentral;
	private JLabel lbTitulo;
	private JPanel panelSur;
	private JButton btBorrarDatos;
	private JButton btRealizarComanda;
	private JLabel lbDni;
	private JLabel lbCodeReserva;
	private JTextField txDni;
	private JTextField txCodigoReserva;
	private boolean accedido = false;
	private Pizzeria pizzeria = new Pizzeria();
	private JMenuBar menuBar;
	private JMenu mnComanda;
	private JMenu mnAyuda;
	private JMenuItem mntmSalir;
	private JMenuItem mntmContenidos;
	private JMenuItem mntmNuevo;
	private JSeparator separator;
	private JMenuItem mntmAcercaDe;
	private JSeparator separator_1;

	/**
	 * Create the frame.
	 */
	public VentanaPrincipal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaPrincipal.class.getResource("/img/logo.png")));
		setTitle("Freddy Fazbear's Pizza ");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 564, 627);
		setJMenuBar(getMenuBar_1());
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 240, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelNorte(), BorderLayout.NORTH);
		contentPane.add(getPanelCentral(), BorderLayout.CENTER);
		contentPane.add(getPanelSur(), BorderLayout.SOUTH);
		
		cargaAyuda();
	}

	public Pizzeria getPizzeria() {
		return pizzeria;
	}

	private JPanel getPanelNorte() {
		if (panelNorte == null) {
			panelNorte = new JPanel();
			panelNorte.setBackground(new Color(240, 240, 240));
			panelNorte.setLayout(new GridLayout(0, 1, 0, 0));
			panelNorte.add(getLbTitulo());
		}
		return panelNorte;
	}

	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelNorte.setBackground(new Color(240, 240, 240));
			GridBagLayout gbl_panelCentral = new GridBagLayout();
			gbl_panelCentral.columnWidths = new int[] { 50, 150, 50, 150, 50, 0 }; // Ajustar anchos
			gbl_panelCentral.rowHeights = new int[] { 30, 30, 0 }; // Ajustar alturas de filas
			gbl_panelCentral.columnWeights = new double[] { 0.0, 1.0, 0.0, 1.0, 0.0, Double.MIN_VALUE };
			gbl_panelCentral.rowWeights = new double[] { 0.2, 0.0, 0.2 }; // Peso para espaciado controlado
			panelCentral.setLayout(gbl_panelCentral);

			// Etiqueta DNI
			GridBagConstraints gbc_lbDni = new GridBagConstraints();
			gbc_lbDni.anchor = GridBagConstraints.EAST;
			gbc_lbDni.insets = new Insets(20, 5, 5, 5); // Espaciado arriba
			gbc_lbDni.gridx = 0;
			gbc_lbDni.gridy = 0;
			panelCentral.add(getLbDni(), gbc_lbDni);

			// Campo de texto DNI
			GridBagConstraints gbc_txDni = new GridBagConstraints();
			gbc_txDni.fill = GridBagConstraints.HORIZONTAL;
			gbc_txDni.insets = new Insets(20, 5, 5, 5); // Espaciado arriba
			gbc_txDni.gridx = 1;
			gbc_txDni.gridy = 0;
			panelCentral.add(getTxDni(), gbc_txDni);

			// Etiqueta Código de Reserva
			GridBagConstraints gbc_lbCodeReserva = new GridBagConstraints();
			gbc_lbCodeReserva.anchor = GridBagConstraints.EAST;
			gbc_lbCodeReserva.insets = new Insets(5, 5, 5, 5);
			gbc_lbCodeReserva.gridx = 0;
			gbc_lbCodeReserva.gridy = 1;
			panelCentral.add(getLbCodeReserva(), gbc_lbCodeReserva);

			// Campo de texto Código de Reserva
			GridBagConstraints gbc_txCodigoReserva = new GridBagConstraints();
			gbc_txCodigoReserva.fill = GridBagConstraints.HORIZONTAL;
			gbc_txCodigoReserva.insets = new Insets(5, 5, 5, 5);
			gbc_txCodigoReserva.gridx = 1;
			gbc_txCodigoReserva.gridy = 1;
			panelCentral.add(getTxCodigoReserva(), gbc_txCodigoReserva);
		}
		return panelCentral;
	}

	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("Freddy Fazbear's Pizza ");
			lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lbTitulo.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 30));
		}
		return lbTitulo;
	}

	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelNorte.setBackground(new Color(240, 240, 240));
			panelSur.add(getBtBorrarDatos());
			panelSur.add(getBtRealizarComanda());
		}
		return panelSur;
	}

	private JButton getBtBorrarDatos() {
		if (btBorrarDatos == null) {
			btBorrarDatos = new JButton("Borrar datos");
			btBorrarDatos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					finalizar();
				}
			});
			btBorrarDatos.setMnemonic('B');
		}
		return btBorrarDatos;
	}

	private JButton getBtRealizarComanda() {
		if (btRealizarComanda == null) {
			btRealizarComanda = new JButton("Realizar comanda");
			btRealizarComanda.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					compruebaDatos();
				}
			});
			btRealizarComanda.setMnemonic('R');
		}
		return btRealizarComanda;
	}

	private void compruebaDatos() {
		if (accedido) {
			mostrarVentanaComanda();
		} else {
			String code = getTxCodigoReserva().getText();
			String dni = getTxDni().getText();

			if (dni.isBlank() || code.isBlank()) {
				lanzaError("Alguno de los datos introducidos están en blanco");
				return;
			}

			if (code.contains("@")) {
				lanzaError("El código no puede contener el carácter @");
				return;
			}

			Reserva r = new Reserva();
			boolean tieneReserva = r.tieneReserva(dni,code);
			if (tieneReserva) {
				r.actualizaFichero(dni, code);
				accedido = true;
				getTxCodigoReserva().setEditable(false);
				getTxDni().setEditable(false);
				mostrarVentanaComanda();
			} else {
				lanzaError("Sus datos no figuran con ninguna reserva");
			}
		}

	}

	private void lanzaError(String msg) {
		JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);

	}

	private JLabel getLbDni() {
		if (lbDni == null) {
			lbDni = new JLabel("Introduzca su DNI:");
			lbDni.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lbDni.setDisplayedMnemonic('D');
			lbDni.setLabelFor(getTxDni());
		}
		return lbDni;
	}

	private JLabel getLbCodeReserva() {
		if (lbCodeReserva == null) {
			lbCodeReserva = new JLabel("Introduzca su codigo de reserva:");
			lbCodeReserva.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lbCodeReserva.setDisplayedMnemonic('I');
			lbCodeReserva.setLabelFor(getTxCodigoReserva());
		}
		return lbCodeReserva;
	}

	private JTextField getTxDni() {
		if (txDni == null) {
			txDni = new JTextField();
			txDni.setColumns(10);
		}
		return txDni;
	}

	private JTextField getTxCodigoReserva() {
		if (txCodigoReserva == null) {
			txCodigoReserva = new JTextField();
			txCodigoReserva.setText("");
			txCodigoReserva.setColumns(10);
		}
		return txCodigoReserva;
	}

	private void mostrarVentanaComanda() {
		VentanaComanda ventanaComanda = new VentanaComanda(this);
		ventanaComanda.setModal(false); // <-- ¡IMPORTANTE!
		ventanaComanda.setLocationRelativeTo(this);

		// Desactiva la ventana principal mientras está abierta
		this.setEnabled(false);

		// Cuando se cierre, se reactiva
		ventanaComanda.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosed(java.awt.event.WindowEvent e) {
				setEnabled(true);
				toFront();
			}
		});

		ventanaComanda.setVisible(true);
	}


	private void finalizar() {
		String contraseña = JOptionPane.showInputDialog(null, "Ingrese la contraseña para finalizar:", "Autenticación",
				JOptionPane.PLAIN_MESSAGE);

		if ("Administrador1".equals(contraseña)) {
			pizzeria.nuevaComanda();
			accedido = false;
			getTxCodigoReserva().setText("");
			getTxDni().setText("");
			//nuevo
			getTxCodigoReserva().setEditable(true);
			getTxDni().setEditable(true);
			getTxCodigoReserva().setText("");
			getTxDni().setText("");
			pizzeria.nuevaComanda();
		}
	}

	private void cargaAyuda() {

		URL hsURL;
		HelpSet hs;

		try {
			File fichero = new File("help/ayuda.hs");
			hsURL = fichero.toURI().toURL();
			hs = new HelpSet(null, hsURL);
		}

		catch (Exception e) {
			System.out.println("Ayuda no encontrada");
			return;
		}

		HelpBroker hb = hs.createHelpBroker();
		hb.initPresentation();

		hb.enableHelpKey(getRootPane(), "intro", hs);
		hb.enableHelpOnButton(getMntmContenidos(), "intro", hs);
		// hb.enableHelp(getJMenuBar(), "intro", hs);
	}

	private JMenuBar getMenuBar_1() {
		if (menuBar == null) {
			menuBar = new JMenuBar();
			menuBar.setBackground(new Color(0, 0, 255));
			menuBar.add(getMnComanda());
			menuBar.add(getMnAyuda());
		}
		return menuBar;
	}

	private JMenu getMnComanda() {
		if (mnComanda == null) {
			mnComanda = new JMenu("Comanda");
			mnComanda.setMnemonic('C');
			mnComanda.add(getMntmNuevo());
			mnComanda.add(getSeparator());
			mnComanda.add(getMntmSalir());
		}
		return mnComanda;
	}

	private JMenu getMnAyuda() {
		if (mnAyuda == null) {
			mnAyuda = new JMenu("Ayuda");
			mnAyuda.setMnemonic('A');
			mnAyuda.add(getMntmContenidos());
			mnAyuda.add(getSeparator_1());
			mnAyuda.add(getMntmAcercaDe());
		}
		return mnAyuda;
	}

	private JMenuItem getMntmSalir() {
		if (mntmSalir == null) {
			mntmSalir = new JMenuItem("Salir");
			mntmSalir.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
			mntmSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
			mntmSalir.setMnemonic('S');
		}
		return mntmSalir;
	}

	private JMenuItem getMntmContenidos() {
		if (mntmContenidos == null) {
			mntmContenidos = new JMenuItem("Contenido");
			mntmContenidos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					cargaAyuda();
				}
			});
			mntmContenidos.setMnemonic('C');
			mntmContenidos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, InputEvent.ALT_DOWN_MASK));
		}
		return mntmContenidos;
	}

	private JMenuItem getMntmNuevo() {
		if (mntmNuevo == null) {
			mntmNuevo = new JMenuItem("Nuevo");
			mntmNuevo.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
				}
			});
			mntmNuevo.setEnabled(false);
			mntmNuevo.setMnemonic('N');
			mntmNuevo.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
		}
		return mntmNuevo;
	}

	private JSeparator getSeparator() {
		if (separator == null) {
			separator = new JSeparator();
		}
		return separator;
	}

	private JMenuItem getMntmAcercaDe() {
		if (mntmAcercaDe == null) {
			mntmAcercaDe = new JMenuItem("Acerca de");
			mntmAcercaDe.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					JOptionPane.showMessageDialog(null,
							"Realizada por Alfredo Jirout Cid\n Prácticas CPM 24-25 \n © 2025 Freddy Fazbear's Pizza. Todos los derechos reservados.",
							"Acerca de", JOptionPane.INFORMATION_MESSAGE);

				}
			});
			mntmAcercaDe.setMnemonic('d');
			mntmAcercaDe.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));
		}
		return mntmAcercaDe;
	}
	private JSeparator getSeparator_1() {
		if (separator_1 == null) {
			separator_1 = new JSeparator();
		}
		return separator_1;
	}
	public String getNumeroDeReserva() {
		return getTxCodigoReserva().getText();
	}
}
