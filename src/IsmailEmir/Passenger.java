package IsmailEmir;

public class Passenger extends User{
	private String contactInfo;

	public Passenger(String id, String name, String surname, String password, String contactInfo) {
		super(id, name, surname, password);
		this.contactInfo = contactInfo;
	}

	public String getContactInfo() {
		return contactInfo;
	}
}
