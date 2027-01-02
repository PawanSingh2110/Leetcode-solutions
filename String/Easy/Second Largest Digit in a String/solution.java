class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        boolean[] seen = new boolean[10];
        char[] arr = s.toCharArray();
        PriorityQueue<Integer> queue = new PriorityQueue<>((a, b) -> b - a);

      for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                if (!seen[digit]) {
                    seen[digit] = true;
                    queue.add(digit);
                }
            }
        }

        if (queue.size() < 2) {
            return -1;
        }
        queue.poll();

        return queue.poll();

    }
}