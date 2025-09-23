import java.util.Arrays;

public class algo5 {
    public static void main(String[] args) {
        int[] arr = {27, 80, 8, 46, 16, 12, 50};

        Arrays.sort(arr);

        System.out.println("Deret data setelah diurutkan secara ascending:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}