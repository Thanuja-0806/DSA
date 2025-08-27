public class rotate_array {
    /*public static void main(String[] args){
        HashMap <String,Integer> obj=new HashMap<>();
        String [] arr={"a","b","c","a","b","a"};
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
        HashMap <String,Integer> obj=new HashMap<>();
        String [] arr={"a","b","c","a","b","a"};
        for(int i=0;i<arr.length;i++){
            String n=arr[i];
            obj.put(n,obj.getOrDefault(n,0)+1);
}
