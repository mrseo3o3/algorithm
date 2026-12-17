package com.daxxjustin.algorithm.leetcode.easy.two_sum;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    static void main() {

        int[] nums = new int[] {2, 7, 11, 15};
        int target = 13;

        twoSum(nums, target);
        System.out.println(Arrays.toString(twoSum(nums, target)));
    }
    static

    int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length - 1; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                int currentNum = nums[i];
                int nextNum = nums[j];

                int sum = currentNum + nextNum;

                // 목표값과 더한 값이 일치하면 바로 반환
                if (sum == target) {
                    return new int[]{i, j};
                }
            }
        }

        throw new IllegalArgumentException("No value");
    }
}
