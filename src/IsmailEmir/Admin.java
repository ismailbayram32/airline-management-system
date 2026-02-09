package IsmailEmir;

public class Admin extends User {

	public Admin(String id, String name, String surname, String password) {
		super(id, name, surname, password);
	}

	public void manageStaff() {
        System.out.println("Personel yonetimi modulu aciliyor...");
    }

    public void editFlights() {
        System.out.println("Ucus duzenleme modulu aciliyor...");
    }
}
