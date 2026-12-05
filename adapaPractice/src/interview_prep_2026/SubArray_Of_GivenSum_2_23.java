package interview_prep_2026;

public class SubArray_Of_GivenSum_2_23 {

	public static void main(String[] args) {

		/* sliding window problem */
		int[] nums = { 1, 2, 3, 7, 5 };
		int sum = 12;

		int left = 0;
		int currentsum = 0;

		int maxLenght = 0;
		int start = -1;
		int end = -1;

		for (int right = 0; right < nums.length; right++) {

			currentsum += nums[right];

			while (currentsum > sum) {
				currentsum -= nums[left];
				left++;
			}

			if (currentsum == sum) {

				System.out.println("subArray = "+left+", "+right);
				
				if(right - left + 1 > maxLenght) {
					maxLenght = right - left + 1;
					start = left;
					end = right;
				}
				
			}

		}
		
		System.out.println("MaxSubArray = "+start+", "+end);
		System.out.println("MaxLenght = "+maxLenght);

	}

}
