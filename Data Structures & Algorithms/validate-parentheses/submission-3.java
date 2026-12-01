class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        // [(])
        // ]
        for (int i=0; i<s.length(); i++) {
            char c = s.charAt(i);
            if (stack.isEmpty()) {
                stack.push(c);
                continue;
            }
            if ((c == '(') || (c == '{') || (c == '[')) {
                stack.push(c);
            } else {
                if (c == ')') {
                    if (stack.pop() != '(') {
                        return false;
                    }
                }
                if (c == '}') {
                    if (stack.pop() != '{') {
                        return false;
                    }
                }
                if (c == ']') {
                    if (stack.pop() != '[') {
                        return false;
                    }
                }
            }
        }
        return stack.isEmpty();
    }
}
