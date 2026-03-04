public class Commission extends Hourly{
    private double totalSales;
    private double commissionRate;

    public Commission(String eName, String eAddress, String ePhone, String socSecNumber, 
        double rate, double commissionRate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
            this.commissionRate = commissionRate;
            totalSales = 0;
    }
    
    public void addSales(double totalSales){
        this.totalSales += totalSales;
    }

    @Override
    public double pay(){
        double basePay = super.pay(); // pay from hourly
        double commissionPay = totalSales * commissionRate;
        totalSales = 0; // reset sales after payment
        return basePay + commissionPay;
    }

    @Override
    public String toString() { 
        String result = super.toString(); 
        result += "\nTotal Sales: " + totalSales; 
        result += "\nCommission Rate: " + commissionRate; 
        return result; 
    }
}
