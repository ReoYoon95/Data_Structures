package idusw.dsa.Reo261204_exam_ex.sort;

public class QuickSort {
    public int[] quickSort(int[] arr, int p, int r) {
        if(p < r) {
            int q = partition(arr, p, r);
            quickSort(arr, p, q-1);
            quickSort(arr, q+1, r);
        }
        return arr;
    }
    public int partition(int[] arr, int p, int r) {
        int x = arr[r]; // 가장 끝 값 기준
        int i = p - 1;
        int tmp;
        for(int j = p; j < r; j++) {
            if(arr[j] < x) { // 끝 값보다 작은 값을 p 앞에 배치
                i++;
                tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        // 2구역 : 기준
        tmp = arr[i+1];
        arr[i+1] = arr[r];
        arr[r] = tmp;
        return i+1;
    }
}
