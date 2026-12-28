
class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;

        long sumMax = 0;
        long sumMin = 0;

        // Calculate contribution of every element as maximum
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top != -1 &&
                   (i == n || arr[stack[top]] < arr[i])) {

                int mid = stack[top--];

                int left = (top == -1) ? -1 : stack[top];
                int right = i;

                long leftCount = mid - left;
                long rightCount = right - mid;

                sumMax += (long) arr[mid] *
                          leftCount * rightCount;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        // Calculate contribution of every element as minimum
        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top != -1 &&
                   (i == n || arr[stack[top]] > arr[i])) {

                int mid = stack[top--];

                int left = (top == -1) ? -1 : stack[top];
                int right = i;

                long leftCount = mid - left;
                long rightCount = right - mid;

                sumMin += (long) arr[mid] *
                          leftCount * rightCount;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return (int)(sumMax - sumMin);
    }
}
