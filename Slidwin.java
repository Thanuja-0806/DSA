import java.util.*;
import java.util.ArrayList;


class  Slidwin{
//    public static void main(String[] args) {
//     int[] arr={9,4,1,7};
//     int n=arr.length;
//     for(int i=0;i<n;i++){
//         for(int j=i;j<n;j++){
//             for(int k=i;k<=j;k++){
//                 System.out.print(arr[k]+" ");
//             }
//             System.out.println();
//         }
//     }
//    }
  /*public static void main(String[] args) {
    String str="thanuja";
    int n=str.length();
    ArrayList<String> arr=new ArrayList<>();
    for(int i=0;i<n;i++){
        for(int j=i;j<n;j++){
           String temp=str.substring(i, j+1);
           arr.add(temp);
        }
    }
    System.out.println(arr);
  }*/
  //Highest sum of subarray of length 3(o(n^3))
  /*public static void main(String[] args) {
    int[] arr={5,9,1,8,7};
    int sl=3;
    int ans=0;
    for(int i=0;i<arr.length-sl+1;i++){
        int j=i+sl-1;
        int temp=0;
        for(int k=i;k<=j;k++){
            temp+=arr[k];
        }
        ans=Math.max(ans,temp);
    }
    System.out.println(ans);
  }*/
  //solving in o(n) complexity
 /*  public static void main(String[] args) {
    int[] arr={2,3,4,5,6};
    int n=arr.length;
    int l=0;
    int temp=0;
    int ans=0;
    for(int r=0;r<n;r++){
        temp+=arr[r];
        if(r-l==3){
            temp-=arr[l];
            l++;
        }
        if(r-l+1==3){
            ans=Math.max(ans,temp);
            //System.out.println(temp);
        }
   // System.out.println(temp);
    }
    System.out.println(ans);
  }*/
  /*public static void main(String[] args) {
    HashMap <Character,Integer> hm=new HashMap<>();
    String s="abccde";
    int n=s.length();
    int k=3;
    int l=0;
    int r=0;
    int ans=0;
    for(r=0;r<n;r++){
        char ch=s.charAt(r);
        hm.put(ch,hm.getOrDefault(ch,0)+1);
    if(r-l==k){
        char tch=s.charAt(l);
        hm.put(tch,hm.get(tch)-1);
        if(hm.get(tch)==0){
            hm.remove(tch);
        }
        l++;
    }
    if(hm.size()==k){
        ans++;
    }
}
    System.out.println(ans);
  }*/
 /*  public static void main(String[] args) {
   String a="abs";
   int temp=0,ans=0;
   for(int i=0;i<a.length();i++){
    int str=a.charAt(i);
    int asci=str;
    temp+=asci;
   }
   System.out.println(temp);
  }*/
  /*public static void main(String[] args) {
    int[] nums ={9,4,1,7};
    int n=nums.length;
    int sl=2;
    int ans=0;  
    for(int i=0;i<n-sl+1;i++){
        int j=i+sl-1;
        for(int k=i;k<=j;k++){
            System.out.println(nums[k]);
    }
    //System.out.println();
  }
}*/
public static void main(String[] args) {
    int[] nums = {1,2,3,1,4};
    int th=7;
    int ans=0;
    int sl=3;
    int n=nums.length;
    int suba=0;
    for(int i=0;i<n-sl+1;i++){
        int j=i+sl-1;
        int temp=0;
        for(int k=i;k<=j;k++){
            //System.out.println(i+" "+j);
            //System.out.println(nums[k]);
            temp+=nums[k];
    }
    ans=Math.max(ans,temp);
    if(ans>th){
      suba++;
    }
    }
    System.out.println(suba);
}
/*public static void main(String[] args) {
    int[] arr={1,2,3,1,4};
    int n=arr.length;
    int l=0;
    int temp=0;
    int ans=0;
    int th=7;
    for(int r=0;r<n;r++){
        temp+=arr[r];
        if(r-l==3){
            temp-=arr[l];
            l++;
        }
        if(r-l+1==3){
            if(temp>th){
                ans++;
            }
        }
   // System.out.println(temp);
    }
    System.out.println(ans);
  }*/
}
