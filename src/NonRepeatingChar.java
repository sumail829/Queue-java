import java.util.*;

class FirstNonRepeating {

    static void findFirst(String str) {

        Queue<Character> queue = new LinkedList<>();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char current = str.charAt(i);

            // Update frequency
            map.put(current, map.getOrDefault(current, 0) + 1);

            // Add character to queue
            queue.offer(current);

            // Remove repeating characters from front
            while (!queue.isEmpty() && map.get(queue.peek()) > 1) {
                queue.poll();
            }

            // Print first non-repeating character
            if (queue.isEmpty()) {
                System.out.print("# ");
            } else {
                System.out.print(queue.peek() + " ");
            }
        }
    }

    public static void main(String[] args) {
        findFirst("aabc");
    }
}