package SortingAlgos;

import java.util.ArrayList;
import java.util.List;

public class BubbleSort {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(10,20,10,30,50,25,15));
        System.out.println(arr.toString());
        bubbleSort(arr);
        System.out.println(arr.toString());
    }

    public static void bubbleSort(List<Integer> arr){
        int n = arr.size();
        for(int i = 0; i <= n - 1; i++){
            boolean swapped = false;
            for(int j = 1; j <= n - i - 1; j++){
                if (arr.get(j-1) > arr.get(j)){
                    int temp = arr.get(j-1);
                    arr.set(j-1, arr.get(j));
                    arr.set(j, temp);
                    swapped = true;
                }
            }
            if(!swapped){
                return;
            }
        }
    }
}
