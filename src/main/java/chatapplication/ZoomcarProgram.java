package chatapplication; 
 import java.awt.event.ActionEvent; 
 import java.awt.event.ActionListener; 
 import javax.swing.JButton; 
 import javax.swing.JFrame; 
 import javax.swing.JLabel; 
 import javax.swing.JTextArea; 
 import javax.swing.JTextField; 
 import java.awt.*; 
 class ZoomcarModel { 
 JFrame jf1; 
 JButton displayAllCarsButton, jb2, SubmitButton; 
 JTextField tf1, usernameTextBox, passwordTextBox, tf4, tf5, carnameTextBox; 
 JLabel jl1, usernameLabel, passwordLabel, jl4, jl5, carsDisplayLabel, 
 carNameLabel; 
 JTextArea jta; 
 Graphics g; 
 ZoomcarModel() { 
 jf1 = new JFrame(""); 
 displayAllCarsButton = new JButton("Display All Cars"); 
 SubmitButton = new JButton("Submit"); 
 usernameLabel = new JLabel("Username"); 
 passwordLabel = new JLabel("Password"); 
 carsDisplayLabel = new JLabel("Cars"); 
 carNameLabel = new JLabel("Car Name"); 
 usernameTextBox = new JTextField(); 
 passwordTextBox = new JTextField(); 
 carnameTextBox = new JTextField(); 
 jta = new JTextArea(); 
 usernameLabel.setBounds(20, 80, 120, 30); 
 passwordLabel.setBounds(20, 140, 120, 30); 
 carNameLabel.setBounds(20, 200, 120, 30); 
 usernameTextBox.setBounds(140, 80, 120, 30); 
 passwordTextBox.setBounds(140, 140, 120, 30); 
 carnameTextBox.setBounds(140, 200, 120, 30); 
 displayAllCarsButton.setBounds(30, 30, 150, 30); 
 SubmitButton.setBounds(30, 260, 150, 30); 
 carsDisplayLabel.setBounds(20, 310, 120, 30); 
 jta.setBounds(20, 340, 1000, 500); 
 SubmitButton.addActionListener(new ActionListener() { 
 @Override 
 public void actionPerformed(ActionEvent e) { 
 Customer customer = new Customer(); 
 customer.setCustomerUsername(usernameTextBox.getText()); 
 customer.setCustomerPassword(passwordTextBox.getText()); 
 String carName = carnameTextBox.getText(); 
 Host host = Zoomcar.getHostForCar(carName); 
 if (host == null || host.getName() == null) 
 jta.setText("Sorry.. " + "This car " + carName + " is  not available"); 
 else { 
 customer.setHostId(Zoomcar.getHostIdForCar(carName)); 
 if (Zoomcar.insertOrUpdateCustomer(customer)) { 
 jta.setText("You have been alloted this car " 
 + carName + "\n" 
 + "You can connect with your  host " + host.getName()); 
 } else { 
 jta.setText("ERROR: Incorrect password"); 
 } 
 } 
 } 
 } 
 ); 
 displayAllCarsButton.addActionListener(new ActionListener() { 
 @Override 
 public void actionPerformed(ActionEvent e) { 
 jta.setText(Zoomcar.getCarNames().toString().replace("[", 
 "").replace("]", "").replace(",", "\n") 
 .replace("\n ", "\n")); 
 } 
 }); 
 jf1.add(displayAllCarsButton); 
 jf1.add(SubmitButton); 
 jf1.add(usernameLabel); 
 jf1.add(passwordLabel); 
 jf1.add(carsDisplayLabel); 
 jf1.add(usernameTextBox); 
 jf1.add(passwordTextBox); 
 jf1.add(carNameLabel); 
 jf1.add(carnameTextBox); 
 jf1.add(jta); 
 jf1.setSize(450, 600); 
 jf1.setLayout(null); 
 jf1.setVisible(true); 
 } 
 } 
 public class ZoomcarProgram { 
 public static void main(String[] args) { 
 new ZoomcarModel(); 
 } 
 }