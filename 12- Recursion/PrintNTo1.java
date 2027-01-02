public class Main{
    public static void main(String[]args){
        int a = 10;
        recursion(a);
    }
    static void recursion(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        recursion(n - 1);
    }
}