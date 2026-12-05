class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Stack<Character> stack = new Stack<>();

        for(int i = 0 ; i<n ; i++) {
            if(stack.isEmpty()) {
                stack.push(s.charAt(i));
            }
            else {
                char curr = s.charAt(i);

                char prev = (char)((curr - 'a' - 1 + 26)%26 + 'a');
                char next = (char)((curr - 'a' + 1)%26 + 'a');

                if(stack.peek() == prev || stack.peek() == next) {
                    stack.pop();
                }
                else {
                    stack.push(curr);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!stack.isEmpty()) {
            sb.append(stack.peek());
            stack.pop();
        }

        return sb.reverse().toString();
    }
}