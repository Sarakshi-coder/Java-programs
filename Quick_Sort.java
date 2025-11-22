public class Quick_Sort {
    public static int partition(int nums[], int low, int high) {
        int pivot = nums[high];
        int index = low - 1;
        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                index++;
                int temp = nums[index];
                nums[index] = nums[j];
                nums[j] = temp;
            }
        }
        index++;
        int temp = nums[index];
        nums[index] = nums[high];
        nums[high] = temp;
        return index;
    }

    public static void quick_sort(int nums[], int low, int high) {
        if (low < high) {
            int pivot_index = partition(nums, low, high);
            quick_sort(nums, low, pivot_index - 1);
            quick_sort(nums, pivot_index + 1, high);
        }
    }
    public static void main(String[] args) {
        int nums[] = { 5, 3, 8, 4, 2 };
        int n = nums.length;
        quick_sort(nums, 0, n - 1);
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
