package com.usha.java.precticeprogram;
public class MaxSubarrarSum {
	public static int kadane(int[] nums) {
		int maxSoFar=nums[0];
		int currentMax=nums[0];
		for(int i=1;i<nums.length;i++){
			currentMax=Math.max(nums[i],currentMax+nums[i]);
			maxSoFar=Math.max(maxSoFar,currentMax);
		}
		return maxSoFar;
	}
	public static void main(String[] args) {
		int arr[]= {7,-1,-6,4,3,8};
		System.out.println("max subarry sum = "+kadane(arr));
	}
	

}
