package com.payal.telecom.service;

import com.payal.telecom.model.Plan;
import com.payal.telecom.repository.PlanRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PlanService {
    private final PlanRepository planRepository;
    //implementation of plan repo here
    public PlanService(PlanRepository planRepository){
        this.planRepository = planRepository;
    }
    public Plan savePlan(Plan plan){
        return planRepository.save(plan);
    }

    @PostConstruct
    public void init(){
        Plan p1 = new Plan("P001");
        p1.setName("Prepaid 199");
        p1.setPrice(new BigDecimal("199.00"));
        p1.setValidityDays(28);

        Plan p2 = new Plan("P002");
        p2.setName("Prepaid 399");
        p2.setPrice(new BigDecimal("399.00"));
        p2.setValidityDays(30);

        Plan p3 = new Plan("P003");
        p3.setName("Prepaid 799");
        p3.setPrice(new BigDecimal("799.00"));
        p3.setValidityDays(30);

        planRepository.save(p1);
        planRepository.save(p2);
        planRepository.save(p3);

    }
    public List<Plan> getAllPlans(){
        return planRepository.findAll();
    }
    public Plan getPlanByCode(String code){
        return planRepository.findByCode(code).orElse(null);
    }

}
