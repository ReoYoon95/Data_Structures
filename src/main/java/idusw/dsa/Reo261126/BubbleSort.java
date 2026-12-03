package idusw.dsa.Reo261126;

public class BubbleSort {
    public static void bubbleSort(int[] arr) {
        int size = arr.length;
        for(int i = 0; i < size -1; i ++) {
            for(int j = 0; j < size - i - 1; j++) {
                if(arr[j]> arr[j+1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = tmp;
                }
            }
        }
    }

//    //교수님 코드
//    public int[] selectionByDesc(int[] arr, int n) {
//        int[] ret = new int[arr.length];
//        int j = 0;
//
//        for(int last = n-1; last >= 1; last--) {
//            int k = theLargest(arr, last); //가장 큰 값을 가진 원소의 인덱스를 반환
//            ret[j++] = arr[k];
//        }
//
//        ret[j] = arr[0];
//        return ret;
//    }
//
//    public int[] bubbleByAsc(int[] arr, int n) {
//        int tmp = 0;
//
//        for(int last = n-1; last >= 1; last--){ // 세타 n*n
//            for(int i = 0; i < last; i++){
//                if(arr[i] > arr[i+1]){ // 두 원소 중 큰 값을 뒤쪽에 배치
//                    tmp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i+1] = tmp;
//                }
//            }
//        }
//        return arr;
//    }
//
//    public int theLargest(int[] arr, int last) { // i: n-1, n-2, n-3
//            int idx = 0;
//            for(int j = 1; j <= last; j++ ) {
//                if(arr[j] > arr[idx]) {
//                    idx = j;
//                }
//            }
//            return idx;
//        }
}
