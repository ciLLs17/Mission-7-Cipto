// Class untuk registrasi mahasiswa
public class StudentRegistration {

    public void register(String nama, int umur)
            throws InvalidNameException, InvalidAgeException {

        //!Validasi nama
        if (nama == null || nama.trim().equals("")) {
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        //!Validasi umur
        if (umur < 16) {
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        if (umur > 60) {
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        //!Jika valid
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}