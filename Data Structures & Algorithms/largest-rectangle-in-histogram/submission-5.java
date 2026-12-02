class Solution {
    public int largestRectangleArea(int[] heights) {
        int max = 0, popArea = 0;
        Stack<int[]> stack = new Stack<>();

        for (int i = 0; i < heights.length; i++) {
            int lastIdx = i;
            while (!stack.isEmpty() && stack.peek()[0] > heights[i]) {
                int[] pair = stack.pop();
                int area = Math.max(pair[0], pair[0] * (i - pair[1]));
                popArea = Math.max(popArea, area);
                lastIdx = pair[1];
            }
            stack.push(new int[] {heights[i], lastIdx});
        }

        while (!stack.isEmpty()) {
            int[] pair = stack.pop();
            int area = Math.max(pair[0], pair[0] * (heights.length - pair[1]));
            max = Math.max(max, area);
        }

        return Math.max(max, popArea);
    }
}
