import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

/**
 * 移动窗口
 */
public class MaxWindow {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, -1, -3, 5, 6, 2};
        int k = 3;
        System.out.println(Arrays.toString(getMaxWindow(arr, k)));

    }

    /**
     * 移动窗口 取移动窗口最大值
     *
     * @param arr 一个数组
     * @param k   窗口大小
     */
    public static int[] getMaxWindow(int[] arr, int k) {
        //初始化结果集
        int[] numResult = new int[arr.length - k + 1];
        //初始化移动窗口（索引）双端队列
        Deque<Integer> stack = new LinkedList<>();

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            //去掉滑动窗口边界值
            if (!stack.isEmpty() && stack.peekFirst() < i - k + 1) {
                stack.pollFirst();
            }
            //遍历窗口的值和下一个值，去掉不会取的值
            while (!stack.isEmpty() && arr[stack.peekLast()] < arr[i]) {
                stack.pollLast();
            }
            //存入滑动窗口
            stack.offerLast(i);
            //保存结果
            if (i - k + 1 >= 0) {
                numResult[i - k + 1] = arr[stack.peekFirst()];
            }
        }
        return numResult;
    }
}