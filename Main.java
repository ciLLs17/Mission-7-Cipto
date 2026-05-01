// Program utama
public class Main {
    public static void main(String[] args) {

        StudentRegistration sr = new StudentRegistration();

        // Data valid
        try {
            sr.register("Cipto", 20);
        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Nama kosong
        try {
            sr.register("", 19);
        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Umur tidak valid
        try {
            sr.register("Tono", 14);
        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}