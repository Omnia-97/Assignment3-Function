public class Problem2 {
    public static void main(String[] args) {
        int[] arr = {30, 50, 80, 100};
        int totalNumberOfElements = getNumOfElements(arr);
        System.out.println("total number of elements in the array " + totalNumberOfElements);
    }

    static int getNumOfElements(int[] arr) {
        return arr.length;
    }
}
