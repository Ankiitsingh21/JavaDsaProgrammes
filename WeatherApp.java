import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONArray;
import org.json.JSONObject;

public class WeatherApp {
    private static final String API_KEY = "JSON-java-master";
    private static final String API_URL = "http://api.openweathermap.org/data/2.5/weather?q=";

    public static void main(String[] args) {
        try {
            String city = "New York"; // Replace with the desired city
            String apiUrl = API_URL + city + "&appid=" + API_KEY;

            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();

            if (responseCode == 200) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                JSONObject data = new JSONObject(response.toString());
                JSONObject main = data.getJSONObject("main");
                JSONArray weatherArray = data.getJSONArray("weather");
                JSONObject weather = weatherArray.getJSONObject(0);
                String cityName = data.getString("name");
                String description = weather.getString("description");
                double temperature = main.getDouble("temp");
                double humidity = main.getDouble("humidity");

                // Temperature is in Kelvin, so convert it to Celsius
                double temperatureCelsius = temperature - 273.15;

                System.out.println("City: " + cityName);
                System.out.println("Description: " + description);
                System.out.println("Temperature: " + temperatureCelsius + "°C");
                System.out.println("Humidity: " + humidity + "%");
            } else {
                System.out.println("Error: Unable to fetch weather data. Response Code: " + responseCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
