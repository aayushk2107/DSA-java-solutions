class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> s1 = new Stack<>();
        int pop = 0;
        for(int i = 0; i < num.length(); i++){
            if(!s1.isEmpty() && s1.peek() > num.charAt(i)){
                while(!s1.isEmpty() && pop < k && s1.peek() > num.charAt(i)){
                    s1.pop();
                    pop++;
                }
                if(pop > k){
                    break;
                }
            }
            s1.push(num.charAt(i));
        }
        if(pop < k){
            while(pop < k){
                s1.pop();
                pop++;
            }
        }

        StringBuilder ans = new StringBuilder();
        while(!s1.isEmpty()){
            ans.append(s1.pop());
        }
        ans.reverse();

        int z = 0;
        if(z < ans.length() && ans.charAt(0) == '0'){
            while(z < ans.length() && ans.charAt(z) == '0'){
                z++;
            }
        }

        if(z == ans.length()){
            return "0";
        }

        StringBuilder an = new StringBuilder();
        while(z < ans.length()){
            an.append(ans.charAt(z));
            z++;
        }

        return an.toString();
    }
}