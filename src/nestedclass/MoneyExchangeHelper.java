package nestedclass;

public class MoneyExchangeHelper {
    static int exchangeRate = 4016;
    static class KhrToUsd{
        public static double convert(double khrAmount) {
            return khrAmount / exchangeRate;
        }
    }
    static class UsdToKhr{
        public static double convert(double usdAmount) {
            return usdAmount * exchangeRate;
        }
    }
}
