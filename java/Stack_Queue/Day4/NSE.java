package Stack_Queue.Day4;
import java.util.*;

public class NSE {
    public static List<Integer> findNSE(int[] arr) {
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && st.peek() >= arr[i]) st.pop();
            nse[i] = st.isEmpty() ? -1 : st.peek();

            st.push(arr[i]);
        }

        List<Integer> res = new ArrayList<>();
        for (int num : nse) {
            res.add(num);
        }

        return res;

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of arr: ");

        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        List<Integer> ans = findNSE(arr);
        System.out.println("ans:- " + ans);

        sc.close();
    }
}