package com.example2.spring.boot.demo.rest;

import com.example2.spring.boot.demo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WorkoutController {

//    @Autowired
//    private Coach myCoach;

    //or
    private Coach myCoach;

    @Autowired
    public void setCode(@Qualifier("aquatic") Coach theCoach) //เลือก coach กรณีมีการ implements coach เยอะกว่า 1
            {
        myCoach = theCoach;
    }

//    @Autowired
//    public void setCode(Coach coach){
//        myCoach = coach;
//    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }
}
