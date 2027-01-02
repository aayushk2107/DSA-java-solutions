public class Main{
    public static void main(String[]args){
        int n = 5;
        int pr = sum(n);
		System.out.println(pr);
    }
    static int sum(int n){
        if(n == 0){
            return 0;
        }
        int total = n + sum(n - 1);
        return total;
    }
}