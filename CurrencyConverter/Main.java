
public class Main {

    public static void main(String[] args) {

        CurrencyView CurrencyView = new CurrencyView();
        CurrencyModel CurrencyModel = new CurrencyModel();

        new CurrencyController(CurrencyView, CurrencyModel);
    }
}
