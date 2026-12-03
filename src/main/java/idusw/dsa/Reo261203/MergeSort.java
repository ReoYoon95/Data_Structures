package idusw.dsa.Reo261203;

import java.util.Arrays;

public class MergeSort {
    private int[] tmp;

    // 외부에서 배열만 넘겨도 편하게 쓸 수 있도록 오버로딩(초기화 담당)
    public int[] sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return arr;
        }
        int[] copy = arr.clone();
        tmp = new int[arr.length];
        mergeSort(copy, 0, arr.length - 1);
        return copy;
    }

    public void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = (left + right) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right); // 매개변수 순서를 left, mid, right로 통일
    }

    public void merge(int[] arr, int left, int mid, int right) {
        int l = left;
        int idx = left;
        int m = mid + 1;

        while (l <= mid && m <= right) {
            if (arr[l] <= arr[m]) {
                tmp[idx++] = arr[l++];
            } else {
                tmp[idx++] = arr[m++];
            }
        }

        while (l <= mid) {
            tmp[idx++] = arr[l++];
        }

        while (m <= right) {
            tmp[idx++] = arr[m++];
        }

        // [수정됨] idx <= right 가 아니라 i <= right 로 변경
        for (int i = left; i <= right; i++) {
            arr[i] = tmp[i];
        }
    }
}