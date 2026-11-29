package idusw.dsa.Reo261126;

public class SelectionSort {
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }


//    **교수님 코드**
//    public class SelectionSort { // MyArrayList 클래스 상속
//
//        public int[] selectionByAsc(int[] arr, int n) {
//            int tmp = 0;
//            for(int last = n-1; last >= 1; last--){
//                int k = theLargest(arr, last); //가장 큰 값을 가진 원소의 인덱스를 반환
//                tmp = arr[k];
//                arr[k] = arr[last];
//                arr[last] = tmp;
//            }
//            return arr;
//        }
//
//        public int theLargest(int[] arr, int last) { // i: n-1, n-2, n-3
//            int idx = 0;
//            for(int j = 1; j <= last; j++ ) {
//                if(arr[j] > arr[idx]) {
//                    idx = j;
//                }
//            }
//            return idx;
//        }
//    }
}