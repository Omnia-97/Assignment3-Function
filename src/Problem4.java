public class Problem4 {
    public static void main(String[] args) {

        int[] arr = {123, 280, 320, 4520, 180, 120, 80};
        int minNumInArr = getMin(arr);
        System.out.println("The minimum value in the array = " + minNumInArr);
    }

    static int getMin(int[] arr) {
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
}
