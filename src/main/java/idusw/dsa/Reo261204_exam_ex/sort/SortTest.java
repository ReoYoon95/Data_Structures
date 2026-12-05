package idusw.dsa.Reo261204_exam_ex.sort;

import java.util.Arrays;

public class SortTest {
    public static void main(String[] args) {
        int[] intArray = {8, 31, 48, 73, 3, 65, 20, 29, 11, 15};
        SortTest.toString(intArray);
        int[] retArr = null;

        MergeSort mergeSort = new MergeSort();
        retArr = mergeSort.mergeSort(intArray, 0, intArray.length - 1);
        System.out.println("mergeSort : " + Arrays.toString(retArr));

        ShellSort shellSort = new ShellSort();
        retArr = shellSort.shellSort(intArray);
        System.out.println("shellSort : " + Arrays.toString(retArr));

        QuickSort quickSort = new QuickSort();
        retArr = quickSort.quickSort(intArray, 0, intArray.length - 1);
        System.out.println("quickSort : " + Arrays.toString(retArr));

        // Arrays 는 java.util에 포함된 클래스로, 배열을 효율적으로 다루기 위한 메소드를 제공
        SelectionSort selectionSort = new SelectionSort();
        retArr = selectionSort.selectionByAsc(intArray,intArray.length);
        System.out.println(Arrays.toString(retArr));

        retArr = selectionSort.selectionByDesc(intArray,intArray.length);
        System.out.println(Arrays.toString(retArr));

        BubbleSort bubbleSort = new BubbleSort();
        retArr = bubbleSort.bubbleByAsc(intArray,intArray.length);
        System.out.println(Arrays.toString(retArr));

    }
    public static void toString(int[] arr) {
        System.out.print("[");
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i]);
            if(i < arr.length-1)
                System.out.print(", ");
        }
        System.out.println("]");
    }
}
