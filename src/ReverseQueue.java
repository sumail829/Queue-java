import java.util.*;
//10,20,30,40
class ReverseQueue{
    static void queue(int[] arr){

        Queue <Integer> queue=new LinkedList<>();
        Stack <Integer> stack=new Stack<>();

        for(int i=0;i<arr.length;i++){
            queue.offer(arr[i]);
        }
        System.out.println(queue);
        while (!queue.isEmpty()){
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()){
            queue.offer(stack.pop());
        }


        System.out.print(queue);
    }

    public static void main(String[] args){
        int arr[]={10,20,30,40,50};
        queue(arr);
    }
}