package chatapplication; 
 import java.io.Serializable; 
 import java.util.Objects; 
 public class Customer implements Serializable { 
 /** 
 * 
 */ 
 private static final long serialVersionUID = -7953111197690485140L; 
 private Integer hostId; 
 private Integer id; 
 private String customerUsername; 
 private String customerPassword; 
 private String name; 
 public Integer getHostId() { 
 return hostId; 
 } 
 public void setHostId(Integer hostId) { 
 this.hostId = hostId; 
 } 
 public Integer getId() { 
 return id; 
 } 
 public void setId(Integer id) { 
 this.id = id; 
 } 
 public String getCustomerUsername() { 
 return customerUsername; 
 } 
 public void setCustomerUsername(String customerUsername) { 
 this.customerUsername = customerUsername; 
 } 
 public String getCustomerPassword() { 
 return customerPassword; 
 } 
 public void setCustomerPassword(String customerPassword) { 
 this.customerPassword = customerPassword; 
 } 
 public String getName() { 
 return name; 
 } 
 public void setName(String name) { 
 this.name = name; 
 } 
 @Override 
 public int hashCode() { 
 return Objects.hash(customerPassword, customerUsername, hostId, id, 
 name); 
 } 
 @Override 
 public boolean equals(Object obj) { 
 if (this == obj) 
 return true; 
 if (obj == null) 
 return false; 
 if (getClass() != obj.getClass()) 
 return false; 
 Customer other = (Customer) obj; 
 return Objects.equals(customerPassword, other.customerPassword) 
 && Objects.equals(customerUsername, 
 other.customerUsername) && Objects.equals(hostId, other.hostId) 
 && Objects.equals(id, other.id) && Objects.equals(name, 
 other.name); 
 } 
 @Override 
 public String toString() { 
 return "Customer [hostId=" + hostId + ", id=" + id + ",  customerUsername=" + customerUsername 
 + ", customerPassword=" + customerPassword + ", name=" 
 + name + "]"; 
 } 
 }