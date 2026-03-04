package chatapplication; 
 import java.sql.Connection; 
 import java.sql.DriverManager; 
 import java.sql.ResultSet; 
 import java.sql.SQLException; 
 import java.sql.Statement; 
 import java.util.ArrayList; 
 import java.util.List; 
 public class Zoomcar { 
 static final String DB_URL = System.getenv().getOrDefault("ZOOMCAR_DB_URL", "jdbc:mysql://127.0.0.1:3306/ZOOMCAR"); 
 static final String USER = System.getenv().getOrDefault("ZOOMCAR_DB_USER", "root"); 
 static final String PASS = System.getenv().getOrDefault("ZOOMCAR_DB_PASS", ""); 
 static String QUERY = "SELECT * FROM HOSTS"; 
 public static List<String> getCarNames() { 
 List<String> carNames = new ArrayList<>(); 
 String carName = null; 
 QUERY = "SELECT CAR_NAME FROM HOSTS"; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement(); 
 ResultSet rs = stmt.executeQuery(QUERY);) { 
 // Extract data from result set 
 while (rs.next()) { 
 carName = rs.getString("CAR_NAME"); 
 carNames.add(carName); 
 } 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return carNames; 
 } 
 public static List<Host> getHosts() { 
 List<Host> hosts = new ArrayList<>(); 
 QUERY = "SELECT * FROM HOSTS"; 
 Host host = null; 
 String hostUsername = null; 
 String hostPassword = null; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement(); 
 ResultSet rs = stmt.executeQuery(QUERY);) { 
 // Extract data from result set 
 while (rs.next()) { 
 host = new Host(); 
 hostUsername = rs.getString("HOST_USERNAME"); 
 hostPassword = rs.getString("HOST_PASSWORD"); 
 host.setHostUsername(hostUsername); 
 host.setHostPassword(hostPassword); 
 hosts.add(host); 
 } 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return hosts; 
 } 
 public static List<Customer> getCustomers() { 
 List<Customer> customers = new ArrayList<>(); 
 QUERY = "SELECT * FROM CUSTOMERS"; 
 Customer customer = null; 
 String customerUsername = null; 
 String customerPassword = null; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement(); 
 ResultSet rs = stmt.executeQuery(QUERY);) { 
 // Extract data from result set 
 while (rs.next()) { 
 customer = new Customer(); 
 customerUsername = 
 rs.getString("CUSTOMER_USERNAME"); 
 customerPassword = 
 rs.getString("CUSTOMER_PASSWORD"); 
 customer.setCustomerUsername(customerUsername); 
 customer.setCustomerPassword(customerPassword); 
 customers.add(customer); 
 } 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return customers; 
 } 
 public static Host getHostForCar(String carName) { 
 QUERY = "SELECT * FROM HOSTS WHERE CAR_NAME=\"" + 
 carName + "\""; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement(); 
 ResultSet rs = stmt.executeQuery(QUERY);) { 
 boolean resultNext = rs.next(); 
 if (!resultNext) 
 return null; 
 do { 
 Host host = new Host(); 
 host.setCarName(rs.getString("CAR_NAME")); 
 host.setName(rs.getString("NAME")); 
 return host; 
 } while (rs.next()); 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return null; 
 } 
 public static Integer getHostIdForCar(String carName) { 
 QUERY = "SELECT ID FROM HOSTS WHERE CAR_NAME=\"" + 
 carName + "\""; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement(); 
 ResultSet rs = stmt.executeQuery(QUERY);) { 
 while (rs.next()) { 
 return rs.getInt("ID"); 
 } 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return -1; 
 } 
 public static Boolean insertOrUpdateCustomer(Customer customer) { 
 QUERY = "SELECT  CUSTOMER_USERNAME,CUSTOMER_PASSWORD FROM CUSTOMERS WHERE  CUSTOMER_USERNAME=\"" 
 + customer.getCustomerUsername() + "\""; 
 String existingCustomerUsername = null; 
 String existingCustomerPassword = null; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement(); 
 ResultSet rs = stmt.executeQuery(QUERY);) { 
 boolean resultNext = rs.next(); 
 if (!resultNext) 
 return insertCustomer(customer); 
 do { 
 existingCustomerUsername = 
 rs.getString("CUSTOMER_USERNAME"); 
 if (existingCustomerUsername == null) 
 return insertCustomer(customer); 
 else { 
 existingCustomerPassword = 
 rs.getString("CUSTOMER_PASSWORD"); 
 if (existingCustomerPassword != null 
 && 
 !existingCustomerPassword.trim().equals(customer.getCustomerPassword())) 
 return false; 
 return updateCustomer(customer, 
 existingCustomerUsername); 
 } 
 } while (rs.next()); 
 } catch (Exception e) { 
 e.printStackTrace(); 
 } 
 return false; 
 } 
 public static Boolean insertCustomer(Customer customer) { 
 QUERY = "INSERT INTO  CUSTOMERS(CUSTOMER_USERNAME,CUSTOMER_PASSWORD,HOST_ID,NAME) values(\"" 
 + customer.getCustomerUsername() + "\"" + "," 
 + "\"" + customer.getCustomerPassword() + "\"" + "," + 
 customer.getHostId() + "," + "\"" 
 + customer.getName() + "\");"; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement();) { 
 stmt.executeUpdate(QUERY); 
 return true; 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return false; 
 } 
 public static Boolean updateCustomer(Customer customer, String 
 existingCustomerUsername) { 
 QUERY = "UPDATE CUSTOMERS set CUSTOMER_USERNAME=\"" 
 + customer.getCustomerUsername() 
 + "\", CUSTOMER_PASSWORD=" + "\"" + 
 customer.getCustomerPassword() + "\"" + ", HOST_ID=" 
 + customer.getHostId() + ", NAME=\"" + 
 customer.getName() + "\"" + " where CUSTOMER_USERNAME=\"" 
 + existingCustomerUsername + "\"" + ";"; 
 try (Connection conn = DriverManager.getConnection(DB_URL, USER, 
 PASS); 
 Statement stmt = conn.createStatement();) { 
 stmt.executeUpdate(QUERY); 
 return true; 
 } catch (SQLException e) { 
 e.printStackTrace(); 
 } 
 return false; 
 } 
 }