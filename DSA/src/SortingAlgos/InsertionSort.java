package SortingAlgos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InsertionSort {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(5,3,4,1,2));
        Scanner sc = new Scanner(System.in);

        System.out.println(arr.toString());
        insertionSort(arr);
        System.out.println(arr.toString());

    }

    public static void swap(List<Integer>arr, int ind1, int ind2){
        int temp = arr.get(ind1);
        arr.set(ind1, arr.get(ind2));
        arr.set(ind2, temp);
    }

    public static void insertionSort(List<Integer>arr){
        int n = arr.size();
        for(int i = 0; i < n - 1; i++){
            int j = i + 1;
            while( j > 0 && (arr.get(j) < arr.get(j - 1))){
                swap(arr, j, j-1);
                j--;
            }
        }
    }
}
