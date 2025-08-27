import java.util.HashMap;
class Hashmap{
    /*public static void main(String[] args){
        HashMap <Integer,Integer> obj=new HashMap<>();
        int [] arr={1,2,3,4,1,5};
        for(int i=0;i<arr.length;i++){
            int n=arr[i];
            if(obj.containsKey(n)){
                int prev=obj.get(n);
                obj.put(n,prev+1);
            }
            else{
                obj.put(n,1);
            }
        }
            for(int boom:obj.keySet()){
                System.out.println(boom+"->"+obj.get(boom));
            }
        
    } */
    /*public static void main(String[] args){
        HashMap <String,Integer> obj=new HashMap<>();
        String [] arr={"hello","hii","hii","welcome","hello"};
        for(int i=0;i<arr.length;i++){
            String n=arr[i];
            if(obj.containsKey(n)){
                int prev=obj.get(n);
                obj.put(n,prev+1);
            }
            else{
                obj.put(n,1);
            }
        }
            for(String boom:obj.keySet()){
                System.out.println(boom+"->"+obj.get(boom));
            }
        
    } */
    /*public static void main(String[] args){
        HashMap <Integer,Integer> obj=new HashMap<>();
        int [] arr={1,2,3,4,1,5};
        for(int i=0;i<arr.length;i++){
            int n=arr[i];
           obj.put(n,obj.getOrDefault(n,0)+1);
    }
            for(int boom:obj.keySet()){
                System.out.println(boom+"->"+obj.get(boom));
            }
        
    } */
   //The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
   /*public static int majorityElement(int[] nums) {
    int count = 0;
    int candidate = 0;
    for (int num : nums) {
        if (count == 0) {
            candidate = num;
            }
            count += (num == candidate) ? 1 : -1;   
            }
            return candidate;
            }
            public static void main(String[] args) {
                int[] nums = {2,2,1,1,1,2,2};
                System.out.println(majorityElement(nums));
   */
  public static int majorityElement(int[] nums) {
    HashMap <Integer,Integer> obj=new HashMap<>();
    for(int i=0;i<nums.length;i++){
        int n=nums[i];
        if(obj.containsKey(n)){
            int prev=obj.get(n);
            obj.put(n,prev+1);
        }
        else{
            obj.put(n, 1);
        }
    }
     for(int boom:obj.keySet()){
                System.out.println(boom+"->"+obj.get(boom));
            }
        int ans=-1;
        int ns=nums.length/2;
        for(int hm:obj.keySet()){
            int val=obj.get(hm);
            if(val>ns){
                ans=hm;
                break;
            }
        }
  return ans;
}
  public static void main(String[] args) {
    int[] nums = {2,2,1,1,1,2,2};
    System.out.println(majorityElement(nums));
  }
}