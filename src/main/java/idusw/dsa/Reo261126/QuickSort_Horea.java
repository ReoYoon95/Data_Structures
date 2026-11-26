package idusw.dsa.Reo261126;

public class QuickSort_Horea<E extends Comparable<E>> {
    public void quickSort(E[] list, int low, int high) {
        if(low >= high) {
            return;
        }

        E pivot = list[(low + high) / 2];
        int left = low;
        int right = high;

        while(left <= right) {
//            list[left] < pivot
            while(list[left].compareTo(pivot) < 0) {
                left++;
            }
//            list[right] > pivot
            while(list[right].compareTo(pivot) > 0) {
                right--;
            }

            if(left <= right) {
                E tmp = list[left];
                list[left] = list[right];
                list[right] = tmp;

                left++;
                right--;
            }
        }
        quickSort(list, low, right);
        quickSort(list, left, high);
    }
}
