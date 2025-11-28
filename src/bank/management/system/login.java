package bank.management.system;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;
import javax.swing.*;

public class login extends JFrame implements ActionListener {
	JButton login,clear,signup;
	JTextField cardTextField;
	JPasswordField pinTextField;
	login()  {
		setTitle("ATM");
		setLayout(null);
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("logo.jpg"));
		Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel label = new JLabel(i3);
		add(label);
		label.setBounds(70,10,100,100);
		JLabel text = new JLabel("Welcome To ATM");
		text.setFont(new Font("Osward",Font.BOLD,38));
		text.setBounds(200,40,400,40);
		add(text);
		JLabel cardno = new JLabel("CARD NO:");
		cardno.setFont(new Font("Raleway",Font.BOLD,28));
		cardno.setBounds(118,150,150,40);
		add(cardno);
		cardTextField = new JTextField();
		cardTextField.setBounds(260,159,250,30);
		cardTextField.setFont(new Font("Arial",Font.BOLD,14));
		add(cardTextField);
		
		JLabel pin = new JLabel("PIN:");
		pin.setFont(new Font("Raleway",Font.BOLD,28));
		pin.setBounds(120,220,150,40);
		add(pin);
		pinTextField = new JPasswordField();
		pinTextField.setBounds(260,227,250,30);
		pinTextField.setFont(new Font("Arial",Font.BOLD,14));
		add(pinTextField);
		
		login = new JButton("Sign In");
		login.setBounds(280,300,90,30);
		login.setBackground(Color.BLACK);
		login.setForeground(Color.white);
		login.addActionListener(this);
		add(login);
		
		clear = new JButton("Clear");
		clear.setBounds(400,300,90,30);
		clear.setBackground(Color.BLACK);
		clear.setForeground(Color.white);
		clear.addActionListener(this);
		add(clear);
		
		signup = new JButton("Sign Up");
		signup.setBounds(280,350,210,30);
		signup.setBackground(Color.BLACK);
		signup.setForeground(Color.white);
		signup.addActionListener(this);
		add(signup);
		
		setSize(800,480);
		setVisible(true);
		setLocation(350,200);
		getContentPane().setBackground(Color.white);
		
	}
	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource()==clear) {
			cardTextField.setText(null);
			pinTextField.setText(null);
		}
		else if(ae.getSource()==login) {
			
		}
		else if(ae.getSource()==signup) {
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new login();

	}

}
