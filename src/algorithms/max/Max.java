package algorithms.max;

public class Max {
    public static void main(String[] args) {
        int[] array = {5, 1, 8, 7, 82, 10, 344, 23, 77, 0, 78, 15, 25, 45};
        int max = max(array);
        System.out.println(max);

    }

    public static int max(int[] array) {
        int max = -100000000;

        for (int e : array) {
            if (max < e) {
                max = e;
            }
        }

        return max;
    }

}