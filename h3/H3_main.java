package h3;

public class H3_main {

    public static void main(String[] args) {
        int[] test = {1, 56356, 35, 0, 99, 2};
        int[] result = mergeSort(test);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static int[] mergeSort(int[] x) {
        if (x.length <= 1) {
            return x;
        }

        int mid = x.length / 2;

        int[] left = new int[mid];
        int[] right = new int[x.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = x[i];
        }

        for (int i = 0; i < right.length; i++) {
            right[i] = x[mid + i];
        }

        int[] sortedLeft = mergeSort(left);
        int[] sortedRight = mergeSort(right);

        return merge(sortedLeft, sortedRight);
    }

    public static int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                res[k] = a[i];
                i++;
            } else {
                res[k] = b[j];
                j++;
            }
            k++;
        }

        while (i < a.length) {
            res[k] = a[i];
            i++;
            k++;
        }

        while (j < b.length) {
            res[k] = b[j];
            j++;
            k++;
        }

        return res;
    }
}