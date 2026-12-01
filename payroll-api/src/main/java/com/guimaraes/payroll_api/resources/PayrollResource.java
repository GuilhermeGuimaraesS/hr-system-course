package com.guimaraes.payroll_api.resources;

import com.guimaraes.payroll_api.domain.Payroll;
import com.guimaraes.payroll_api.domain.User;
import com.guimaraes.payroll_api.feignClients.UserFeign;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/payments")
public class PayrollResource {

    private final UserFeign userFeign;

    @GetMapping("/{workerId}")
    public ResponseEntity<Payroll> getPayment(@PathVariable Long workerId, @RequestBody Payroll payment){

        User user = userFeign.findById(workerId).getBody();

        return ResponseEntity.ok().body(
                new Payroll(
                        user.getName(),
                        payment.getDescription(),
                        user.getHourlyPrice(),
                        payment.getWorkedHours(),
                        (user.getHourlyPrice() * payment.getWorkedHours())
                )
        );
    }
}
