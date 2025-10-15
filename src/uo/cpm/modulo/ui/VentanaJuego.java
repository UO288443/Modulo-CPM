package uo.cpm.modulo.ui;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

import uo.cpm.modulo.model.Juego;
import uo.cpm.modulo.service.Pizzeria;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;

import javax.help.HelpBroker;
import javax.help.HelpSet;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JSeparator;
import javax.swing.KeyStroke;

public class VentanaJuego extends JDialog {
	private Juego juego;
	private PorcesaBoton pBT = new PorcesaBoton();
	private static final long serialVersionUID = 5388939979534775806L;
	private JPanel contentPane;
	private JPanel panelNorte;
	private JPanel panelCentral;
	private JPanel panelSur;
	private JLabel lbIntentos;
	private JButton btPremios;
	private int[] pos = new int[2];
	private FinalizarComanda finalizarComanda;
	private JMenuBar menuBar;
	private JMenu mnComanda;
	private JMenuItem mntmNuevo;
	private JSeparator separator;
	private JMenuItem mntmSalir;
	private JMenu mnAyuda;
	private JMenuItem mntmContenidos;
	private JMenuItem mntmAcercaDe;
	private JSeparator separator_1;

	public VentanaJuego(FinalizarComanda finalizarComanda) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaJuego.class.getResource("/img/logo.png")));
		setTitle("Freddy Fazbear's Pizza: Juego de memoria");
		this.finalizarComanda = finalizarComanda;
		this.juego = new Juego();
		this.pos[0] = -1;
		this.pos[1] = -1;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 900, 900);
		setJMenuBar(getMenuBar());
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelNorte(), BorderLayout.NORTH);
		contentPane.add(getPanelCentral(), BorderLayout.CENTER);
		contentPane.add(getPanelSur(), BorderLayout.SOUTH);
		cargaAyuda();
	}

	public FinalizarComanda getFinalizarComanda() {
		return finalizarComanda;
	}
	
	public Juego getJuego() {
		return juego;
	}
	private JPanel getPanelNorte() {
		if (panelNorte == null) {
			panelNorte = new JPanel();
			panelNorte.add(getLbIntentos());
		}
		return panelNorte;
	}

	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(4, 4, 0, 0));
		}
		return panelCentral;
	}

	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelSur.add(getBtPremios());
			generarBotones();

		}
		return panelSur;
	}

	private JLabel getLbIntentos() {
		if (lbIntentos == null) {
			lbIntentos = new JLabel("Numero de intentos restatnes: " + juego.getIntentosRestantes());
			lbIntentos.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 30));
		}
		return lbIntentos;
	}

	private JButton getBtPremios() {
		if (btPremios == null) {
			btPremios = new JButton("Premios obtenidos");
			btPremios.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					mostrarPremios();
				}
			});
			btPremios.setEnabled(false);
			btPremios.setMnemonic('p');
			btPremios.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btPremios;
	}

	private void generarBotones() {
		for (int i = 0; i < 16; i++) {
			getPanelCentral().add(nuevoBoton(i));
		}
		validate();
	}

	private JButton nuevoBoton(int i) {
		JButton boton = new JButton("");
		boton.setActionCommand(i + "");
		// boton.setText(Character.toString(juego.getCarta(i)));
		boton.addActionListener(pBT);
		boton.setToolTipText("Presione para revelar una carta");
		boton.setBackground(Color.WHITE);
		return boton;
	}

	class PorcesaBoton implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			JButton button = (JButton) e.getSource();
			int postablero = Integer.parseInt(button.getActionCommand());
			String caracter = Character.toString(juego.getCarta(postablero));
			// Cargar la imagen original
			ImageIcon iconoOriginal = new ImageIcon(VentanaComanda.class.getResource("/img/" + caracter + ".png"));

			// Redimensionar la imagen a 100x100
			Image imagenOriginal = iconoOriginal.getImage();
			Image imagenRedimensionada = imagenOriginal.getScaledInstance(150, 150, Image.SCALE_SMOOTH);

			// Establecer el icono redimensionado
			if (pos[0] == -1) {
				// button.setText(Character.toString(juego.getCarta(postablero)));
				button.setIcon(new ImageIcon(imagenRedimensionada));
				pos[0] = postablero;
			} else {
				if (pos[0] != postablero) {
					// button.setText(Character.toString(juego.getCarta(postablero)));
					button.setIcon(new ImageIcon(imagenRedimensionada));
					pos[1] = postablero;

					// Usar un temporizador para esperar 1 segundo antes de llamar a comprueba()
					Timer timer = new Timer(1000, new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) {
							comprueba();
						}
					});
					timer.setRepeats(false); // Solo ejecutarlo una vez
					timer.start();
				}

			}
			

		}

	}

	private void comprueba() {
		if (juego.sonCartasIguales(pos[0], pos[1])) {
			JButton bt0 = (JButton) getPanelCentral().getComponent(pos[0]);
			JButton bt1 = (JButton) getPanelCentral().getComponent(pos[1]);
			bt0.setEnabled(false);
			bt1.setEnabled(false);
			bt0.setDisabledIcon(bt0.getIcon());
			bt1.setDisabledIcon(bt1.getIcon());
			juego.aumentarCartasRelevadas();

			pos[0] = -1;
			pos[1] = -1;
		} else {
			JButton bt0 = (JButton) getPanelCentral().getComponent(pos[0]);
			JButton bt1 = (JButton) getPanelCentral().getComponent(pos[1]);
			// bt0.setText("");
			// bt1.setText("");
			bt0.setIcon(null);
			bt1.setIcon(null);
			//juego.setIntentosRestantes(juego.getIntentosRestantes() - 1);

			pos[0] = -1;
			pos[1] = -1;
			
			
		}
		getLbIntentos().setText("Numero de intentos restatnes: " + juego.getIntentosRestantes());
		if (juego.finDelJuego()) {
			JOptionPane.showMessageDialog(null, "fin del juego");
			mostrarTodasLasCartas();
			getBtPremios().setEnabled(true);
		}

	}

	private void mostrarTodasLasCartas() {
		for (int i = 0; i < 16; i++) {
			JButton button = (JButton) getPanelCentral().getComponent(i);
			String caracter = Character.toString(juego.getCarta(i));

			// Cargar y redimensionar la imagen
			ImageIcon iconoOriginal = new ImageIcon(VentanaComanda.class.getResource("/img/" + caracter + ".png"));
			Image imagenOriginal = iconoOriginal.getImage();
			Image imagenRedimensionada = imagenOriginal.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
			ImageIcon iconoFinal = new ImageIcon(imagenRedimensionada);

			// Establecer el icono y deshabilitar el botón
			button.setIcon(iconoFinal);
			button.setDisabledIcon(iconoFinal);
			button.setEnabled(false);
		}

	}
	
	
	private void mostrarPremios() {
		Pizzeria pizzeria =finalizarComanda.getVentanaComanda().getvP().getPizzeria();
		if(pizzeria.getPremios(juego)==null) {
			JOptionPane.showMessageDialog(this, "No has obtenido ningun premio");
			finalizarComanda.getVentanaComanda();
			finalizarComanda.dispose();
			this.dispose();
		}else {
			VentanaPremios vpPremios = new VentanaPremios(this);
			vpPremios.setLocationRelativeTo(this);
			vpPremios.setModal(true);
			vpPremios.setVisible(true);
			getFinalizarComanda().getVentanaComanda().dispose();
			getFinalizarComanda().dispose();
			dispose();
		}
		
		
	}
	
	
	private JMenuBar getMenuBar() {
		if (menuBar == null) {
			menuBar = new JMenuBar();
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
	
	private void cargaAyuda(){

		   URL hsURL;
		   HelpSet hs;

		    try {
			    	File fichero = new File("help/ayuda.hs");
			    	hsURL = fichero.toURI().toURL();
			        hs = new HelpSet(null, hsURL);
			      }

		    catch (Exception e){
		      System.out.println("Ayuda no encontrada");
		      return;
		   }

		   HelpBroker hb = hs.createHelpBroker();
		   hb.initPresentation();

		   hb.enableHelpKey(getRootPane(),"intro", hs);
		   hb.enableHelpOnButton(getMntmContenidos(), "intro", hs);
		   //hb.enableHelp(getJMenuBar(), "intro", hs);
		 }
	private JSeparator getSeparator_1() {
		if (separator_1 == null) {
			separator_1 = new JSeparator();
		}
		return separator_1;
	}
}
