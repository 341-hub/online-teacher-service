package com.hncu.onlineteach;

import org.junit.jupiter.api.Test;

public class LettecodeTest {

        @Test
        public void wiggleMaxLength() {
            int[] nums= {1,7,4,9,2,5};
            int[] dp = new int[nums.length-1];

            dp[0] = nums[1]-nums[0];
            int max = 1;
            int temp = 1;
            for(int i = 2; i < nums.length; i++) {
                int curr = nums[i]-nums[i-1];
                dp[i-1]= curr;

                if((curr>0 && dp[i-2]<0 ) || curr < 0 && dp[i-2] > 0) {
                    temp++;
                }else{
                    max = Math.max(max,temp);
                    temp = 0;
                }
            }
            max = Math.max(max,temp);
            System.out.println(max);
        }

}
