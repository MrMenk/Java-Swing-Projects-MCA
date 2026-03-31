import java.net.*;
import java.io.*;
import org.json.JSONObject;

public class CurrencyModel {

    public double getRate(String from, String to) {
        try {
            String urlStr = "https://api.exchangerate-api.com/v4/latest/" + from;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject rates = json.getJSONObject("rates");

            return rates.getDouble(to);

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public double convert(double amount, double rate) {
        return amount * rate;
    }
}