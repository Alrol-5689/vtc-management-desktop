package com.vtc.draw;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JTextPane;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;

public class JFramePadre extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JFramePadre frame = new JFramePadre();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public JFramePadre() {
		setBackground(new Color(141, 235, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cuando le doy a la "X" cierra la ventana 
//		setSize(600, 400); 
//		setLocation(400, 200); No se utilizan estos dos porque existe el setBounds...
		setTitle("Mi ventana");
		setResizable(true); // Ventana adaptativa
		setBounds(100, 100, 580, 402);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(238, 238, 238));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[]{207, 0};
		gbl_contentPane.rowHeights = new int[]{91, 0};
		gbl_contentPane.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_contentPane.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		contentPane.setLayout(gbl_contentPane);

	}
}
