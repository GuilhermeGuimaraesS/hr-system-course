package com.guimaraes.payroll_api.resources;

import com.guimaraes.payroll_api.domain.Payroll;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/payments")
public class PayrollResources {

    @GetMapping("/{workerId}")
    public ResponseEntity<Payroll> getPayment(@PathVariable Long workerId, @RequestBody Payroll payment){
        return ResponseEntity.ok().body(
                new Payroll(
                        "Guilherme",
                        payment.getDescription(),
                        payment.getHourlyPrice(),
                        40.0,
                        (payment.getHourlyPrice() * payment.getWorkedHours())
                )
        );
    }

}
