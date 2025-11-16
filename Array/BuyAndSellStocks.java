public class BuyAndSellStocks {

    public static int buyAndSellStocks(int prices[]) {
        int buyPrice = Integer.MAX_VALUE;//+infinty
        int maxProfit =0;

        for(int i=0; i<prices.length; i++) {
            if(buyPrice < prices[i]) { //Profit
                int profit = prices[i] - buyPrice; // today's profit
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }

    public static void main(String args[]){
        int prices[] = {7,  1, 5, 3, 6, 4}; // maxprofit hobe jokhon buy =1 & sell=6 e
        System.out.println(buyAndSellStocks(prices));
    }
}
