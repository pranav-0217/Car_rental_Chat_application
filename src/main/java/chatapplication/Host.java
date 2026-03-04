package chatapplication; 
 import java.io.Serializable; 
 import java.util.Objects; 
 public class Host implements Serializable { 
 /** 
 * 
 */ 
 private static final long serialVersionUID = 3232644633873714095L; 
 private String name; 
 private Integer id; 
 private String hostUsername; 
 private String hostPassword; 
 private String carName; 
 public String getName() { 
 return name; 
 } 
 public void setName(String name) { 
 this.name = name; 
 } 
 public Integer getId() { 
 return id; 
 } 
 public void setId(Integer id) { 
 this.id = id; 
 } 
 public String getHostUsername() { 
 return hostUsername; 
 } 
 public void setHostUsername(String hostUsername) { 
 this.hostUsername = hostUsername; 
 } 
 public String getHostPassword() { 
 return hostPassword; 
 } 
 public void setHostPassword(String hostPassword) { 
 this.hostPassword = hostPassword; 
 } 
 public String getCarName() { 
 return carName; 
 } 
 public void setCarName(String carName) { 
 this.carName = carName; 
 } 
 @Override 
 public int hashCode() { 
 return Objects.hash(carName, hostPassword, hostUsername, id, name); 
 } 
 @Override 
 public boolean equals(Object obj) { 
 if (this == obj) 
 return true; 
 if (obj == null) 
 return false; 
 if (getClass() != obj.getClass()) 
 return false; 
 Host other = (Host) obj; 
 return Objects.equals(carName, other.carName) && 
 Objects.equals(hostPassword, other.hostPassword) 
 && Objects.equals(hostUsername, other.hostUsername) 
 && Objects.equals(id, other.id) 
 && Objects.equals(name, other.name); 
 } 
 @Override 
 public String toString() { 
 return "Host [name=" + name + ", id=" + id + ", hostUsername=" + 
 hostUsername + ", hostPassword=" + hostPassword 
 + ", carName=" + carName + "]"; 
 } 
 }