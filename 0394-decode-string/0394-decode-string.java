class Solution {
    public String decodeString(String s) {
        
        Stack<String> stringStack = new Stack<>();
        Stack<Integer> numStack = new Stack<>();

        int num = 0;
        StringBuilder curr = new StringBuilder();

        for(int i = 0; i < s.length(); i++){

            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                num = num * 10 + (ch - '0');
            }else if(ch == '['){
                numStack.push(num);
                stringStack.push(curr.toString());

                num = 0;
                curr = new StringBuilder();
            }else if(ch == ']'){
                int limit = numStack.pop();
                StringBuilder temp = new StringBuilder();

                for(int j = 0; j < limit; j++){
                    temp.append(curr);
                }
                curr = new StringBuilder(stringStack.pop());
                curr.append(temp);
                
            }else {
                curr.append(ch);
            }
        }

        return curr.toString();
    }
}