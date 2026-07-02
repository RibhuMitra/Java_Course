package Searching;
import java.util.*;

/***
public class linear_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int ans = linearsearch(arr, 5);
        System.out.println(ans);
    }


    // --------- LINEAR SEARCH ------------
    static int linearsearch(int[] arr, int target) {

        if ( arr.length == 0 )
            return -1;

        for ( int i=0; i < arr.length; i++ ) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
***/

public class linear_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        System.out.println("Enter an array :");
        ArrayList<Integer>arr = new ArrayList<>();
        for ( int i = 0; i < n; i++ ) {
            arr.add(sc.nextInt());
        }
        System.out.println("Enter the element to be searched");
        int target = sc.nextInt();

        int search_response = linearsearch(arr, target);
        if ( search_response != -1 ) {
            System.out.println("Element found at index " + search_response);
        }
        else {
            System.out.println("Element not found in the array you entered.");
        }
    }

    static int linearsearch(ArrayList<Integer>arr, int target) {

        if (arr.isEmpty()) {
            return -1;
        }

        for ( int i=0; i < arr.size(); i++ ) {
            if ( arr.get(i) == target ) {
                return i;
            }
        }
        return -1; // no target has been found because the previous two return statements weren't executed
    }
}