public class CeilFinder {

    static int findCeil(int[] arr, int target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] >= target) right = mid;
            else left = mid + 1;
        }
        return (left == arr.length) ? -1 : arr[left];
    }

    public static void main(String[] args) {
        System.out.println(findCeil(new int[]{1, 2, 4, 6, 6, 8}, 5));
        System.out.println(findCeil(new int[]{1, 2, 4, 6, 6, 8}, 9)); 
}
}
