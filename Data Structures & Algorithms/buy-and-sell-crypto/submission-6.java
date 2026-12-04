class Solution {
    public int maxProfit(int[] prices) {
        /*
            Tracking a few things..
            Max Profit after each buy/sell pairing.
            Have to buy!
            If there is no profit than max profit is zero
            Assuming this means if all negatives than return 0;
            sliding window is my first assumption.
            One left point (buy) One Right point (sell)
            We need to Understand the case for time to buy or   
            sell.
            While Loop...
            ex. [10, 1, 5, 6, 7, 1]
            left point 10 right point 1 is 10 < 1 ? No. So move
            right++.. we could make it to the end and no point 
            would be greater so left++ right == left + 1;
            As we move we'd eventually find 1 < 5 so 1-5 - 
            Math.max(currMax, 4) Continue this till we make it to 
            the end....
            This would work but it would take quite a long time..
            
        */
        int currMax = 0; // could be negative num
        int left = 0; int right = 1;

        if (prices.length == 1) return 0; // Contraint lowest  
        // length 1 so no profit.

        while (left < prices.length - 1) {
            if (right > prices.length - 1) {
                left++;
                right = left + 1;
            } else {
                if (prices[left] < prices[right]) {
                    currMax = Math.max(currMax, prices[right] - prices[left]);
                    System.out.println(prices[right] + " - " + prices[left]);
                    System.out.println(prices[right] - prices[left]);
                    right++;
                } else {
                    currMax = Math.max(currMax, prices[right] - prices[left]);
                    System.out.println(prices[right] + " - " + prices[left]);
                    System.out.println(prices[right] - prices[left]);
                    right++;
                }
            }
            System.out.println("right index: " + right);
            System.out.println("currMax: " + currMax);
        }
        return currMax;
    }
}
