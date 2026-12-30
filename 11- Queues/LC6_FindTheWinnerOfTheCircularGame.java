
class Solution {
    public int findTheWinner(int n, int k) {
        Queue<int []> q1 = new LinkedList<>();
        for(int i = 0; i < n; i++){
            q1.offer(new int[]{i , i + 1});
        }
        int cycle = 0;
        while(!(cycle == n - 1)){
            int count = k;
            while(count > 0){
                int [] element = q1.poll();
                int index = element[0];
                int value = element[1];
                if(count != 0){
                    count--;
                    if(count == 0){
                        break;
                    }
                    q1.offer(element);
                }
            }
            cycle++;
        }
        int answer = 0;
        while(!q1.isEmpty()){
            int [] element = q1.poll();
            if(element[1] != -1){
                answer = element[1];
                break;
            }
        }
        return answer;
    }
}