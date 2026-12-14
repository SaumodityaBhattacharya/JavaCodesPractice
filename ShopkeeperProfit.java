import java.util.*;
class Main {
    public int profit(int arr[]) {
        int n = arr.length;
        int totalProfit = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() < arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                totalProfit += arr[i];
            } else {
                totalProfit += stack.peek() - arr[i];
            }

            stack.push(arr[i]);
        }

        return totalProfit;
    }
    public static void main(String[] args) {
        int[] arr={5,6,4,7,1,1,2,8};
        Main sol=new Main();
        System.out.println(sol.profit(arr));
    }
}
