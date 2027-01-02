public class Main{
    public static void main(String[]args){
        int n = 10;
        iteration(n);
    }
    static void iteration(int n){
        if(n == 0){
            return;
        }
        iteration(n - 1);
        System.out.println(n);
    }
}
