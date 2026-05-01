package teamproject.UserInfo;


import java.util.*;
public class UserInfo {

	private UUID Uuid;
	private String Username;
	private String Password;
	private String FirstName;
	private String LastName;
	private String Email;
	
	public UserInfo(UUID uuid, String username, String password, String firstname, String lastname, String email) {
		this.Uuid = uuid;
		this.Username = username;
		this.Password = password;
		this.FirstName = firstname;
		this.LastName = lastname;
		this.Email = email;
		
	}
	
	
	public UUID getUuid() { return this.Uuid;}
	public String getUsername() { return this.Username;}
	public String getPassword() { return this.Password;}
	public String getFirstName() { return this.FirstName;}
	public String getLastName() { return this.LastName;}
	public String getEmail() {return this.Email;}
	
	public void setUsername(String username) { this.Username = username;}
	public void setPassword(String password) { this.Password = password;}
	public void setFirstName(String firstname) { this.FirstName = firstname;}
	public void setLastName(String lastname) { this.LastName = lastname;}
	public void setEmail(String email) {this.Email = email;}
	
	
}
