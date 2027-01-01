class Solution {
    public List<Integer> majorityElement(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;
       ArrayList<Integer> arr = new ArrayList<>();

        int count = 1;

        for (int i = 1; i <= n; i++) {

            if (i < n && nums[i] == nums[i-1]) {
                count++;
            }
            else {
                if (count > n/3) {
                    arr.add(nums[i-1]);
                }

                count = 1;
            }
        }

        return arr;
    }
}