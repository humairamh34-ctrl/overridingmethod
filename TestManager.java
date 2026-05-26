import javax.swing.JOptionPane;

// Superclass Karyawan
class Karyawan {
    // Tanda '-' pada diagram berarti private
    private String nama;
    private double gaji;
    private double Persennaikgaji;

    // Constructor Karyawan
    public Karyawan(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
        this.Persennaikgaji = 0.10; // Default 10% (0,10) sesuai instruksi diagram
    }

    // Getter dan Setter sesuai Class Diagram
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setGaji(double gaji) {
        this.gaji = gaji;
    }

    public void setPersentase(double persen) {
        this.Persennaikgaji = persen;
    }

    // Method getGaji() di superclass
    public double getGaji() {
        return gaji;
    }

    public double getPersen() {
        return Persennaikgaji;
    }

    // Perhitungan kenaikan gaji sesuai rumus di diagram: gaji = gaji + (gaji * persen)
    public void naikkanGaji() {
        this.gaji = this.gaji + (this.gaji * this.Persennaikgaji);
    }
}

// Subclass Manager (Turunan dari Karyawan)
class Manager extends Karyawan {
    private double bonus;

    // Constructor Manager
    public Manager(String nama, double gaji) {
        super(nama, gaji); // Memanggil constructor superclass
        this.bonus = 0;    // Default bonus diatur awal ke 0
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    // PENERAPAN POLYMORPHISM (Method Overriding)
    // Mengoverride getGaji() untuk menghitung Gaji Pokok + Bonus
    @Override
    public double getGaji() {
        return super.getGaji() + bonus;
    }
}

// Main Class Utama sesuai diagram
public class TestManager {
    public static void main(String[] args) {
        // Menggunakan JOptionPane untuk semua input-output seperti tugas sebelumnya
        JOptionPane.showMessageDialog(null, "Selamat Datang di Sistem Pendataan Gaji Karyawan & Manager", "Aplikasi Gaji", JOptionPane.INFORMATION_MESSAGE);
        
        // 1. INPUT DATA KARYAWAN BIASA
        String namaKaryawan = JOptionPane.showInputDialog("Masukkan Nama Karyawan:");
        String inputGajiKaryawan = JOptionPane.showInputDialog("Masukkan Gaji Pokok Karyawan:");
        double gajiKaryawan = Double.parseDouble(inputGajiKaryawan);
        
        Karyawan karyawan1 = new Karyawan(namaKaryawan, gajiKaryawan);
        
        // Tampilkan info sebelum kenaikan gaji
        JOptionPane.showMessageDialog(null, 
                "=== INFO KARYAWAN (Awal) ===\n" +
                "Nama: " + karyawan1.getNama() + "\n" +
                "Gaji Pokok: Rp " + karyawan1.getGaji(), 
                "Detail Karyawan", JOptionPane.INFORMATION_MESSAGE);
        
        // Proses kenaikan gaji karyawan biasa (10%)
        karyawan1.naikkanGaji();
        
        // Tampilkan info setelah kenaikan gaji
        JOptionPane.showMessageDialog(null, 
                "=== INFO KARYAWAN (Setelah Kenaikan Gaji 10%) ===\n" +
                "Nama: " + karyawan1.getNama() + "\n" +
                "Gaji Baru: Rp " + karyawan1.getGaji(), 
                "Detail Karyawan", JOptionPane.INFORMATION_MESSAGE);


        // 2. INPUT DATA MANAGER
        String namaManager = JOptionPane.showInputDialog("Masukkan Nama Manager:");
        String inputGajiManager = JOptionPane.showInputDialog("Masukkan Gaji Pokok Manager:");
        double gajiManager = Double.parseDouble(inputGajiManager);
        String inputBonus = JOptionPane.showInputDialog("Masukkan Bonus Manager:");
        double bonusManager = Double.parseDouble(inputBonus);
        
        Manager manager1 = new Manager(namaManager, gajiManager);
        manager1.setBonus(bonusManager);
        
        // Tampilkan info manager sebelum kenaikan gaji pokok (Mendemonstrasikan Overriding)
        // getGaji() di bawah otomatis menghasilkan Gaji Pokok + Bonus karena aturan Overriding
        JOptionPane.showMessageDialog(null, 
                "=== INFO MANAGER (Awal) ===\n" +
                "Nama: " + manager1.getNama() + "\n" +
                "Bonus: Rp " + manager1.getBonus() + "\n" +
                "Total Pendapatan (Gaji Pokok + Bonus): Rp " + manager1.getGaji(), 
                "Detail Manager", JOptionPane.INFORMATION_MESSAGE);
        
        // Proses kenaikan gaji pokok manager (10%)
        manager1.naikkanGaji();
        
        // Tampilkan info manager setelah kenaikan gaji pokok
        JOptionPane.showMessageDialog(null, 
                "=== INFO MANAGER (Setelah Kenaikan Gaji Pokok 10%) ===\n" +
                "Nama: " + manager1.getNama() + "\n" +
                "Bonus Tetap: Rp " + manager1.getBonus() + "\n" +
                "Total Pendapatan Baru (Gaji Baru + Bonus): Rp " + manager1.getGaji(), 
                "Detail Manager", JOptionPane.INFORMATION_MESSAGE);
                
        System.exit(0);
    }
}
