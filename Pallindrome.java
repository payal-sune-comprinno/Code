public class Pallindrome {
    public static void main(String[] args) {
        
    
    String s="MaM";
    int start=0;
    int end=s.length()-1;
    boolean f=true;
    while(start<=end)
    {
        if(s.charAt(start)!=s.charAt(end))
        {
            f=false;
        }
        start++;
        end--;
    }
    System.out.println(f);
}
}
