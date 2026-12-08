package idusw.dsa.Reo261204_exam_ex.sort;

import idusw.dsa.Reo261029middleTest.MyArrayList;

public class SelectionSort { // MyArrayList 클래스 상속

    public int[] selectionByAsc(int[] arr, int n) {
        int tmp = 0;
        for(int last = n-1; last >= 1; last--){
            int k = theLargest(arr, last); //가장 큰 값을 가진 원소의 인덱스를 반환
            tmp = arr[k];
            arr[k] = arr[last];
            arr[last] = tmp;
        }
        return arr;
    }
    public int[] selectionByDesc(int[] arr, int n) {
        int[] ret = new int[arr.length];
        int j = 0;
        for(int last = n-1; last >= 1; last--) {
            int k = theLargest(arr, last); //가장 큰 값을 가진 원소의 인덱스를 반환
            ret[j++] = arr[k];
        }
        ret[j] = arr[0];
        return ret;
    }

    public int theLargest(int[] arr, int last) { // i: n-1, n-2, n-3
        int idx = 0;
        for(int j = 1; j <= last; j++ ) {
            if(arr[j] > arr[idx]) {
                idx = j;
            }
        }
        return idx;
    }

}
