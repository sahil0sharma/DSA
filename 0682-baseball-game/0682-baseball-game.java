class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < operations.length; i++) {

            String ch = operations[i];

            if(ch.equals("C")) {
                st.pop();
            }
            else if(ch.equals("D")) {
                st.push(st.peek() * 2);
            }
            else if(ch.equals("+")) {

                int top = st.pop();
                int second = st.peek();

                st.push(top);
                st.push(top + second);
            }
            else {
                st.push(Integer.parseInt(ch));
            }
        }

        int sum = 0;

        while(!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }
}