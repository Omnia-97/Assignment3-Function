public class Problem5 {
    public static void main(String[] args) {
        int[] arr = {12, 281, 32, 423, 181, 121, 10};
        calculateEven(arr);
    }

    static void calculateEven(int[] arr) {
        int count = 0;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
                sum += arr[i];
            }
        }
        System.out.println("the count of even numbers in the array = " + count);
        System.out.println("the sum of all even numbers = " + sum);
    }
}
