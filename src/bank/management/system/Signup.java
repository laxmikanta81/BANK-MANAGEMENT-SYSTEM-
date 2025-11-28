package bank.management.system;
import java.awt.*;
import java.awt.Color;
import java.awt.Font;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;
public class Signup extends JFrame implements ActionListener{
	long random;
	JTextField nametextfield,fnametextfield,dobtextfield,Emailtextfield,addresstextfield,citytextfield,statetextfield,pcodetextfield;
	JButton next;
	JRadioButton male,female,Married,Unmarried;
	JDateChooser datechoose;
	Signup() {
		setLayout(null);
		Random ran = new Random();
		long random = Math.abs((ran.nextLong()% 9000L) +1000L);
		JLabel formno = new JLabel ("Application Form No:"+random);
		formno.setFont(new Font("Railway",Font.BOLD,30));
		formno.setBounds(230,20,400,40);
		add(formno);
		
		JLabel Pdetails = new JLabel ("Page 1:Personal Details");
		Pdetails.setFont(new Font("Railway",Font.BOLD,22));
		Pdetails.setBounds(280,70,600,40);
		add(Pdetails);
		
		JLabel name = new JLabel ("Name:");
		name.setFont(new Font("Railway",Font.BOLD,18));
		name.setBounds(110,130,100,40);
		add(name);
		
		nametextfield = new JTextField();
		nametextfield.setFont(new Font("Railway",Font.BOLD,14));
		nametextfield.setBounds(260,135,400,30);		
		add(nametextfield);
				
		JLabel fname = new JLabel ("Father's Name:");
		fname.setFont(new Font("Railway",Font.BOLD,18));
		fname.setBounds(110,160,150,40);
		add(fname);
		
		fnametextfield = new JTextField();
		fnametextfield.setFont(new Font("Railway",Font.BOLD,14));
		fnametextfield.setBounds(260,165,400,30);		
		add(fnametextfield);
		
		JLabel dob = new JLabel ("Date Of Birth:");
		dob.setFont(new Font("Railway",Font.BOLD,18));
		dob.setBounds(110,190,150,40);
		add(dob);
		
		datechoose = new JDateChooser();
		datechoose.setBounds(260,195,200,30);
		add(datechoose);
		
		JLabel Gender = new JLabel ("Gender:");
		Gender.setFont(new Font("Railway",Font.BOLD,18));
		Gender.setBounds(110,220,150,40);
		add(Gender);
		
		male = new JRadioButton("Male");
		male.setBounds(260,225,60,30);
		male.setBackground(Color.white);
		add(male);
		
		female = new JRadioButton("Female");
		female.setBounds(360,225,70,30);
		female.setBackground(Color.white);
		add(female);
		
		ButtonGroup gGroup = new ButtonGroup();
		gGroup.add(male);
		gGroup.add(female);
		
		JLabel Email = new JLabel ("Email Address:");
		Email.setFont(new Font("Railway",Font.BOLD,18));
		Email.setBounds(110,250,150,40);
		add(Email);
		
		Emailtextfield = new JTextField();
		Emailtextfield.setFont(new Font("Railway",Font.BOLD,14));
		Emailtextfield.setBounds(260,255,400,30);		
		add(Emailtextfield);
		
		JLabel mstatus= new JLabel ("Marital Status:");
		mstatus.setFont(new Font("Railway",Font.BOLD,18));
		mstatus.setBounds(110,280,150,40);
		add(mstatus);
		
		Married = new JRadioButton("Married");
		Married.setBounds(260,285,90,30);
		Married.setBackground(Color.white);
		add(Married);
		
		Unmarried = new JRadioButton("Unmarried");
		Unmarried.setBounds(360,285,90,30);
		Unmarried.setBackground(Color.white);
		add(Unmarried);
		
		ButtonGroup MGroup = new ButtonGroup();
		MGroup.add(Married);
		MGroup.add(Unmarried);
		
		JLabel address = new JLabel ("Address:");
		address.setFont(new Font("Railway",Font.BOLD,18));
		address.setBounds(110,310,150,40);
		add(address);
		
		addresstextfield = new JTextField();
		addresstextfield.setFont(new Font("Railway",Font.BOLD,14));
		addresstextfield.setBounds(260,315,400,30);		
		add(addresstextfield);
		
		JLabel city = new JLabel ("City:");
		city.setFont(new Font("Railway",Font.BOLD,18));
		city.setBounds(110,340,150,40);
		add(city);
		
		citytextfield = new JTextField();
		citytextfield.setFont(new Font("Railway",Font.BOLD,14));
		citytextfield.setBounds(260,345,400,30);		
		add(citytextfield);
		
		JLabel state = new JLabel ("State:");
		state.setFont(new Font("Railway",Font.BOLD,18));
		state.setBounds(110,370,150,40);
		add(state);
		
		statetextfield = new JTextField();
		statetextfield.setFont(new Font("Railway",Font.BOLD,14));
		statetextfield.setBounds(260,375,400,30);		
		add(statetextfield);
		
		JLabel pcode = new JLabel ("Pin Code:");
		pcode.setFont(new Font("Railway",Font.BOLD,18));
		pcode.setBounds(110,400,150,40);
		add(pcode);
		
		pcodetextfield = new JTextField();
		pcodetextfield.setFont(new Font("Railway",Font.BOLD,14));
		pcodetextfield.setBounds(260,405,400,30);		
		add(pcodetextfield);
		
		next = new JButton("Next");
		next.setBackground(Color.black);
		next.setForeground(Color.white);
		next.setBounds(400,450,100,30);
		next.addActionListener(this);
		add(next);
		
		getContentPane().setBackground(Color.white);
		setTitle("SignUP");
		setSize(850,600);
		setVisible(true);
		setLocation(350,10);
	}
	public void actionPerformed(ActionEvent ae) {
		String formno = ""+random;
		String name = nametextfield.getText();
		String fname = fnametextfield.getText();
		String dob = ((JTextField) datechoose.getDateEditor().getUiComponent()).getText();
		String Gender = "";
		if (male.isSelected()) {
			Gender = "Male";
		}else if (female.isSelected()) {
			Gender = "Female";
		}
		
		String email = Emailtextfield.getText();
		String merital = "";
		if (Married.isSelected()) {
			merital = "Married";
		}else if (Unmarried.isSelected()) {
			merital = "Unmarried";
		}
		String address = addresstextfield.getText();
		String city = citytextfield.getText();
		String state = statetextfield.getText();
		String pin = pcodetextfield.getText();
		
		try {
			if (name.equals("")) {
				JOptionPane.showMessageDialog(null,"Name Is Required");
			}else if (fname.equals("")) {
				JOptionPane.showMessageDialog(null,"Father's Name Is Required");
			}else if (dob.equals("")) {
				JOptionPane.showMessageDialog(null,"Date Of Birth Is Required");
			}else if (Gender.equals("")) {
				JOptionPane.showMessageDialog(null,"Select Gender");
			}else if (email.equals("")) {
				JOptionPane.showMessageDialog(null,"Email Is Required");
			}else if (merital.equals("")) {
				JOptionPane.showMessageDialog(null,"Merital Status Is Required");
			}else if (address.equals("")) {
				JOptionPane.showMessageDialog(null,"Address Is Required");
			}else if (city.equals("")) {
				JOptionPane.showMessageDialog(null,"City Is Required");
			}else if (state.equals("")) {
				JOptionPane.showMessageDialog(null,"State Is Required");
			}else if (pin.equals("")) {
				JOptionPane.showMessageDialog(null,"Pin Code Is Required");
			}else {
				conn c = new conn();
				String query = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+Gender+"','"+email+"','"+merital+"','"+address+"','"+city+"','"+state+"','"+pin+"')";
				c.s.executeUpdate(query);
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
		new Signup();
		

	}

}
