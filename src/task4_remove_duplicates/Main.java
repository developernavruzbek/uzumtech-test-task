package task4_remove_duplicates;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3, 3, 3};

        int[] result = deleteDuplicates(nums);

        for (int num : result) {
            if (num != 0) {
                System.out.print(num + " ");
            }
        }
    }

    public static int[] deleteDuplicates(int[] nums) {
        int[] unique = new int[nums.length];
        int index = 0;

        for (int i = 0; i < nums.length; i++) {
            boolean exists = false;
            for (int j = 0; j < index; j++) {
                if (unique[j] == nums[i]) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                unique[index] = nums[i];
                index++;
            }
        }

        return unique;
    }
}

