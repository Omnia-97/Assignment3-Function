public class Problem3 {
    public static void main(String[] args) {
        int[] arr = {123, 280, 320, 4520, 180, 120, 80};
int maxNumInArr = getMax(arr);
        System.out.println("The maximum value in the array = " + maxNumInArr);
    }

    static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
