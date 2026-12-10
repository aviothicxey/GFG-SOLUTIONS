
class SpecialStack {
    class Pair{
    int val;
    int min;
    Pair(int val,int min){
        this.val = val;
        this.min = min;
    }
}
     Stack<Pair> st = new Stack<>();
    public SpecialStack() {
        // Define Stack
       
    }

    public void push(int x) {
        // Add an element to the top of Stack
        if(st.isEmpty()){
            st.push(new Pair(x,x));
        }else{
            int minn = Math.min(x,st.peek().min);
            st.push(new Pair(x,minn));
        }
    }

    public void pop() {
        // Remove the top element from the Stack
        if (!st.isEmpty()) {
                   st.pop();
               }
    }

    public int peek() {
        // Returns top element of the Stack
        if(st.isEmpty())return -1;
        else{
            return st.peek().val;
        }
    }

    boolean isEmpty() {
        // Check if the stack is empty
        return st.isEmpty();
    }

    public int getMin() {
        // Finds minimum element of Stack
        return st.isEmpty() ? -1 : st.peek().min;
    }
}