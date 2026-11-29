package src.com.deloitte;

public class SlidingWindow {
    public static void main(String args[]){
        int size = 3;
        int[] array = {2,3,1,6,4,24,45};
        int sum = 0;
        int maxSum =0;
        for(int i=0;i<size;i++){
            sum = sum + array[i];
        }
        System.out.println("First sum "+sum);

        for(int i=size;i<array.length;i++){
            sum = sum -array[i-size]+array[i];
            System.out.println(" window sum "+sum);
            maxSum = Math.max(sum,maxSum);

        }
        System.out.println(" maxSum sum "+maxSum);
/*
1. Find maximum sum of a subarray of size K.
2. Find minimum sum of a subarray of size K.
3. Find maximum average of a subarray of size K.
4. Find first negative number in every window of size K.
5. Find maximum element in every sliding window.
6. Find the longest substring without repeating characters (variable-size sliding window).
Important interview concept: Sliding Window has two major types:
- Fixed-size window: Window size remains constant (K).
- Variable-size window: Window expands or shrinks based on a condition.
 */

    }
}
