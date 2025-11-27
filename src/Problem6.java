public class Problem6 {
    public static void main(String[] args) {
        int[] arr = {2, 281, 2, 2, 181, 2, 10};
        int count2InArr = count2(arr);
        System.out.println("the occurrences of the number 2 in the array : " + count2InArr);
    }

    static int count2(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 2) {
                count++;
            }
        }
        return count;
    }
}
