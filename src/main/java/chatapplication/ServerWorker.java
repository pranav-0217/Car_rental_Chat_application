package chatapplication; 
 import java.awt.image.BufferedImage; 
 import java.io.BufferedReader; 
 import java.io.IOException; 
 import java.io.InputStream; 
 import java.io.InputStreamReader; 
 import java.io.OutputStream; 
 import java.net.Socket; 
 import java.util.HashSet; 
 import java.util.List; 
 import org.apache.commons.lang3.StringUtils; 
 import java.io.*; 
 import javax.imageio.ImageIO; 
 public class ServerWorker extends Thread { 
 private final Socket clientSocket; 
 private final Server server; 
 private String login = null; // to establish user connection 
 private OutputStream outputStream; 
 private HashSet<String> topicSet = new HashSet<>(); 
 public ServerWorker(Server server, Socket clientSocket) { 
 this.server = server; 
 this.clientSocket = clientSocket; 
 } 
 public void run() { 
 try { 
 handleClientSocket(); 
 } catch (IOException ex) { 
 ex.printStackTrace(); 
 } catch (InterruptedException ex) { 
 ex.printStackTrace(); 
 } 
 } 
 private void handleClientSocket() throws IOException, InterruptedException { 
 InputStream inputStream = clientSocket.getInputStream();// to read data 
// from client
 this.outputStream = clientSocket.getOutputStream();// to write data to 
// client
 BufferedReader reader = new BufferedReader(new 
 InputStreamReader(inputStream)); 
 String line; 
 while ((line = reader.readLine()) != null) { 
 String[] tokens = StringUtils.split(line); 
 if (tokens != null && tokens.length > 0) { 
 String cmd = tokens[0]; 
 if ("logoff".equals(cmd) || "quit".equalsIgnoreCase(cmd)) { 
 handleLogoff(); 
 break; 
 } else if ("login".equalsIgnoreCase(cmd)) { 
 handleLogin(outputStream, tokens); 
 } else if ("msg".equalsIgnoreCase(cmd)) { 
 String[] tokensMsg = StringUtils.split(line, null, 3); 
 handleMessage(tokensMsg); 
 } else if ("join".equalsIgnoreCase(cmd)) { 
 handleJoin(tokens); 
 } else if ("leave".equalsIgnoreCase(cmd)) { 
 handleLeave(tokens); 
 } else if ("sentText".equalsIgnoreCase(cmd)) { 
 handleSent(tokens); 
 } else if ("sentImage".equalsIgnoreCase(cmd)) { 
 handleImage(tokens); 
 } else { 
 String msg = "unknown" + " " + cmd + "\n"; 
 String byteString = msg.trim(); 
 byte[] byteArray = (msg.trim()).getBytes(); 
 byte[] reducedByteArray = new 
 byte[byteString.length()]; 
 for (int i = 0; i < byteString.length(); i++) { 
 reducedByteArray[i] = byteArray[i]; 
 } 
 outputStream.write(reducedByteArray); 
 outputStream.write(10); 
 for(int i=0;i<reducedByteArray.length;i++) 
 outputStream.write(8); 
 } 
 } 
 } 
 clientSocket.close(); 
 } 
 private void handleLogoff() throws IOException { 
 server.removeWorker(this); 
 List<ServerWorker> workerList = server.getWorkerList(); // gets the list of 
// all workers
 String offlineMsg = "offline" + " " + login + "\n"; 
 // sends the status of current user to other users 
 for (ServerWorker worker : workerList) { 
 if (!login.equals(worker.getLogin())) { 
 worker.send(offlineMsg);// send all other user online msg 
 } 
 } 
 clientSocket.close(); 
 System.out.println("the user " + login + " has logged off"); 
 } 
 public String getLogin() { 
 return login; 
 } 
 private void handleLogin(OutputStream outputStream, String[] tokens) throws 
 IOException { 
 if (tokens.length == 3) { 
 String login = tokens[1]; 
 String password = tokens[2]; 
 Boolean loginConditionCheck = false; 
 List<Host> hosts = Zoomcar.getHosts(); 
 for (Host host : hosts) { 
 if (login.equals(host.getHostUsername()) && 
 password.equals(host.getHostPassword())) { 
 loginConditionCheck = true; 
 break; 
 } 
 } 
 if (!loginConditionCheck) { 
 List<Customer> customers = Zoomcar.getCustomers(); 
 for (Customer customer : customers) { 
 if (login.equals(customer.getCustomerUsername()) 
 && 
 password.equals(customer.getCustomerPassword())) { 
 loginConditionCheck = true; 
 break; 
 } 
 } 
 } 
 if (loginConditionCheck) { 
 String msg = "ok login"; 
 String byteString = msg.trim(); 
 byte[] byteArray = (msg.trim()).getBytes(); 
 byte[] reducedByteArray = new byte[byteString.length()]; 
 for (int i = 0; i < byteString.length(); i++) { 
 reducedByteArray[i] = byteArray[i]; 
 } 
 outputStream.write(reducedByteArray); 
 outputStream.write(10); 
 for(int i=0;i<reducedByteArray.length;i++) 
 outputStream.write(8); 
 this.login = login; 
 System.out.println("user has logged in sucessfully :" + 
 login); 
 List<ServerWorker> workerList = server.getWorkerList(); 
 // gets the list of all workers 
 // send current user all other online user 
 for (ServerWorker worker : workerList) { 
 if (worker.getLogin() != null) { 
 if (!login.equals(worker.getLogin())) { 
 String msg2 = "online " + 
 worker.getLogin() + "\n"; 
 send(msg2); 
 } 
 } // iterate through the list and send a message to 
// each worker ....
 String onlineMsg = "online" + " " + login + "\n"; 
 // sends the status of current user to other users 
 for (ServerWorker worker1 : workerList) { 
 if (!login.equals(worker1.getLogin())) { 
 worker1.send(onlineMsg);// send all 
// other user online msg
 } 
 } 
 } 
 } else { 
 String msg = "error login\n"; 
 String byteString = msg.trim(); 
 byte[] byteArray = (msg.trim()).getBytes(); 
 byte[] reducedByteArray = new byte[byteString.length()]; 
 for (int i = 0; i < byteString.length(); i++) { 
 reducedByteArray[i] = byteArray[i]; 
 } 
 outputStream.write(reducedByteArray); 
 outputStream.write(10); 
 for(int i=0;i<reducedByteArray.length;i++) 
 outputStream.write(8); 
 System.err.println("Login failed for " + login); 
 } 
 } 
 } 
 private void send(String msg) throws IOException { 
 if (login != null) { 
 String byteString = msg.trim(); 
 byte[] byteArray = (msg.trim()).getBytes(); 
 byte[] reducedByteArray = new byte[byteString.length()]; 
 for (int i = 0; i < byteString.length(); i++) { 
 reducedByteArray[i] = byteArray[i]; 
 } 
 outputStream.write(reducedByteArray); 
 outputStream.write(10); 
 for(int i=0;i<reducedByteArray.length;i++) 
 outputStream.write(8); 
 } 
 } 
 // access the output stream of current client socket and send msg to user 
 private void handleMessage(String[] tokens) throws IOException { 
 String sendTo = tokens[1]; 
 String body = tokens[2]; 
 boolean isTopic = sendTo.charAt(0) == '#'; 
 List<ServerWorker> workerList = server.getWorkerList(); 
 for (ServerWorker worker : workerList) { 
 if (isTopic) { 
 if (worker.isMemberofTopic(sendTo)) { 
 String outMsg = login + " :  " + body + "\n"; 
 worker.send(outMsg); 
 sendTextToFile(outMsg); 
 } 
 } else { 
 if (sendTo.equalsIgnoreCase(worker.getLogin())) { 
 String outMsg = login + " :  " + body + "\n"; 
 worker.send(outMsg); 
 sendTextToFile(outMsg); 
 } 
 } 
 } 
 } 
 public boolean isMemberofTopic(String topic) { 
 return topicSet.contains(topic); 
 } 
 private void handleJoin(String[] tokens) { 
 if (tokens.length > 1) { 
 String topic = tokens[1]; 
 topicSet.add(topic); 
 } 
 } 
 private void handleLeave(String[] tokens) { 
 if (tokens.length > 1) { 
 String topic = tokens[1]; 
 topicSet.remove(topic); 
 } 
 } 
 private void sendTextToFile(String message) throws FileNotFoundException { 
 try (FileWriter f = new FileWriter("chat.txt", true); PrintWriter p = new 
 PrintWriter(new BufferedWriter(f));) { 
 p.println(message); 
 } catch (IOException e) { 
 e.printStackTrace(); 
 } 
 } 
 private void handleSent(String[] tokens) throws IOException { 
 String fname = tokens[1]; 
 String folder = tokens[2]; 
 String receiver = tokens[3]; 
 String m = "file transfering to" + receiver; 
 FileInputStream instream = null; 
 FileOutputStream outstream = null; 
 File infile = new File(fname); 
 File outfile = new File(folder); 
 instream = new FileInputStream(infile); 
 outstream = new FileOutputStream(outfile); 
 byte[] buffer = new byte[1024]; 
 int length; 
 this.send(m); 
 List<ServerWorker> workerList = server.getWorkerList(); 
 for (ServerWorker worker : workerList) { 
 if (receiver.equalsIgnoreCase(worker.getLogin())) { 
 while ((length = instream.read(buffer)) > 0) { 
 outstream.write(buffer, 0, length); 
 } 
 m = "file successfully transfered "; 
 worker.send(m); 
 instream.close(); 
 outstream.close(); 
 } 
 } 
 System.out.println("File copied successfully!!"); 
 } 
 private void handleImage(String[] tokens) throws IOException { 
 int width = 963; // width of the image 
 int height = 640; // height of the image 
 BufferedImage image = null; 
 File f = null; 
 String Imagefile = tokens[1]; 
 String file = tokens[2]; 
 String receiver = tokens[3]; 
 String outMsg = " Image transfer on process "; 
 this.send(outMsg); 
 List<ServerWorker> workerList = server.getWorkerList(); 
 for (ServerWorker worker : workerList) { 
 if (receiver.equalsIgnoreCase(worker.getLogin())) { 
 try { 
 f = new File(Imagefile); // image file path 
 image = new BufferedImage(width, height, 
 BufferedImage.TYPE_INT_ARGB); 
 image = ImageIO.read(f); 
 System.out.println("Reading complete."); 
 } catch (IOException e) { 
 System.out.println("Error: " + e); 
 } 
 // write image 
 try { 
 f = new File(file); // output file path 
 ImageIO.write(image, "jpg", f); 
 System.out.println("Writing complete."); 
 } catch (IOException e) { 
 System.out.println("Error: " + e); 
 } 
 outMsg = "Image is transferd successfully" + "to " + 
 receiver + " \n"; 
 worker.send(outMsg); 
 } 
 } 
 } 
 }