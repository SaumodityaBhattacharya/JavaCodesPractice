import java.util.*;
class Solution{
    int countDistinct(int[] arr){
        HashSet<Integer> st=new HashSet<>();
        for(int num:arr){
            st.add(num);
        }
        return st.size();
    }
    public static void main(String[] args){
        Solution sol=new Solution();
        int[] arr={2,3,4,2,6};
        System.out.println(sol.countDistinct(arr));
    }
}
