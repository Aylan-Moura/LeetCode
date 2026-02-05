package Twosum;

import java.util.Arrays;


class Solution {
    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] numbers = {2,7,11,15};
        int target = 9;

        int[] result = solution.twoSum(numbers, target);

        System.out.println(Arrays.toString(result));
    }

    public int[] twoSum(int[] numbers, int target) {

        int i = 0;
        int j = numbers.length - 1;

        while (i < j) {
            int sum = numbers[i] + numbers[j];

            if (sum == target) {
                return new int[]{i + 1, j + 1};
            }

            if (sum > target) {
                j--;
            } else {
                i++;
            }
        }

        return new int[]{};
    }
}

