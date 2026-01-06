package calc;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import java.awt.Color;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class tela {

	private JFrame frmCalculadora;
	private JTextField txtField;
	double numero1;
	double numero2;
	double resultado;
	String operacao;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tela window = new tela();
					window.frmCalculadora.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public tela() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmCalculadora = new JFrame();
		frmCalculadora.getContentPane().setBackground(new Color(128, 128, 192));
		frmCalculadora.setIconImage(Toolkit.getDefaultToolkit().getImage(tela.class.getResource("/imagens/1176238.png")));
		frmCalculadora.setTitle("Calculadora ");
		frmCalculadora.setBounds(100, 100, 232, 336);
		frmCalculadora.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCalculadora.getContentPane().setLayout(null);
		
		txtField = new JTextField();
		txtField.setFont(new Font("Tahoma", Font.BOLD, 20));
		txtField.setBounds(10, 11, 194, 34);
		frmCalculadora.getContentPane().add(txtField);
		txtField.setColumns(10);
		
		JButton btnC = new JButton("C");
		btnC.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtField.setText("");
			}
		});
		btnC.setBounds(163, 56, 41, 34);
		frmCalculadora.getContentPane().add(btnC);
		
		JButton btncmais = new JButton("+");
		btncmais.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "+";
			}
		});
		btncmais.setFont(new Font("Tahoma", Font.BOLD, 9));
		btncmais.setBounds(163, 100, 41, 34);
		frmCalculadora.getContentPane().add(btncmais);
		
		JButton btn9 = new JButton("9");
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn9.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn9.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn9.setBounds(112, 100, 41, 34);
		frmCalculadora.getContentPane().add(btn9);
		
		JButton btn8 = new JButton("8");
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn8.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn8.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn8.setBounds(61, 100, 41, 34);
		frmCalculadora.getContentPane().add(btn8);
		
		JButton btn7 = new JButton("7");
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn7.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn7.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn7.setBounds(10, 100, 41, 34);
		frmCalculadora.getContentPane().add(btn7);
		
		JButton btnmenos = new JButton("-");
		btnmenos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "-";
			}
		});
		btnmenos.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnmenos.setBounds(163, 145, 41, 34);
		frmCalculadora.getContentPane().add(btnmenos);
		
		JButton btn6 = new JButton("6");
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn6.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn6.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn6.setBounds(112, 145, 41, 34);
		frmCalculadora.getContentPane().add(btn6);
		
		JButton btn5 = new JButton("5");
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn5.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn5.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn5.setBounds(61, 145, 41, 34);
		frmCalculadora.getContentPane().add(btn5);
		
		JButton btn4 = new JButton("4");
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn4.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn4.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn4.setBounds(10, 145, 41, 34);
		frmCalculadora.getContentPane().add(btn4);
		
		JButton btn1 = new JButton("1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn1.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn1.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn1.setBounds(10, 190, 41, 34);
		frmCalculadora.getContentPane().add(btn1);
		
		JButton btn2 = new JButton("2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn2.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn2.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn2.setBounds(61, 190, 41, 34);
		frmCalculadora.getContentPane().add(btn2);
		
		JButton btn3 = new JButton("3");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn3.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btn3.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn3.setBounds(112, 190, 41, 34);
		frmCalculadora.getContentPane().add(btn3);
		
		JButton btnponto = new JButton(".");
		btnponto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btnponto.getText();
				txtField.setText(Ingressarnumero);
			}
		});
		btnponto.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnponto.setBounds(10, 235, 41, 34);
		frmCalculadora.getContentPane().add(btnponto);
		
		JButton btn0 = new JButton("0");
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Ingressarnumero = txtField.getText()+btn0.getText();
				txtField.setText(Ingressarnumero);
				}
		});
		btn0.setFont(new Font("Tahoma", Font.BOLD, 10));
		btn0.setBounds(61, 235, 41, 34);
		frmCalculadora.getContentPane().add(btn0);
		
		JButton btndiv = new JButton("÷");
		btndiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "/";
			}
		});
		btndiv.setFont(new Font("Tahoma", Font.BOLD, 9));
		btndiv.setBounds(163, 235, 41, 34);
		frmCalculadora.getContentPane().add(btndiv);
		
		JButton btnmulti = new JButton("x");
		btnmulti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "x";
			}
		});
		btnmulti.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnmulti.setBounds(163, 190, 41, 34);
		frmCalculadora.getContentPane().add(btnmulti);
		
		JButton btnigual = new JButton("=");
		btnigual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero2 = Double.parseDouble(txtField.getText());
				if(operacao.equals("+")) {
					resultado = numero1+numero2;
					txtField.setText(String.valueOf(resultado));
			}else if(operacao.equals("-")) {
				resultado = numero1-numero2;
				txtField.setText(String.valueOf(resultado));
			}else if(operacao.equals("x")) {
				resultado = numero1*numero2;
				txtField.setText(String.valueOf(resultado));
			}else if(operacao.equals("/")) {
				resultado = numero1/numero2;
				txtField.setText(String.valueOf(resultado));
			}
				
			}
		});
		btnigual.setFont(new Font("Tahoma", Font.BOLD, 9));
		btnigual.setBounds(112, 235, 41, 34);
		frmCalculadora.getContentPane().add(btnigual);
	}
}
