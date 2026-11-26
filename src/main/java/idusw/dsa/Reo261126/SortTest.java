package idusw.dsa.Reo261126;
import idusw.dsa.Reo261107_HW.MyArrayList;
import java.util.Arrays;
import java.util.Random;

public class SortTest {
    public static void main(String[] args) {
        Integer[] arr = new Integer[10];
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        System.out.println("정렬 전: " + Arrays.toString(arr));

        QuickSort_Horea<Integer> sorter = new QuickSort_Horea<>();
        sorter.quickSort(arr, 0, arr.length - 1);

        System.out.println("정렬 후: " + Arrays.toString(arr));
    }
}
