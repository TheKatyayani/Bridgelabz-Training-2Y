import java.util.Stack;

//import java.util.Scanner;

public class stack {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        stac<Integer> st = new stac<>();

        st.push(20);
        st.push(30);
        st.push(40);

        System.out.println("Peek " + st.peek());
        System.out.println("pop " + st.pop());

    }
}
