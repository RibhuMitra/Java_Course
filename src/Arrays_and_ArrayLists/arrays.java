package Arrays_and_ArrayLists;

public class arrays {
    public static void main(String[] args) {
        // Q : Store a roll number
        int a = 19;

        // Q : Store a person's name
        String name = "Ribhu Mitra";

        int rno1 = 5;
        int rno2 = 6;
        int rno3 = 10;


        int[] arr; // declaration of array. arr is getting defined in the stack
        arr = new int[5]; // initialisation : actually here object is being created in the memory (heap)
        System.out.println(arr[1]); // Returns 0

        String[] arr2 = new String[4];
        System.out.println(arr[0]);  // Returns null







    }
}
