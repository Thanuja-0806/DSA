import java.util.*;
class BinarySearch{
   /*  static int binarysearch(int[] arr,int key){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            //if satrt + end values exceed the range we can use the formula start+(end-start)/2
             if(arr[mid]==key){
                return mid;
             }
              else if(key<arr[mid]){
                end=mid-1;
             }
             else if(key>arr[mid]){
                start=mid+1;
             }
        }
        return -1;
    }
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[6];
        System.out.println("enter array elements");
        int key=6;
        for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
        int ans=binarysearch(arr,key);
        System.out.println(ans);
    }*/
    //ceiling of a number......smallest element in the array which is greater than or equal to target.........
    /*static int binarysearch(int[] arr,int key){
        int end=arr.length-1;
        int start=0;
        while(start<=end){
            int mid=start+(end-start)/2;
            //if start + end values exceed the range we can use the formula start+(end-start)/2
             if(arr[mid]==key){
                return mid;
             }
              else if(key<arr[mid]){
                end=mid-1;
             }
             else if(key>arr[mid]){
                start=mid+1;
             }
        }
        return start;
    }
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[6];
        System.out.println("enter array elements");
        int key=6;
        for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
        int ans=binarysearch(arr,key);
        System.out.println(ans);
     }*/
    //binary search in 2D ARRAYS........
   /*  static int[] search(int[][] matrix,int target){
        int r=0;
        int c=matrix.length-1;
        while(r<matrix.length && c>=0){
            if(matrix[r][c]==target)
            return new int[]{r,c};
            if(matrix[r][c]<target){
                r++;
            }
            else {
                c--;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int[][] arr={
            {10,20,30,40},
            {15,25,35,45},
            {28,29,37,49},
            {33,34,38,50}
        };
        System.out.println(Arrays.toString(search(arr, 37)));
    }*/
    public static char binarysearch(char[] arr,char target){
         int l=0;
         int r=arr.length-1;
         while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]>target){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
         }
         return arr[r];
    }
    public static void main(String[] args) {
        char[] arr={'c','e','g','k','y'};
        System.err.println(binarysearch(arr,'d'));
    }
   /*public static int leftmostbs(int[] arr,int target){
         int l=0;
         int r=arr.length-1;
         while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==target){                                         
                r=mid-1;
            }
            else if(arr[mid]>target){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
         }
         return l;
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,4,4,5};
        System.out.println(leftmostbs(arr,2));
    } */
   /*public static int rightmostbs(int[] arr,int target){
         int l=0;
         int r=arr.length-1;
         while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==target){                                         
                l=mid+1;
            }
            else if(arr[mid]>target){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
         }
         return r;
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,4,4,5};
        System.out.println(rightmostbs(arr,4));
    } */
   /* Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas. The guards have gone and will come back in h hours.

Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.

Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.

Return the minimum integer k such that she can eat all the bananas within h hours.*/
/*class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=1000000000;
        while(l<=r){
            int m=l+(r-l)/2;
            if(ispossible(piles,h,m)){
                r=m-1;
            }
            else{
                l=m+1;
            }
        }
        return l;
    }
    public boolean ispossible(int[] piles,int h,int k){
        for(int i=0;i<piles.length;i++){
              int temp=piles[i]/k;
              if(piles[i]%k!=0){
                temp++;
               }
               h-=temp;
               if(h<0){
                return false;
               }
        }
        return true;
    }

}*/
}