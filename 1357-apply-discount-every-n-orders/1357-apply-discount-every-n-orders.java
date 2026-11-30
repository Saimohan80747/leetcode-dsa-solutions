class Cashier {
    int cus=0,n;
    double dis;
    int[] price=new int[201];
    public Cashier(int n, int discount, int[] products, int[] prices) {
        for(int i=0;i<products.length;i++) price[products[i]]=prices[i];
        dis=(double)discount;
        this.n=n;
    }
    
    public double getBill(int[] product, int[] amount) {
        cus++;
        double t_bill=0;
        for(int i=0;i<product.length;i++){
            t_bill+=amount[i]*price[product[i]];
        }
        if(cus%n==0) t_bill*=(100-dis)/100;
        return t_bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */