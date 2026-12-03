package idusw.dsa.Reo261126;

public class InsertionSort {

    public static void insertSort(int[] arr) {
        int size = arr.length;
        int target = 0;

        for(int i = 1; i < size; i++) {
            target = arr[i];
            int j = i-1;

            while(j >= 0 && target < arr[j]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j + 1] = target;
        }
    }


////    교수님코드
//    public int[] insertionByAsc(int[] arr, int n) {
//
//        for(int i = 1; i < n; i++){ // i = 1, j = 0 , i = 2, j = 1
//            int j = i - 1;
//            int newItem = arr[i];
//            // A[0] ~ A[i-1] 정렬된 상태임
//            while(j >= 0 && arr[j] > newItem){
//                arr[j+1] = arr[j];
//                j--;
//            }
//            arr[j+1] = newItem;
//        }
//        return arr;
//    }

}
