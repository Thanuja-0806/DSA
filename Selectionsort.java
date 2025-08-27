import java.util.*;
class Selectionsort{
    public static void main(String[] args){
        int[] arr={23,12,42,65,32,9};
        sort(arr);
        System.out.println(Arrays.toString(arr)); 
    }
    static void sort(int[] arr){
        for(int i=0;i<arr.length;i++){
            //find the maximum item in the remaining array and sawp with correct index
            int last=arr.length-i-1;
            int maxIndex=getMaxIndex(arr,0,last);
        }
    }
    static int getMaxIndex(int[] arr.int start,int end){
        int max=start;
        for(int i=start;i<=end;i++){
            if(arr[max]<arr[i]){
                max=i;
            }
        }
        return max;
    }
}