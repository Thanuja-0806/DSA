import java.util.*;
class RemoveEle{
  /* public static void main(String[] args){
        int[] nums={1,2,2,3,4,2};
        int k=0,val=2;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;
            }
        }
        System.out.println(k);
        System.out.println(Arrays.toString(nums));
    } */

    //MAJORITY ELEMENT IN THE ARRAY(N/2).........................
   /*  static int majEle(int[] nums){
      for(int i=0;i<nums.length;i++){
            int count=0;
            int MajEle=nums[i];
            for(int j=0;j<nums.length;j++){
                if(MajEle==nums[j]){
                    count++;
                }
            }
            if(count>nums.length/2){
               return MajEle; 
            }
         }
         return -1;
    }*/
    static int majElemSorting(int[] nums){
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
    public static void main(String[] args) {
        int[] nums={1,2,2,3,4,2,2};
        //int result=majEle(nums);
        /*if(result!=-1){
            System.out.println(result);
        }
        else{
            System.out.println("no majority element exists");
        }*/
        int result1=majElemSorting(nums);
        System.out.println(result1);
        
}
}
//