package SortingAlgos;

import java.util.ArrayList;
import java.util.List;

public class SelectionSort {

    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(10,20,10,30,50,25,15));
        System.out.println(arr.toString());
        selectionSort(arr);
        System.out.println(arr.toString());
    }

    public static void selectionSort(List<Integer> arr){
        int n = arr.size();
        for(int i = 0; i < n; i++){
            int max_ind = 0;
            for(int j = 1; j <= n - i - 1; j++){
                if(arr.get(j) > arr.get(max_ind)){
                    max_ind = j;
                }
            }

            int temp = arr.get(max_ind);
            arr.set(max_ind, arr.get(n-i-1));
            arr.set(n-i-1, temp);
        }
    }
}
