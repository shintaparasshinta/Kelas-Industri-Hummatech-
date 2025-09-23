import java.util.ArrayList;
import java.util.Scanner;

public class algo8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> dataList = new ArrayList<>();

        System.out.print("Masukkan jumlah data: ");
        int n = scanner.nextInt();

        System.out.println("Masukkan elemen data:");
        for (int i = 0; i < n; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            dataList.add(scanner.nextInt());
        }

        selectionSortDescending(dataList);

        System.out.println("Deret data setelah diurutkan secara descending:");
        for (int num : dataList) {
            System.out.print(num + " ");
        }
    }

    public static void selectionSortDescending(ArrayList<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j) > list.get(maxIdx)) {
                    maxIdx = j;
                }
            }

            int temp = list.get(maxIdx);
            list.set(maxIdx, list.get(i));
            list.set(i, temp);
        }
    }
}