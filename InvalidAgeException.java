// Exception untuk kesalahan umur
public class InvalidAgeException extends Exception {

    // Konstruktor tanpa parameter
    public InvalidAgeException() {
        super("Umur tidak memenuhi syarat Universitas!");
    }

    // Konstruktor dengan parameter pesan
    public InvalidAgeException(String msg) {
        super(msg);
    }
}