// Exception untuk kesalahan nama
public class InvalidNameException extends Exception {

    // Konstruktor default
    public InvalidNameException() {
        super("Nama tidak boleh kosong!");
    }

    // Konstruktor dengan pesan
    public InvalidNameException(String msg) {
        super(msg);
    }
}