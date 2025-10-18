/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MoaathAlrajab
 */
public class BinarySearch {

    public static int runBinarySearchIteratively(
            int[] sortedArray, int key, int low, int high) {
        int index = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + ((high - low) / 2);
            if (sortedArray[mid] < key) {
                low = mid + 1;
            } else if (sortedArray[mid] > key) {
                high = mid - 1;
            } else if (sortedArray[mid] == key) {
                index = mid;
                break;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int[] data = {2, 4, 6, 8, 10, 12, 14};
        int key = 10;
        int result = runBinarySearchIteratively(data, key, 0, data.length - 1);

        if (result != Integer.MAX_VALUE) {
            System.out.println("Key " + key + " found at index " + result);
        } else {
            System.out.println("Key " + key + " not found.");
        }
    }
}
    //ToDo 2: Call the above method and test the algorithm  
    // provide time and space analysis
    //ANSWER - TIME COMPLEXITY is O(log n) SPACE COMPLEXITY O(1)


