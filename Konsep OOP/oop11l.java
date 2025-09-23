class Karyawan {
    String nama;
    double gaji;
    double persenNaikGaji;

    Karyawan(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
        this.persenNaikGaji = 0.1; 
    }

    String getNama() {
        return nama;
    }

    void setNama(String nama) {
        this.nama = nama;
    }

    double getGaji() {
        return gaji;
    }

    void setGaji(double gaji) {
        this.gaji = gaji;
    }

    void setPersentase(double persen) {
        this.persenNaikGaji = persen;
    }

    double getPersen() {
        return persenNaikGaji;
    }

    void naikkanGaji() {
        gaji = gaji + (gaji * persenNaikGaji);
    }
}

class Manager extends Karyawan {
    double bonus;

    Manager(String nama, double gaji, double bonus) {
        super(nama, gaji);
        this.bonus = bonus;
    }

    double getBonus() {
        return bonus;
    }

    void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    double getGaji() {
        return super.getGaji() + bonus;
    }
}

public class oop11l {
    public static void main(String[] args) {
        Karyawan karyawan = new Karyawan("Budi", 5000000);
        Manager manager = new Manager("Ani", 7000000, 2000000);

        System.out.println("Gaji Karyawan " + karyawan.getNama() + ": " + karyawan.getGaji());
        System.out.println("Gaji Manager " + manager.getNama() + ": " + manager.getGaji());

        karyawan.naikkanGaji();
        manager.naikkanGaji();

        System.out.println("\nSetelah kenaikan gaji:");
        System.out.println("Gaji Karyawan " + karyawan.getNama() + ": " + karyawan.getGaji());
        System.out.println("Gaji Manager " + manager.getNama() + ": " + manager.getGaji());
    }
}