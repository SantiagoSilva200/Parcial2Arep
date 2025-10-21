package org.example;
import org.springframework.http.HttpMessage;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@RestController
public class ProxyController {
    private static final String USER_AGENT = "Mozilla/5.0";
    private int roundRob = 0;

    @GetMapping("/linearSearch")
    public void linearSearch(@RequestParam Integer Value) {
        String res = "";

        if (roundRob % 2 == 0) {
            res = HttpURLConnection("http://ec2-34-228-44-145.compute-1.amazonaws.com:8080/linearSearch?value" + Value);
            System.out.println("Backend 1 Math Service");
        } else {
            res = HttpURLConnection("http://ec2-98-81-165-207.compute-1.amazonaws.comlinearSearch?value" + Value);
            System.out.println("Backend 2 Math Service");
        }

        roundRob += 1;
        ;
    }

    @GetMapping("/BinarySearch")
    public void BinarySearch(@RequestParam Integer Value) {
        String res = "";

        if (roundRob % 2 == 0) {
            res = HttpURLConnection("http://ec2-34-228-44-145.compute-1.amazonaws.com:8080/linearSearch?value" + value);
            System.out.println("server 1");
        } else {
            res = HttpURLConnection("http://ec2-98-81-165-207.compute-1.amazonaws.comlinearSearch?value" + value);
            System.out.println("Server 2");
        }

        roundRob += 1;
        ;
    }


    public static void main(String[] args) throws IOException {

        URL obj = new URL(GET_URL);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("User-Agent", USER_AGENT);

        //The following invocation perform the connection implicitly before getting the code
        int responseCode = con.getResponseCode();
        System.out.println("GET Response Code :: " + responseCode);

        if (responseCode == HttpURLConnection.HTTP_OK) { // success
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    con.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // print result
            System.out.println(response.toString());
        } else {
            System.out.println("GET request not worked");
        }
        System.out.println("GET DONE");
    }

}


}
