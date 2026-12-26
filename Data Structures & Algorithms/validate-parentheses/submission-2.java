class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 == 1) {
            return false;
        }

        Stack<Character> symbols = new Stack<>();

        for (char l : s.toCharArray()) {
            // 1. Only push opening brackets
            if (l == '(' || l == '{' || l == '[') {
                symbols.push(l);
            } 
            // 2. For closing brackets, check the top of the stack
            else {
                if (symbols.isEmpty()) {
                    return false;
                }
                char top = symbols.pop();
                if ((l == ')' && top != '(') ||
                    (l == '}' && top != '{') ||
                    (l == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // 3. Valid only if every opener was matched and popped
        return symbols.isEmpty();
    }
}
