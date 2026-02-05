public class ConservativeAdvisor implements Advisor {

    @Override
    public String getAdvice(double amount) {
        return "Conservative Strategy:\n"
                + "- Invest 70% in Fixed Deposits\n"
                + "- 20% in Bonds\n"
                + "- 10% in Blue-chip Stocks\n"
                + "Total Amount: " + amount;
    }
}
