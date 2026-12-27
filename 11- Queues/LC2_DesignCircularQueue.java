class MyCircularQueue {
    private int[] hello;
    private int front;
    private int rear;
    private int capacity;
    private int count;

    public MyCircularQueue(int k) {
        capacity = k;
        hello = new int[k];
        front = 0;
        rear = -1;
        count = 0;
    }
    
    public boolean enQueue(int value) {
        if(count == capacity){
            return false;
        }
        rear = (rear + 1) % capacity;
        hello[rear] = value;
        count++;
        return true;
    }
    
    public boolean deQueue() {
        if(count == 0){
            return false;
        }
        front = (front + 1) % capacity;
        count--;
        if(count == 0){
            front = 0;
            rear = -1;
        }
        return true;
    }
    
    public int Front() {
        if(count == 0){
            return -1;
        }
        return hello[front];
    }
    
    public int Rear() {
        if(count == 0){
            return -1;
        }
        return hello[rear];
    }
    
    public boolean isEmpty() {
        if(front == 0 && rear == -1){
            return true;
        } 
        return false;
    }
    
    public boolean isFull() {
        return count == capacity;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */