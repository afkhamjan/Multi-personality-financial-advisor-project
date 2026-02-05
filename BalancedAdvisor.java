public class BalancedAdvisor implements Advisor {

    @Override
    public String getAdvice(double amount) {
        return "Balanced Strategy:\n"
                + "- 40% in Stocks\n"
                + "- 30% in Mutual Funds\n"
                + "- 30% in Bonds\n"
                + "Total Amount: " + amount;
    }
}
