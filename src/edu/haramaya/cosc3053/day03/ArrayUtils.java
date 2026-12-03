
package edu.haramaya.cosc3053.day03;

import java.util.Arrays;

public class ArrayUtils {

    // TODO 3.1: Find minimum
    public static int findMin(int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }

    // TODO 3.2: Find maximum
    public static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    // TODO 3.3: Reverse array
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    // TODO 3.4: Binary search
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 89, 33, 67, 21};

        System.out.println("Original: " + Arrays.toString(data));
        System.out.println("Min: " + findMin(data) + " | Max: " + findMax(data));

        reverse(data);
        System.out.println("Reversed: " + Arrays.toString(data));

        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));

        System.out.println("Binary Search (33): Index " + binarySearch(data, 33));
    }
}
