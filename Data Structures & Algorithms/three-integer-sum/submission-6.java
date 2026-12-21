class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            int target = -nums[i];
            int p = i + 1;
            int q = nums.length - 1;
            while (p < q) {
                int sum = nums[p] + nums[q];
                if (target == sum) {
                    list.add(List.of(nums[i], nums[p], nums[q]));
                    p++;
                    q--;
                    while (p < q && q < nums.length - 1 && nums[q] == nums[q + 1]) {
                        q--;
                    }
                    while (p < q && nums[p] == nums[p - 1]) {
                        p++;
                    }
                } else if (target < sum) {
                    q--;
                    while (p < q && q < nums.length - 1 && nums[q] == nums[q + 1]) {
                        q--;
                    }
                } else {
                    p++;
                    while (p < q && nums[p] == nums[p - 1]) {
                        p++;
                    }
                }
            }
        }
        return list;
    }
}
