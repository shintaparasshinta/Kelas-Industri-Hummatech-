public class Pustaka {
    private int id;
    private String judul;
    private int jumlah;

   
    public void setId(int id) {
        this.id = id;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }


    public int getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public int getJumlah() {
        return jumlah;
    }


    public static void main(String[] args) {
        Pustaka pustaka = new Pustaka();


        pustaka.setId(101);
        pustaka.setJudul("Habis Gelap Terbitlah Terang");
        pustaka.setJumlah(10);


        System.out.println("ID = " + pustaka.getId());
        System.out.println("Judul = " + pustaka.getJudul());
        System.out.println("Jumlah = " + pustaka.getJumlah());
    }
}
