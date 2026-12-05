package idusw.dsa.Reo261204_exam_ex.sort;

public class BubbleSort {
    public int[] bubbleByAsc(int[] arr, int n) {
        int tmp = 0;
        for(int last = n-1; last >= 1; last--){ // 세타 n*n
            for(int i = 0; i < last; i++){
                if(arr[i] > arr[i+1]){ // 두 원소 중 큰 값을 뒤쪽에 배치
                    tmp = arr[i];
                    arr[i] = arr[i+1]; // 작은 값을 앞
                    arr[i+1] = tmp; // 큰 값은 뒤
                }
            }
        }
        return arr;
    }
}
