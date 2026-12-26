package projectGUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class AddCategory extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddCategory frame = new AddCategory();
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
	public AddCategory() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 488, 336);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("AddCategory");
		lblNewLabel.setBounds(160, 22, 103, 25);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("CategoryId");
		lblNewLabel_1.setBounds(86, 68, 93, 25);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("CategoryName");
		lblNewLabel_2.setBounds(66, 120, 103, 18);
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(lblNewLabel_2);
		
		textField = new JTextField();
		textField.setBounds(205, 72, 127, 25);
		contentPane.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(205, 120, 127, 25);
		textField_1.setColumns(10);
		contentPane.add(textField_1);
		
		JButton btnNewButton = new JButton("AddCategory");
		btnNewButton.setBounds(174, 179, 127, 35);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String CategoryId=textField.getText();
					String CategoryName=textField_1.getText();
					String str1="insert into AddCategory values('"+CategoryId+"','"+CategoryName+"')";
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					stmt.executeUpdate(str1);
					JOptionPane.showMessageDialog(btnNewButton, "Category Inserted!!!");
				}
				catch(Exception t) {
					System.out.println(t);
				}
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 15));
		contentPane.add(btnNewButton);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try
				{
				String cid=textField.getText();
				String str1="select* from AddCategory where CategoryId='"+cid+"'";
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
				Statement stmt=conn.createStatement();
				ResultSet rs=stmt.executeQuery(str1);
				 if (rs.next()) {

		                String r1 = rs.getString(1);
		                String r2 = rs.getString(2);
		     
		                textField.setText(r1);
		                textField_1.setText(r2);
		               

		                JOptionPane.showMessageDialog(btnSearch,
		                    "Product Found Successfully!!!");

		            }
				 else {

		                JOptionPane.showMessageDialog(btnSearch,
		                    "Product Not Found!!!");

		            }

		            conn.close();
			}
			 catch (Exception t) {

		            System.out.println(t);
		        }	
			}
		});
		btnSearch.setBounds(24, 238, 108, 30);
		btnSearch.setFont(new Font("Times New Roman", Font.BOLD, 13));
		contentPane.add(btnSearch);
		
		JButton btnNewButton_1_1 = new JButton("Update");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String ci=textField.getText();
					String cn=textField_1.getText();
					String str1="update AddCategory Set Categoryname='"+cn+"' where  CategoryId='"+ci+"'";		
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					stmt.executeUpdate(str1);
					JOptionPane.showMessageDialog(btnNewButton_1_1, "category updated");
				}
				catch(Exception t)
				{
					System.out.println(t);
				}
			}
		});
		btnNewButton_1_1.setBounds(183, 238, 107, 30);
		btnNewButton_1_1.setFont(new Font("Times New Roman", Font.BOLD, 13));
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("Delete");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String ci=textField.getText();
					String str1="delete from AddCategory where CategoryId='"+ci+"'";
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/indhudb","root","root");
					Statement stmt=conn.createStatement();
					stmt.executeUpdate(str1);
					JOptionPane.showMessageDialog(btnNewButton_1_1_1, "Category Deleted...!!!");
					
				}
				catch(Exception t)
				{
					System.out.println(t);
				}
			}
		});
		btnNewButton_1_1_1.setBounds(340, 238, 108, 30);
		btnNewButton_1_1_1.setFont(new Font("Times New Roman", Font.BOLD, 13));
		contentPane.add(btnNewButton_1_1_1);

	}

}
