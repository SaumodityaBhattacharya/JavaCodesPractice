import java.util.Arrays;
class Solution {
    public void binSort(int[] arr) {
        int count=0;
        for(int n:arr){
            if(n==0)
            count++;
      }
      for(int i=0;i<arr.length;i++){
          arr[i]=(i<count)?0:1;
      }
    }
    public static void main(String[] args){
        int[] arr={0,0,1,1,1,1,1,1,0,1,0,1,1,0};
        Solution sol=new Solution();
        sol.binSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
