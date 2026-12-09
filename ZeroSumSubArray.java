import java.util.*;
class Solution {
    public static boolean subArrayExists(int arr[]) {
        Set<Integer> seenSums = new HashSet<>();
        int prefixSum = 0;

        for (int num : arr) {
            prefixSum += num;

            if (prefixSum == 0 || seenSums.contains(prefixSum)) {
                return true;
            }

            seenSums.add(prefixSum);
        }

        return false;
    }
    public static void main(String[] args){
      int[] arr={2,3,-1,5,-4};
        System.out.println(Solution.subArrayExists(arr));
    }
}
