public class AggressiveAdvisor implements Advisor {

    @Override
    public String getAdvice(double amount) {
        return "Aggressive Strategy:\n"
                + "- 70% in Stocks\n"
                + "- 20% in Crypto\n"
                + "- 10% in High-risk Funds\n"
                + "Total Amount: " + amount;
    }
}
