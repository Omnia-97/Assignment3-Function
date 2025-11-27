public class Problem7 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 3, 6};
        countGeneral(arr);
    }

    static void countGeneral(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean isNotUniqueNumber = false;
            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    isNotUniqueNumber = true;
                    break;
                }
            }
            if (isNotUniqueNumber) {
                continue;
            }
            int count = 0;
            for (int k = 0; k < arr.length; k++) {
                if (arr[k] == arr[i]) {
                    count++;
                }
            }
            System.out.println(arr[i] + " -> " + count);

        }
    }
}
