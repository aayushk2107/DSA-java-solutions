CF Question 1473B - String LCM


import java.util.*;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        LCM(sc , n);
    }
    static void LCM(Scanner sc , int n){
        for(int z = 0; z < n; z++){
            String s = sc.next();
            String t = sc.next();
            int holdS = s.length();
            int holdT = t.length();
            int sLength = holdS;
            int tLength = holdT;
            while(!(sLength == tLength)){
                if(sLength > tLength){
                    tLength += holdT;
                }
                else if(tLength > sLength){
                    sLength += holdS;
                }
            }
            StringBuilder ansS = new StringBuilder();
            StringBuilder ansT = new StringBuilder();
            int sizeS = sLength / holdS;
            int sizeT = tLength / holdT;
            ansS.append(s);
            ansT.append(t);
            if(sizeS > 1){
                for(int i = 1; i < sizeS; i++){
                    ansS.append(s);
                }
            }
            if(sizeT > 1){
                for(int i = 1; i < sizeT; i++){
                    ansT.append(t);
                }
            }
            String final1 = new String(ansS);
            String final2 = new String(ansT);
            if(final1.equals(final2)){
                System.out.println(final1);
                continue;
            }
            System.out.println(-1);
        }
    }
}