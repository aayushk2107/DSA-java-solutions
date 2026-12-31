class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();
        for(int i = 0; i < senate.length(); i++){
            char ch = senate.charAt(i);
            if(ch == 'R'){
                radiant.offer(i);
            }
            else if(ch == 'D'){
                dire.offer(i);
            }
        }
        int n = senate.length();
        while(!radiant.isEmpty() && !dire.isEmpty()){
            int radIndex = radiant.poll();
            int dirIndex = dire.poll();
            if(dirIndex < radIndex){
                dire.offer(dirIndex + n);
            }
            else if(radIndex < dirIndex){
                radiant.offer(radIndex + n);
            }
        }
        if(radiant.size() >= 1){
            return "Radiant";
        }
        return "Dire";
    }
}