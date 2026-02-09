package IsmailEmir;
import java.io.*;

public abstract class User implements Serializable {
	protected String id;
	protected String name;
	protected String surname;
	protected String password;
	
	public User(String id, String name, String surname, String password) {
		this.id = id;
		this.name = name;
		this.surname = surname;
		this.password = password;
	}
	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	public String getPassword() {
		return password;
	}
	
}
