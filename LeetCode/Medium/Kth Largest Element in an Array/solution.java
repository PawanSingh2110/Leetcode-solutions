class Solution {
    public int findKthLargest(int[] arr, int k) {

      PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)-> b-a);
         
        for(int num : arr){
            queue.add(num);
        }



        while(k > 1){
            queue.poll();
            k--;
        }

        return queue.peek();
    }
}