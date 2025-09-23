import java.util.Arrays;

public class algo16 {

    public static void main(String[] args) {
        int[] data = {9, 6, 4, 3, 7, 1, 6, 10, 20, 61, 43, 80, 100, 54, 32, 36, 75, 81, 17, 19, 1020, 55, 57, 82, 84, 16, 21, 28, 99, 89, 87, 73, 74, 76, 78, 79, 83, 85};
        
        int target = 36;

        long startTime = System.nanoTime();
        int seqResult = sequentialSearch(data, target);
        long endTime = System.nanoTime();
        long seqDuration = endTime - startTime;
        System.out.println("Sequential Search result: " + seqResult + ", Time taken: " + seqDuration + " nanoseconds");

        Arrays.sort(data);
        
        startTime = System.nanoTime();
        int binResult = binarySearch(data, target);
        endTime = System.nanoTime();
        long binDuration = endTime - startTime;
        System.out.println("Binary Search result: " + binResult + ", Time taken: " + binDuration + " nanoseconds");
    }

    public static int sequentialSearch(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] data, int target) {
        int left = 0;
        int right = data.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (data[mid] == target) {
                return mid; 
            }

            if (data[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1; 
    }
}