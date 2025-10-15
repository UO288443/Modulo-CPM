package uo.cpm.modulo.ui;


import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Toolkit;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.JLabel;
import javax.help.HelpBroker;
import javax.help.HelpSet;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;
import java.awt.event.ActionEvent;
import net.miginfocom.swing.MigLayout;
import uo.cpm.modulo.model.Articulo;
import uo.cpm.modulo.service.Pizzeria;


import javax.swing.JScrollPane;
import java.awt.FlowLayout;
import javax.swing.SpringLayout;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.JCheckBox;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class VentanaComanda extends JDialog {
	
	private static final long serialVersionUID = 1L;
	
	private Pizzeria pizzeria;
	private VentanaPrincipal vP;
	
	private JPanel contentPane;
	private JPanel panelNorte;
	private JPanel panelNIzq;
	private JPanel panelNCen;
	private JPanel panelNDer;
	private JLabel lbLogo;
	private JLabel lbTitulo;
	private JButton btVerPedido;
	private JPanel panelCentral;
	private JPanel panelSur;
	private JButton btSiguiente;
	private JPanel panelArriba;
	private JPanel panelArribaNorte;
	private JPanel panelArribaCentral;
	private JPanel panelArribaSur;
	private JLabel lbOferta;
	private JPanel panelACI;
	private JPanel panelACC;
	private JButton btPizzaDelDia;
	private JScrollPane pnCarta;
	private JPanel pnArticulos;
	private SpringLayout sl_panelNDer;
	private JTextPane txInfo;
	private EventoAñadir eventoAñadir;
	private JLabel lbPrecio;
	private JCheckBox chckbxPizzas;
	private JCheckBox chckbxPan;
	private JCheckBox chckbxBebida;
	private JCheckBox chckbxEnsalada;
	private JCheckBox chckbxEntrante;
	private JCheckBox chckbxPasta;
	private JCheckBox chckbxPostre;
	private EventoFiltro eventoFiltro;
	private JMenuBar menuBar;
	private JMenu mnComanda;
	private JMenuItem mntmNuevo;
	private JSeparator separator;
	private JMenuItem mntmSalir;
	private JMenu mnAyuda;
	private JMenuItem mntmContenidos;
	private JMenuItem mntmAcercaDe;
	private JSeparator separator_1;
	private HelpSet helpSet;
	private HelpBroker helpBroker;
	private JPanel panel_1;
	private JSpinner spPizzaDelDia;
	
	public VentanaComanda(VentanaPrincipal vp) {
		this.vP=vp;
		this.pizzeria=vp.getPizzeria();
		this.eventoAñadir = new EventoAñadir();
		this.eventoFiltro = new EventoFiltro();
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaComanda.class.getResource("/img/logo.png")));
		setTitle("Freddy Fazbear's Pizza: Realizar una comanda");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 902, 733);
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
	public VentanaPrincipal getvP() {
		return vP;
	}
	public Pizzeria getPizzeria() {
		return pizzeria;
	}
	public EventoAñadir getEventoAñadir() {
		return eventoAñadir;
	}
	private JPanel getPanelNorte() {
		if (panelNorte == null) {
			panelNorte = new JPanel();
			panelNorte.setLayout(new GridLayout(0, 3, 0, 0));
			panelNorte.add(getPanelNIzq());
			panelNorte.add(getPanelNCen());
			panelNorte.add(getPanelNDer());
		}
		return panelNorte;
	}
	private JPanel getPanelNIzq() {
		if (panelNIzq == null) {
			panelNIzq = new JPanel();
			panelNIzq.add(getLbLogo());
		}
		return panelNIzq;
	}
	private JPanel getPanelNCen() {
		if (panelNCen == null) {
			panelNCen = new JPanel();
			panelNCen.setLayout(new GridLayout(0, 1, 0, 0));
			panelNCen.add(getLbTitulo());
		}
		return panelNCen;
	}
	private JPanel getPanelNDer() {
		if (panelNDer == null) {
			panelNDer = new JPanel();
			sl_panelNDer = new SpringLayout();
			panelNDer.setLayout(sl_panelNDer);
			panelNDer.add(getBtVerPedido());
			panelNDer.add(getLbPrecio());
		}
		return panelNDer;
	}
	private JLabel getLbLogo() {
	    if (lbLogo == null) {
	        lbLogo = new JLabel("");
	        
	        // Cargar la imagen original
	        ImageIcon iconoOriginal = new ImageIcon(VentanaComanda.class.getResource("/img/logo.png"));
	        
	        // Redimensionar la imagen a 100x100
	        Image imagenOriginal = iconoOriginal.getImage();
	        Image imagenRedimensionada = imagenOriginal.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
	        
	        // Establecer el icono redimensionado
	        lbLogo.setIcon(new ImageIcon(imagenRedimensionada));
	    }
	    return lbLogo;
	}

	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("Carta de Productos");
			lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lbTitulo.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 25));
		}
		return lbTitulo;
	}
	private JButton getBtVerPedido() {
		if (btVerPedido == null) {
			btVerPedido = new JButton("Ver pedido");
			sl_panelNDer.putConstraint(SpringLayout.NORTH, btVerPedido, 42, SpringLayout.NORTH, getPanelNDer());
			sl_panelNDer.putConstraint(SpringLayout.WEST, btVerPedido, 93, SpringLayout.WEST, getPanelNDer());
			btVerPedido.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btVerPedido.setMnemonic('V');
			btVerPedido.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					mostrarCarrito();
				}
			});
		}
		return btVerPedido;
	}
	
	private void mostrarCarrito() {
		VentanaCarrito ventanaCarrito = new VentanaCarrito(this);
		ventanaCarrito.setLocationRelativeTo(null);
		ventanaCarrito.setVisible(true);
	}
	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(0, 1, 0, 0));
			panelCentral.add(getPanelArriba());
			panelCentral.add(getPnCarta());
		}
		return panelCentral;
	}
	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelSur.add(getBtSiguiente());
		}
		return panelSur;
	}
	private JButton getBtSiguiente() {
		if (btSiguiente == null) {
			btSiguiente = new JButton("Finalizar comanda");
			btSiguiente.setEnabled(false);
			btSiguiente.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btSiguiente.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
					mostrarVentanaFinalizar();
				}
			});
			btSiguiente.setMnemonic('F');
		}
		return btSiguiente;
	}
	
	private void mostrarVentanaFinalizar(){
	
		FinalizarComanda finalizarComanda = new FinalizarComanda(this);
		finalizarComanda.setLocationRelativeTo(this);
		finalizarComanda.setModal(false);
		
		this.setEnabled(false);
		
		finalizarComanda.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosed(java.awt.event.WindowEvent e) {
				setEnabled(true);
				toFront();
			}
		});
		
		finalizarComanda.setVisible(true);
	}
	private JPanel getPanelArriba() {
		if (panelArriba == null) {
			panelArriba = new JPanel();
			panelArriba.setLayout(new BorderLayout(0, 0));
			panelArriba.add(getPanel_1(), BorderLayout.NORTH);
			panelArriba.add(getPanel_2(), BorderLayout.CENTER);
			panelArriba.add(getPanelArribaSur(), BorderLayout.SOUTH);
		}
		return panelArriba;
	}
	private JPanel getPanel_1() {
		if (panelArribaNorte == null) {
			panelArribaNorte = new JPanel();
			panelArribaNorte.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelArribaNorte.add(getLbOferta());
		}
		return panelArribaNorte;
	}
	private JPanel getPanel_2() {
		if (panelArribaCentral == null) {
			panelArribaCentral = new JPanel();
			panelArribaCentral.setLayout(new GridLayout(0, 2, 0, 0));
			panelArribaCentral.add(getPanelACI());
			panelArribaCentral.add(getPanel_1_1());
		}
		return panelArribaCentral;
	}
	private JPanel getPanelArribaSur() {
		if (panelArribaSur == null) {
			panelArribaSur = new JPanel();
			panelArribaSur.add(getChckbxPan());
			panelArribaSur.add(getChckbxBebida());
			panelArribaSur.add(getChckbxEnsalada());
			panelArribaSur.add(getChckbxEntrante());
			panelArribaSur.add(getChckbxPasta());
			panelArribaSur.add(getChckbxPizzas());
			panelArribaSur.add(getChckbxPostre());
		}
		return panelArribaSur;
	}
	private JLabel getLbOferta() {
		if (lbOferta == null) {
			lbOferta = new JLabel("Nuestra pizza del d\u00EDa!!");
			lbOferta.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 22));
		}
		return lbOferta;
	}
	private JPanel getPanelACI() {
		if (panelACI == null) {
			panelACI = new JPanel();
			panelACI.setLayout(new MigLayout("", "[436.00px,grow]", "[142.00px][grow]"));
			panelACI.add(getBtPizzaDelDia(), "cell 0 0,grow");
			panelACI.add(getPanel_1_2(), "cell 0 1,grow");
		}
		return panelACI;
	}
	private JPanel getPanel_1_1() {
		if (panelACC == null) {
			panelACC = new JPanel();
			panelACC.setLayout(new MigLayout("", "[272px,grow]", "[123px,grow]"));
			panelACC.add(getTxInfo(), "cell 0 0,grow");
		}
		return panelACC;
	}
	private JButton getBtPizzaDelDia() {
		if (btPizzaDelDia == null) {
			btPizzaDelDia = new JButton(".");
			btPizzaDelDia.setActionCommand(pizzeria.getPizzaDelDia().getCodigo());
			btPizzaDelDia.addActionListener(eventoAñadir);
			// Cargar la imagen original
	        ImageIcon iconoOriginal = new ImageIcon(VentanaComanda
	        		.class.getResource("/img/"+pizzeria.getPizzaDelDia().getCodigo()+".png"));
	        
	        // Redimensionar la imagen a 100x100
	        Image imagenOriginal = iconoOriginal.getImage();
	        Image imagenRedimensionada = imagenOriginal.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
	        
	        // Establecer el icono redimensionado
	        btPizzaDelDia.setIcon(new ImageIcon(imagenRedimensionada));
		}
		return btPizzaDelDia;
	}
	private JScrollPane getPnCarta() {
		if (pnCarta == null) {
			pnCarta = new JScrollPane();
			pnCarta.setViewportView(getPnArticulos());
		}
		return pnCarta;
	}
	private JPanel getPnArticulos() {
		if (pnArticulos == null) {
			pnArticulos = new JPanel();
			pnArticulos.setLayout(new GridLayout(0, 2, 0, 0));
			creaPanelesArticulos();
		}
		return pnArticulos;
	}
	
	private void creaPanelesArticulos() {
		pnArticulos.removeAll();
		PanelImagenBoton elemento;
		for (int i = 0; i < pizzeria.getArticulosCarta().length; i++) {
			elemento = new PanelImagenBoton(this, pizzeria.getArticulo(i));
			getPnArticulos().add(elemento);
		}
	}
	private JTextPane getTxInfo() {
		if (txInfo == null) {
			txInfo = new JTextPane();
			txInfo.setEditable(false);
			txInfo.setText(pizzeria.getPizzaDelDia().getInfo());
		}
		return txInfo;
	}
	
	
	class EventoAñadir implements ActionListener {

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        JButton button = (JButton) e.getSource();
	        String codigo = button.getActionCommand();
	        Articulo articulo = pizzeria.getArticuloByCode(codigo);

	        int cantidad = 1; 

	        Component parent = button.getParent();
	        while (parent != null && !(parent instanceof PanelImagenBoton)) {
	            parent = parent.getParent();
	        }

	        if (parent instanceof PanelImagenBoton) {
	            PanelImagenBoton panel = (PanelImagenBoton) parent;
	            cantidad = (Integer) panel.getSpinner().getValue();
	        }
	        else if (codigo.equals(pizzeria.getPizzaDelDia().getCodigo())) {
	            if (getSpPizzaDelDia() != null) {
	                cantidad = (Integer) getSpPizzaDelDia().getValue();
	            }
	        }

	        pizzeria.añadirAComanda(articulo, cantidad);
	        getLbPrecio().setText("Precio: " + String.format("%.2f", pizzeria.getImporte()) + "€");
	        getBtSiguiente().setEnabled(true);
	    }
	}


	
	class EventoFiltro implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			getPnArticulos().removeAll();;
			JPanel panelFiltros = getPanelArribaSur();
	        boolean selectOne = false;
	        for (Component comp : panelFiltros.getComponents()) {
	            if (comp instanceof JCheckBox) {
	                JCheckBox check = (JCheckBox) comp;
	                if (check.isSelected()) {
	                	selectOne=true;
	                    System.out.println(check.getText() + " está seleccionado");
	                    creaPanelesArticulosPorFiltro(check.getText());
	                } 
	            }
	        }
	        if(!selectOne) {
	    		creaPanelesArticulos();
	        }
			repaint();
			getPnArticulos().validate();
	        getPnArticulos().repaint();
	        getPnCarta().validate();
	        getPnCarta().repaint();
	        
		}
		
	}
	private void creaPanelesArticulosPorFiltro(String nombre) {
		PanelImagenBoton elemento;
		for (int i = 0; i < pizzeria.getCarta().getArticulosCategoria(nombre).size(); i++) {
			elemento = new PanelImagenBoton(this, pizzeria.getCarta().getArticulosCategoria(nombre).get(i));
			getPnArticulos().add(elemento);
		}
	}
	
	protected JLabel getLbPrecio() {
		if (lbPrecio == null) {
			lbPrecio = new JLabel("Precio: "+pizzeria.getImporte() +"\u20AC");
			lbPrecio.setHorizontalAlignment(SwingConstants.CENTER);
			lbPrecio.setFont(new Font("Tahoma", Font.PLAIN, 16));
			sl_panelNDer.putConstraint(SpringLayout.NORTH, lbPrecio, 10, SpringLayout.NORTH, getPanelNDer());
			sl_panelNDer.putConstraint(SpringLayout.WEST, lbPrecio, 26, SpringLayout.WEST, getPanelNDer());
			sl_panelNDer.putConstraint(SpringLayout.SOUTH, lbPrecio, -6, SpringLayout.NORTH, getBtVerPedido());
			sl_panelNDer.putConstraint(SpringLayout.EAST, lbPrecio, -51, SpringLayout.EAST, getPanelNDer());
		}
		return lbPrecio;
	}
	private JCheckBox getChckbxPizzas() {
		if (chckbxPizzas == null) {
			chckbxPizzas = new JCheckBox("Pizza");
			chckbxPizzas.addActionListener(eventoFiltro);
			chckbxPizzas.setMnemonic('z');
			chckbxPizzas.setToolTipText("P");
		}
		return chckbxPizzas;
	}
	private JCheckBox getChckbxPan() {
		if (chckbxPan == null) {
			chckbxPan = new JCheckBox("Pan");
			chckbxPan.addActionListener(eventoFiltro);
			chckbxPan.setMnemonic('n');
		}
		return chckbxPan;
	}
	private JCheckBox getChckbxBebida() {
		if (chckbxBebida == null) {
			chckbxBebida = new JCheckBox("Bebida");
			chckbxBebida.addActionListener(eventoFiltro);
			chckbxBebida.setMnemonic('B');
		}
		return chckbxBebida;
	}
	private JCheckBox getChckbxEnsalada() {
		if (chckbxEnsalada == null) {
			chckbxEnsalada = new JCheckBox("Ensalada");
			chckbxEnsalada.addActionListener(eventoFiltro);
			chckbxEnsalada.setMnemonic('E');
		}
		return chckbxEnsalada;
	}
	private JCheckBox getChckbxEntrante() {
		if (chckbxEntrante == null) {
			chckbxEntrante = new JCheckBox("Entrante");
			chckbxEntrante.addActionListener(eventoFiltro);
			chckbxEntrante.setMnemonic('t');
		}
		return chckbxEntrante;
	}
	private JCheckBox getChckbxPasta() {
		if (chckbxPasta == null) {
			chckbxPasta = new JCheckBox("Pasta");
			chckbxPasta.addActionListener(eventoFiltro);
			chckbxPasta.setMnemonic('P');
		}
		return chckbxPasta;
	}
	private JCheckBox getChckbxPostre() {
		if (chckbxPostre == null) {
			chckbxPostre = new JCheckBox("Postre");
			chckbxPostre.setMnemonic('e');
			chckbxPostre.addActionListener(eventoFiltro);
		}
		return chckbxPostre;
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
	        mntmContenidos.setMnemonic('C');
	        mntmContenidos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, InputEvent.ALT_DOWN_MASK));
	        mntmContenidos.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                mostrarAyuda();
	            }
	        });
	    }
	    return mntmContenidos;
	}
	
	private void mostrarAyuda() {
	    try {
	        if (helpBroker != null && helpSet != null) {
	            // Save current modality
	            boolean wasModal = this.isModal();
	            
	            // Temporarily make the dialog non-modal
	            this.setModal(false);
	            
	            // Show help
	            helpBroker.setCurrentID("intro");
	            helpBroker.setDisplayed(true);
	            
	            // Optional: restore modality after a short delay
	            javax.swing.SwingUtilities.invokeLater(new Runnable() {
	                public void run() {
	                    // Restore original modality after help is displayed
	                    setModal(wasModal);
	                }
	            });
	        } else {
	            JOptionPane.showMessageDialog(this, 
	                "Sistema de ayuda no disponible", 
	                "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        JOptionPane.showMessageDialog(this, 
	            "Error al mostrar la ayuda: " + ex.getMessage(), 
	            "Error", JOptionPane.ERROR_MESSAGE);
	    }
	}
	private JMenuItem getMntmNuevo() {
		if (mntmNuevo == null) {
			mntmNuevo = new JMenuItem("Nuevo");
			mntmNuevo.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					getPizzeria().reiniciarComanda();
					getLbPrecio().setText("Precio: "+pizzeria.getImporte() +"\u20AC");
					deshabilitaSiguiente();

				}
			});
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
	
	private void cargaAyuda() {
	    try {
	        // Load the HelpSet
	        File fichero = new File("help/ayuda.hs");
	        URL hsURL = fichero.toURI().toURL();
	        helpSet = new HelpSet(null, hsURL);
	        helpBroker = helpSet.createHelpBroker();
	        
	        // Only set up the F1 key here
	        helpBroker.enableHelpKey(getRootPane(), "intro", helpSet);
	    } catch (Exception e) {
	        System.out.println("Ayuda no encontrada: " + e.getMessage());
	        e.printStackTrace();
	    }
	}
	
	public void deshabilitaSiguiente() {
		getBtSiguiente().setEnabled(false);
	}
	private JSeparator getSeparator_1() {
		if (separator_1 == null) {
			separator_1 = new JSeparator();
		}
		return separator_1;
	}
	private JPanel getPanel_1_2() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setLayout(new BorderLayout(0, 0));
			panel_1.add(getSpPizzaDelDia());
		}
		return panel_1;
	}
	private JSpinner getSpPizzaDelDia() {
		if (spPizzaDelDia == null) {
			spPizzaDelDia = new JSpinner();
			spPizzaDelDia.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
		}
		return spPizzaDelDia;
	}
}
