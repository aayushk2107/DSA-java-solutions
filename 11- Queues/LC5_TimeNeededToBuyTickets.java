Approach 1 - Without Using Any Data Structure

ONE IMPORTANT LEARNING I GOT FROM THIS PROBLEM IS WHEN YOU ARE HAVING TOO MANY STATES
IN THE PROBLEM THEN TRY TO REMOVE SOME UNNECESSARY ITEMS 


LIKE MY INITIAL IDEA WAS THIS 

First I must run the loop till the length of the array. Second loop exactly for one complete iteration and subtract each element. Check whether there is any element exit from the queue. Check the 0, know whether it is occurring before the kth position or not, reduce the k. Check out the kth element after each cycle 


class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int second = 0;
        while(tickets[k] != 0){
            for(int i = 0; i < tickets.length; i++){
                tickets[i] = tickets[i] - 1;
                if(tickets[k] != 0){
                    second++;
                }
                else{
                    break;
                }
            }
        }
        for(int i = 0; i < tickets.length; i++){
            if(tickets[i] < 0){
                second = second + tickets[i];
            }
        }
        return second + 1;
    }
}


Approach 2 - Used Queue 

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<int []> q1 = new LinkedList<>();
        for(int i = 0; i < tickets.length; i++){
            q1.offer(new int[]{i , tickets[i]});
        }
        int second = 0;
        while(true){
            int [] element = q1.poll();
            int index = element[0];
            int value = element[1];
            if(value <= 0){
                q1.offer(new int[]{index , value});
            }
            else{
                value--;
                second++;
                q1.offer(new int[]{index , value});
            }
            if(index == k && value == 0){
                break;
            }
        }
        return second;
    }
}