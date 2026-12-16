class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> li = new ArrayList<>();
        int l = 0;
        int r = 1;

        while (l < nums.length) {
            while (r < nums.length && nums[r] == nums[r-1] + 1) {
                r++;
            }

            if (l == r-1) {
                li.add(String.valueOf(nums[l]));
            } else {
                li.add(nums[l] + "->" + nums[r-1]);
            }

            l = r;
            r = l + 1;
        }

        return li;
    }
}

