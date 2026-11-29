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


    }
}
