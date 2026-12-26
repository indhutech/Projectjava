package projectGUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class Addproduct extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Addproduct frame = new Addproduct();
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
	public Addproduct() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("AddProduct");
		lblNewLabel.setBounds(146, 20, 107, 23);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Productname");
		lblNewLabel_1.setBounds(60, 106, 101, 32);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("ProductId");
		lblNewLabel_1_1.setBounds(60, 64, 80, 32);
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Productprice");
		lblNewLabel_1_2.setBounds(60, 148, 101, 32);
		lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(lblNewLabel_1_2);
		
		JButton btnNewButton = new JButton("AddProduct");
		btnNewButton.setBounds(77, 191, 84, 20);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String Productid=textField.getText();
					String Productname=textField_1.getText();
					String Productprice=textField_2.getText();
					String str1="insert into Addproduct values('"+Productid+"','"+Productname+"','"+Productprice+"')";
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					stmt.executeUpdate(str1);
					JOptionPane.showMessageDialog(btnNewButton, "Inserted!!!");
				}
				catch(Exception t) {
					System.out.println(t);
				}
				
			}
		});
		contentPane.add(btnNewButton);
		
		JButton btnSearchproduct = new JButton("Search");
		btnSearchproduct.setBounds(220, 191, 80, 20);
		btnSearchproduct.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String pid=textField.getText();
					String str1="select* from Addproduct where productid='"+pid+"'";
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					ResultSet rs=stmt.executeQuery(str1);
					 if (rs.next()) {

			                String r1 = rs.getString(1);
			                String r2 = rs.getString(2);
			                String r3 = rs.getString(3);

			                textField.setText(r1);
			                textField_1.setText(r2);
			                textField_2.setText(r3);

			                JOptionPane.showMessageDialog(btnSearchproduct,
			                    "Product Found Successfully!!!");

			            } else {

			                JOptionPane.showMessageDialog(btnSearchproduct,
			                    "Product Not Found!!!");

			            }

			            conn.close();

			        }
				 catch (Exception t) {

			            System.out.println(t);

			        }
			}
		});
		contentPane.add(btnSearchproduct);
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.setBounds(77, 233, 84, 20);
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String pi=textField.getText();
					String pn=textField_1.getText();
					String pp=textField_2.getText();
					String str1="update Addproduct Set Productname='"+pn+"', Productprice='"+pp+"' where  Productid='"+pi+"'";		
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					stmt.executeUpdate(str1);
					JOptionPane.showMessageDialog(btnUpdate, "updated");
				}
				catch(Exception t)
				{
					System.out.println(t);
				}
			}
		});
		contentPane.add(btnUpdate);
		
		JButton btnNewButton_2_1 = new JButton("Delete");
		btnNewButton_2_1.setBounds(220, 233, 84, 20);
		btnNewButton_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String pi=textField.getText();
					String str1="delete from Addproduct where Productid='"+pi+"'";
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					stmt.executeUpdate(str1);
					JOptionPane.showMessageDialog(btnNewButton_2_1, "Deleted...!!!");
					
				}
				catch(Exception t)
				{
					System.out.println(t);
				}
			}
		});
		contentPane.add(btnNewButton_2_1);
		
		textField = new JTextField();
		textField.setBounds(171, 72, 96, 18);
		contentPane.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(171, 114, 96, 18);
		textField_1.setColumns(10);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setBounds(171, 148, 96, 18);
		textField_2.setColumns(10);
		contentPane.add(textField_2);

	}
}
