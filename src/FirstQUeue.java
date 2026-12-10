import java.util.*;

class FirstQUeue{

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println(queue.peek()); // 10

        queue.poll();

        System.out.println(queue.peek()); // 20
    }

}