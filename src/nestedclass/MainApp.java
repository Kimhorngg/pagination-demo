package nestedclass;

public class MainApp {
    public static void main(String[] args) {
//        Outer.Inner objName = new Outer.Inner();
        MoneyExchangeHelper.KhrToUsd khrToUsd = new MoneyExchangeHelper.KhrToUsd();
        MoneyExchangeHelper.UsdToKhr usdToKhr = new MoneyExchangeHelper.UsdToKhr();

        double result = khrToUsd.convert(2_000_000_000);
        System.out.printf("Result: %.2f \n",result ) ;

        double result2 = usdToKhr.convert(500_000);
        System.out.printf("Result: %.2f\n", result2);

        Book book = new Book();
        Book.Author author = book.new Author();
        book.title = "Tum teav";
        author.name= "Preah Botumtheara Som";

        author.showBookInfo();
    }
}

