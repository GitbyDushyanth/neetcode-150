class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        
        for (String token : tokens) {
            if (token.equals("+")) {
                int s = st.pop();
                int f = st.pop();
                st.push(f + s);
            } else if (token.equals("-")) {
                int s = st.pop();
                int f = st.pop();
                st.push(f - s);
            } else if (token.equals("*")) {
                int s = st.pop();
                int f = st.pop();
                st.push(f * s);
            } else if (token.equals("/")) {
                int s = st.pop();
                int f = st.pop();
                st.push(f / s);
            } else {
                st.push(Integer.parseInt(token));
            }
        }
        
        return st.pop();
    }
}
