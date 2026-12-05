package idusw.dsa.Reo261204_exam_ex.sort;

public class ShellSort {
    public int[] shellSort(int[] arr) {
        for(int h = arr.length / 7; h > 5; h = h/5 -1) { // h : gap
            for(int k = 0; k <= h-1;k++)
                stepInsertSort(arr, k, h);
        }
        stepInsertSort(arr, 0, 1);
        return arr;
    }
    public void stepInsertSort(int[] arr, int k, int h) {
        int j, insItem;
        for(int i = k+h; i <= arr.length-1; i += h) {
            insItem = arr[i];
            for(j=i-h;j >= 0 && arr[j] > insItem;j-=h) {
                arr[j+h] = arr[j];
            }
            arr[j+h] = insItem;
        }
    }
}
