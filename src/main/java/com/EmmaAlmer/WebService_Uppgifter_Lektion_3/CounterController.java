package com.EmmaAlmer.WebService_Uppgifter_Lektion_3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CounterController {

    @GetMapping
    public  Counter getCounter(){
        return new Counter(1, 2);
    }
}
