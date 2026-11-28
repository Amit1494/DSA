class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        long minPrice=Long.MAX_VALUE;
        int[] freq=new int[n+1];
        for(int []item:items){
            minPrice = Math.min(minPrice, item[1]);
            freq[item[0]]++;

        }
        int[] gain=new int[n+1];
        for(int i=1;i<=n;i++){
            int count=0;
            for(int j=i;j<=n;j+=i){
                count+=freq[j];
            }
            gain[i]=count-freq[i]+freq[i]-1;
        }
         Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        // 4. Buy useful boosted copies
        long remaining = budget;
        long ans = 0;

        for (int[] item : items) {

            int factor = item[0];
            long price = item[1];

            // Boosted purchase is not beneficial
            if (price >= 2 * minPrice) {
                break;
            }

            if (gain[factor] <= 0) {
                continue;
            }

            long take = Math.min(
                gain[factor],
                remaining / price
            );

            ans += 2 * take;
            remaining -= take * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}