package Stack_Queue.Day5;
import java.util.*;

public class Trapping_Water {
    // public static int trpWater(int[] arr) {
    //     int n = arr.length;
    //     if (n == 0) return 0;
        
    //     int[] prefixMax = prefixMax(arr);
    //     int[] suffixMax = suffixMax(arr);

    //     int total = 0;
    //     for (int i = 0; i < n; i++) {
    //         int leftMax = prefixMax[i], rightMax = suffixMax[i];
    //         if (arr[i] < leftMax && arr[i] < rightMax) {
    //             total += Math.min(leftMax, rightMax) - arr[i];
    //         }
    //     }

    //     return total;
    // }

    // public static int[] prefixMax(int[] arr) {
    //     int n = arr.length;
    //     int[] prefix = new int[n];
    //     prefix[0] = arr[0];

    //     for (int i = 1; i < n; i++) {
    //         prefix[i] = Math.max(prefix[i - 1], arr[i]);
    //     }

    //     return prefix;
    // }


    // public static int[] suffixMax(int[] arr) {
    //     int n = arr.length;
    //     int[] suffix = new int[n];
    //     suffix[n - 1] = arr[n - 1];
        
    //     for (int i = n - 2; i >= 0; i--) {
    //         suffix[i] = Math.max(suffix[i + 1], arr[i]);
    //     }

    //     return suffix;
    // }







    // ---------- Optimal Approach -----------
    public static int trpWater(int[] arr) {
        int n = arr.length;

        int lMax = 0;
        int rMax = 0;
        int total = 0;
        int l = 0;
        int r = n - 1;

        while (l < r) {
            if (arr[l] <= arr[r]) {
                if (lMax > arr[l]) {
                    total += lMax - arr[l];
                }
                else {
                    lMax = arr[l];
                }
                l++;
            }

            else {
                if (rMax > arr[r]) {
                    total += rMax - arr[r];
                }
                else {
                    rMax = arr[r];
                }
                r--;
            }
        }
        return total;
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

        int ans = trpWater(arr);
        System.out.print("Trapped Rain Water: " + ans);
        sc.close();
    }
}