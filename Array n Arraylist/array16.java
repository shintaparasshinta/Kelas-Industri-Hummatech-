import java.util.ArrayList;

public class array16 {
    public static void main(String[] args) {
        ArrayList <Object> dataSiswa = new ArrayList<>();

        dataSiswa.add("Andi Juliani Parasshinta");
        dataSiswa.add(9);
        dataSiswa.add("Daffa Aufa Sucipto");
        dataSiswa.add(19);
        dataSiswa.add("Diqi Al Farizqi");
        dataSiswa.add(25);
        dataSiswa.add("Ainun Husnul");
        dataSiswa.add(2);
        dataSiswa.add("Juliani Shinta");
        dataSiswa.add(10);

        for (int i = 0; i <dataSiswa.size(); i++) {
            if (dataSiswa.get(i) instanceof String) {
                System.out.print("Nama : " + dataSiswa.get(i));
            } else if (dataSiswa.get(i) instanceof Integer) {
                System.out.println(" \t| Usia : " + dataSiswa.get(i));
            }
        }
    }
}
