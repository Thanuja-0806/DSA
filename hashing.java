public class hashing {
   
//     public static void main(String[] args) {
//         int[] arr={1,3,4,1,2};
//         int num=1;
//         int[] hash=new int[6];
//         // for(int i=0;i<hash.length;i++){
//         //     hash[i]=0;
//         // }
//         for(int i=0;i<arr.length;i++){
//             hash[arr[i]]+=1;
//         }  
//         System.out.println(hash[num]);
// }
   public static void main(String[] args){
    String s="abcacef";
    char c='a';
    int[] hash=new int[26];
    for(int i=0;i<s.length();i++){
        hash[s.charAt(i)-'a']++; //directky change into integer to find index in hash array
    }
    System.out.println(hash[c-'a']);

   }
}
