class palindrome{
    public static void main(String[] args){
        String str="abc";
        int n=str.length();
        boolean palin=true;
        for(int i=0;i<n/2;i++){
            if(str.charAt(i)!=str.charAt(n-i-1))
            {
                palin=false;
                break;
            }
        }
        if(palin){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}