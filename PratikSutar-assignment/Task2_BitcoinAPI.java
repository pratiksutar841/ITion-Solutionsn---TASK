// Task2_BitcoinAPI.java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Task2_BitcoinAPI {

    /**
     * Main approach:
     * 1. Make an HTTP GET request to the CoinGecko API URL using HttpURLConnection.
     * 2. Read the response using BufferedReader and accumulate it into a JSON string.
     * 3. Parse the JSON string manually (to avoid adding external dependencies like Jackson/Gson) 
     *    to extract the numerical INR rate. We locate the "inr": key and parse the subsequent digits.
     * 4. Convert the extracted double value to a long (or round it).
     * 5. Convert the extracted numerical value to its equivalent words in the Indian Numbering System 
     *    using a recursive helper function that handles Crores, Lakhs, Thousands, etc.
     */
    public static void main(String[] args) {
        try {
            System.out.println("Task 2: Bitcoin Rate to Words");
            // API URL
            String urlStr = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur";
            URL url = new URL(urlStr);
            
            // Open Connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");
            
            // Adding a standard User-Agent header, some APIs block missing UAs
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            int responseCode = connection.getResponseCode();
            if (responseCode == 200) { // Success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                String jsonResponse = response.toString();
                System.out.println("API Response: " + jsonResponse);

                // Parse JSON manually: e.g. {"bitcoin":{"usd":xyz,"inr":abc,"eur":def}}
                // Searching for the key "inr":
                String inrKey = "\"inr\":";
                int inrIndex = jsonResponse.indexOf(inrKey);
                
                if (inrIndex != -1) {
                    int startIndex = inrIndex + inrKey.length();
                    int endIndex = startIndex;
                    // Read characters until we hit a comma, a closing brace, or non-numeric/non-dot character
                    while (endIndex < jsonResponse.length() && 
                           (Character.isDigit(jsonResponse.charAt(endIndex)) || jsonResponse.charAt(endIndex) == '.')) {
                        endIndex++;
                    }
                    
                    String inrRateStr = jsonResponse.substring(startIndex, endIndex);
                    double inrRateDouble = Double.parseDouble(inrRateStr);
                    long finalInrRate = (long) Math.floor(inrRateDouble);
                    System.out.println("Bitcoin rate in INR (numeric): " + finalInrRate);

                    String rateInWords = convertToIndianCurrencyWords(finalInrRate);
                    System.out.println("Bitcoin rate in Words: " + rateInWords);
                    System.out.println();
                } else {
                    System.out.println("INR rate not found in the response.\n");
                }
            } else {
                System.out.println("HTTP Request Failed with error code: " + responseCode + "\n");
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static final String[] units = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
        "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] tens = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    /**
     * Converts a number to words in the Indian numbering system.
     */
    public static String convertToIndianCurrencyWords(long number) {
        if (number == 0) return "Zero";

        if (number < 0) {
            return "Minus " + convertToIndianCurrencyWords(Math.abs(number));
        }

        String words = "";

        // Crores (1 Crore = 100 Lakhs = 10,000,000)
        if ((number / 10000000) > 0) {
            words += convertToIndianCurrencyWords(number / 10000000) + " Crore ";
            number %= 10000000;
        }

        // Lakhs (1 Lakh = 100,000)
        if ((number / 100000) > 0) {
            words += convertToIndianCurrencyWords(number / 100000) + " Lakh ";
            number %= 100000;
        }

        // Thousands
        if ((number / 1000) > 0) {
            words += convertToIndianCurrencyWords(number / 1000) + " Thousand ";
            number %= 1000;
        }

        // Hundreds
        if ((number / 100) > 0) {
            words += convertToIndianCurrencyWords(number / 100) + " Hundred ";
            number %= 100;
        }

        // Tens and Units
        if (number > 0) {
            if (!words.isEmpty()) {
                words += "and ";
            }
            if (number < 20) {
                words += units[(int) number];
            } else {
                words += tens[(int) number / 10];
                if ((number % 10) > 0) {
                    words += " " + units[(int) number % 10];
                }
            }
        }

        return words.trim();
    }
}
