package com.applications.springboot.myapp.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunController {

    // expose "/" that return "Hello World"
    @GetMapping("/")
    public String sayHello(){
        return "Hello World!";
    }

    // expose a new endpoint for "workout"
    @GetMapping("/workout")
    public String getDailyWorkout(){
        return "Run a hart 5k";
    }

    // inject properties for coach anf team
    @Value("${coach.name}")
    public String coachName;
    @Value("${team.name}")
    public String teamName;

    // expose a new endpoint for "teamInfo"
    @GetMapping("/teaminfo")
    public String getTeamInfo(){
        return "Coach: "+coachName + ", Team: "+teamName;
    }
}
