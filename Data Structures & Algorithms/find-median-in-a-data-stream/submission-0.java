class MedianFinder {

    List<Integer> nums;
    public MedianFinder() {
        nums = new ArrayList<>();
    }
    
    public void addNum(int num) {
        nums.add(num);
    }
    
    public double findMedian() {
        Collections.sort(nums);
        int n = nums.size();
        int mid = n / 2;

        if (n % 2 == 0){
            return (double) (nums.get(mid) + nums.get(mid - 1)) / 2;
        } else {
            return nums.get(mid);
        }
    }
}
