package idusw.dsa.Reo261204_exam_ex.sort;

public class MergeSort {
    public int[] mergeSort(int[] arr, int p, int r) { // p : start, r : end
        if(p < r) {
            int q = (p+r)/2;
            mergeSort(arr, p, q); // 전체 8, 앞 4 -> 2 * 2
            mergeSort(arr, q+1, r); // 뒷 4
            merge(arr, p, q, r);
        }
        return arr;
    }
    public void merge(int[] arr, int p, int q, int r) { // q : mid
        int[] tmp = new int[arr.length];

        int i = p; int j = q+1; int t = 0;
        while(i <= q && j <= r) {
            if(arr[i] <= arr[j])
                tmp[t++] = arr[i++];
            else
                tmp[t++] = arr[j++];
        }
        while(i <= q) // 왼쪽 배열 남아있는 경우
            tmp[t++] = arr[i++];
        while(j <= r) // 오른쪽 배열 남아있는 경우
            tmp[t++] = arr[j++];
        // 병합하면서 tmp 배열에 저장

        i = p; t = 0;
        while(i <= r)
            arr[i++] = tmp[t++]; // tmp 배열을 arr 배열에 복사
    }
}
