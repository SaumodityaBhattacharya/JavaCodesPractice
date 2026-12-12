import java.util.Stack;
class Solution {
    public void deleteMid(Stack<Integer> s) {
        int size = s.size();
        int k = size / 2;
        deleteHelper(s, k);
    }
    private void deleteHelper(Stack<Integer> s, int k) {
        // Base case: top element is the middle element
        if (k == 0) {
            s.pop();
            return;
        }
        int top = s.pop();
        deleteHelper(s, k - 1);
        s.push(top);
    }
    public void printStack(Stack<Integer> st){
        while(!st.isEmpty()){
            System.out.println(st.pop());
        }
    }
public static void main(String[] args){
    Solution sol=new Solution();
    Stack<Integer> st=new Stack<>();
    st.push(50);
    st.push(30);
    st.push(25);
    st.push(20);
    st.push(45);
    sol.deleteMid(st);
    sol.printStack(st);
}
}
