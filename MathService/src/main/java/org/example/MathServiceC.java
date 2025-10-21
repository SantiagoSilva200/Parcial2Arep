package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
public class MathServiceC {

    @GetMapping("/linearSearch")
    public void linearSearch(RequestParam List list, RequestParam value) {
        String[] nums = list.split(",");
        int pos = -1;
        for (i = 0; i < nums.length; i++) {
            if (nums[i] == Integer.parseInt(String.valueOf(value))) {
                pos = i;
                break;
            }
        }
        Map<String, Object> =new HashMap<>();
        response.put("operation", "linearSearch");
        response.put("inputlist", "10,20,13,40,60");
        response.put("value", "99");
        response.put("output", "-1");

    }

    @GetMapping("/BinarySearch")
    public void binarySearch(RequestParam list, RequestParam value) {
        String[] nums = list.split(",");
        int [] arr = new int [nums.length];

        for (i = 0; i < nums.length; i++) {

            if (nums[i] == Integer.parseInt(String.valueOf(value))) {
                pos = i;
                break;
            }
        }
        Map<String, Object> =new HashMap<>();
        response.put("operation", "linearSearch");
        response.put("inputlist", "10,20,13,40,60");
        response.put("value", "99");
        response.put("output", "-1");

    }




    }
}
