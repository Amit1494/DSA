class Cashier {
    Cashier cash;
    int []products;
    int[] prices;
    int discount=0;
     int nn=0;
    int n=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discount=discount;
        this.products=products;
        this.prices=prices;
        this.n=n;
        
        
    }
    public double getBill(int[] product, int[] amount) {
        double bill=0;
        nn++;
        int temp=0;
        for(int i=0;i<product.length;i++){
            for(int j=0;j<products.length;j++){
                if(products[j]==product[i]){
                    temp=amount[i]*prices[j];
                }
            }
            bill+=temp;
        }  
        if(nn==n)
    {   nn=0;
        return bill *= (100.0 - discount) / 100; 
    
    }   
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */