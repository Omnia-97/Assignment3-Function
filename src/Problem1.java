public class Problem1 {
    public static void main(String[] args) {
        int[] arr = {30, 50, 80, 100};
        int sumOfArr = getSummation(arr);
        System.out.println("Sum of array elements = " + sumOfArr);
    }

    static int getSummation(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
