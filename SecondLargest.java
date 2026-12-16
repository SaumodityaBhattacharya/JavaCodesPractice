import java.util.*;
class Solution {
    public int getSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num < largest && num > secondLargest) {
                secondLargest = num;
            }
        }

        return secondLargest;
    }
    public static void main(String[] args){
        int[] arr={10,4,5,10};
        Solution sol=new Solution();
        System.out.println(sol.getSecondLargest(arr));
    }
}
