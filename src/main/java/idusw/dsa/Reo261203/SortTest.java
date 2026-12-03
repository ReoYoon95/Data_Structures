package idusw.dsa.Reo261203;

import java.util.Arrays;

public class SortTest {
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        int[] testArr = null;

        // 1. 병합 정렬 테스트
        System.out.println("=== 병합 정렬 ===");
        System.out.println("정렬 전: " + Arrays.toString(arr));
        MergeSort mergeSort = new MergeSort();
        testArr = mergeSort.sort(arr);
        System.out.println("정렬 후: " + Arrays.toString(testArr));

        System.out.println();

        // 2. 퀵 정렬 테스트 (병합 정렬과 완전히 동일한 패턴으로 통일!)
        System.out.println("=== 퀵 정렬 ===");
        System.out.println("정렬 전: " + Arrays.toString(arr));
        QuickSort_Horea quickSort = new QuickSort_Horea();
        testArr = quickSort.sort(arr);
        System.out.println("정렬 후: " + Arrays.toString(testArr));
    }
}