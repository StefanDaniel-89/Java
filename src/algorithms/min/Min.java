package algorithms.min;

public class Min {
    public static void main(String[] args) {
        int[] array = {5, 1, 8, 7, 82, 10, 344, 23, 77, 0, 78, 15, 25, 45};
        int min = min(array);
        System.out.println(min);

    }

    public static int min(int[] array) {
        int min = 100000000;

        for (int e : array) {
            if (min > e) {
                min = e;
            }
        }

        return min;
    }
}