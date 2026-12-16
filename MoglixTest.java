package moglix;

import java.util.Stack;

public class MoglixTest {

	public static int validParentheses(String s) {

        Stack<Integer> st = new Stack<>();

        st.push(-1);

        int mLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {

                st.push(i);

            } else {

                st.pop();

                if (st.isEmpty()) {

                    st.push(i);

                } else {

                    int length = i - st.peek();

                    mLength = Math.max(mLength, length);
                }
            }
        }

        return mLength;
    }

    public static void main(String[] args) {

        String str = ")()())";

        System.out.println(validParentheses(str));
    }
}
