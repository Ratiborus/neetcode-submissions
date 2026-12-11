class Solution {
    public boolean isValid(String s) {
        char[] arr = s.toCharArray();
        Deque<Character> st = new ArrayDeque<>();
        for(char c : arr) {
            switch(c) {
                case ')':
                    if (!st.isEmpty() && st.peek().equals('(')) {
                        st.remove();
                    } else {
                        return false;
                    }
                break;
                case '}':
                    if (!st.isEmpty() && st.peek().equals('{')) {
                        st.remove();
                    } else {
                        return false;
                    }
                break;
                case ']':
                    if (!st.isEmpty() && st.peek().equals('[')) {
                        st.remove();
                    } else {
                        return false;
                    }
                break;
                default:
                    st.push(c);
            }
        }
        return st.isEmpty();
    }
}
