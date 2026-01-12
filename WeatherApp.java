import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import org.json.JSONObject;

public class WeatherApp {

    public static void main(String[] args) {

        // Step 1: Take city input from user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter city name: ");
        String city = scanner.nextLine();

        // Step 2: API key & URL
        String apiKey = "7a3c69e7ee5787cd1bbb4237cf81e4f0";
        String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        try {
            // Step 3: Create URL object
            URL url = new URL(apiUrl);

            // Step 4: Open connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // Step 5: Read API response
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            // Step 6: Parse JSON response
            JSONObject jsonObject = new JSONObject(response.toString());

            String cityName = jsonObject.getString("name");
            double temperature = jsonObject.getJSONObject("main").getDouble("temp");
            int humidity = jsonObject.getJSONObject("main").getInt("humidity");
            String weather = jsonObject.getJSONArray("weather")
                    .getJSONObject(0).getString("description");
            double windSpeed = jsonObject.getJSONObject("wind").getDouble("speed");

            // Step 7: Display weather details
            System.out.println("\nWeather Details:");
            System.out.println("City: " + cityName);
            System.out.println("Temperature: " + temperature + " °C");
            System.out.println("Humidity: " + humidity + "%");
            System.out.println("Weather Condition: " + weather);
            System.out.println("Wind Speed: " + windSpeed + " m/s");

        } catch (Exception e) {
            System.out.println("Error fetching weather data. Please check city name or internet connection.");
        }

        scanner.close();
    }
}