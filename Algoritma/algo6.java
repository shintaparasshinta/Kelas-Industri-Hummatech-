public class algo6 {
    public static void main(String[] args) {
        int[] arr = {27, 80, 8, 46, 16, 12, 50};

        for (int i = arr.length - 1; i > 0; i--) {
            int maxIdx = i; 
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j; 
                }
            }

            int temp = arr[maxIdx];
            arr[maxIdx] = arr[i];
            arr[i] = temp;
        }

        System.out.println("Deret data setelah diurutkan secara ascending:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}