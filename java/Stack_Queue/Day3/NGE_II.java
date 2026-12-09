package Stack_Queue.Day3;
import java.util.*;

public class NGE_II {
    public static List<Integer> findNGE_II(int[] arr) {
        int n = arr.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 2 * n - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= arr[i % n]) st.pop();

            if (i < n) {
                nge[i] = st.isEmpty() ? -1 : st.peek();
            }

            st.push(arr[i % n]);
        }

        List<Integer> res = new ArrayList<>();
        for (int num : nge) {
            res.add(num);
        }
        return res;
    }

    


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of arr: ");

        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        List<Integer> ans = findNGE_II(arr);
        System.out.print("ans:- " + ans);

        sc.close();
    }
}
