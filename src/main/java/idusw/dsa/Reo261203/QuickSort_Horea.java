package idusw.dsa.Reo261203;

public class QuickSort_Horea {

    public int[] sort(int[] arr) {
        if (arr == null || arr.length <= 1) {       // 배열이 null이거나 원소가 1개 이하면
            return arr;                            // 정렬할 필요 없이 그대로 반환
        }
        int[] copy = arr.clone();                  // 원본 배열(arr) 보존을 위해 복사본 생성
        quickSort(copy, 0, copy.length - 1);       // 복사본을 대상으로 호어 퀵 정렬 수행
        return copy;                               // 정렬 완료된 배열 반환
    }

    public void quickSort(int[] arr, int low, int high) {

        if(low >= high) {
            return;
        }
        int left = low;
        int right = high;
        int pivot = arr[(left + right) / 2];

        while(left <= right) {

            while(arr[left] < pivot) {
                left++;
            }

            while(arr[right] > pivot) {
                right--;
            }

            if(left <= right) {
                int tmp = arr[left];
                arr[left] = arr[right];
                arr[right] = tmp;
                left++;
                right--;
            }
        }
        quickSort(arr, low, right);
        quickSort(arr, left, high);
    }
}
