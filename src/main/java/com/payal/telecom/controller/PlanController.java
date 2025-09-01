package com.payal.telecom.controller;

import com.payal.telecom.model.Plan;
import com.payal.telecom.service.PlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {
    private final PlanService planService;

    public PlanController(PlanService planService){
        this.planService = planService;


    }
    @GetMapping
    public List<Plan> getAllPlans(){
        return planService.getAllPlans();
    }
    @GetMapping("/{code}")
    public ResponseEntity<Plan> getOne(@PathVariable String code){
        var plan = planService.getPlanByCode(code);
        if (plan == null){
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(plan);
    }
    @PostMapping
    public Plan createPlan(@RequestBody Plan plan){
        return planService.savePlan(plan);
    }

}

