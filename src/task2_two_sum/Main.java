package task2_two_sum;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 6, 7};
        int target = 11;
        String result = findTwoSum(nums, target);
        System.out.println(result);

    }
    public static String findTwoSum(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            int complement = target - num;
            if (seen.contains(complement)) {
                return complement + " + " + num + " = " + target;
            }
            seen.add(num);
        }
        return "No solution found";
    }
}
