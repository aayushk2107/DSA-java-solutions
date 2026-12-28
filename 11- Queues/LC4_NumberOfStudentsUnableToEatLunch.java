class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();
        for(int i = 0; i < students.length; i++){
            q1.offer(students[i]);
            q2.offer(sandwiches[i]);
        }
        int size = q1.size() + q1.size() + q2.size() + q2.size();
        while(size >= 0){
            if(q1.peek() == q2.peek()){
                q1.poll();
                q2.poll();
            }
            else{
                int element = q1.poll();
                q1.offer(element);
            }
            size--;
        }
        return q1.size();
    }
}