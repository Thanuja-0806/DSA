import java.util.Scanner;

class Linearsearch{
    /*public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
        int key=6;
        int result=Linear(arr,key);
        System.out.println(result);
    }
    static int Linear(int[] arr,int key){
        if(arr.length==0)
        return -1;
         
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }*/
   /*  public static void main(String[] args){
        String name="Thanuja";
        char target='u';
        boolean result=Linear(name,target);
        System.out.println(result);
    }
    static boolean Linear(String name,char target){
        if(name.length()==0)
        return false;
         
        for(int i=0;i<name.length();i++){
            if(target==name.charAt(i)){
                return true;
            }
        }
        return false;
    }*/
    /*search for an element within a range(linearsearch)
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
        int key=4;
        int result=Linear(arr,key,1,4);
        System.out.println(result);
    }
    static int Linear(int[] arr,int key,int start,int end){
        if(arr.length==0)
        return -1;
         
        for(int i=start;i<=end;i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }*/
    //Search minimum element in the array
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[6];
        int min=arr[0];
        System.out.println("enter array elements");
        for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i] ;
            }
        }
        System.out.println(min);
    }
}

    

