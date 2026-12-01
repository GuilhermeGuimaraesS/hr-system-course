package com.guimaraes.payroll_api.services;

import com.guimaraes.payroll_api.domain.Payroll;
import com.guimaraes.payroll_api.domain.User;
import com.guimaraes.payroll_api.feignClients.UserFeign;
import com.guimaraes.payroll_api.services.infra.ObjectNotFoundException;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.Objects;

@RequiredArgsConstructor
@Slf4j
@Service
public class PayrollService {

    private final Environment environment;
    private final UserFeign feign;

    public Payroll getPayment(Long workerId, Payroll payroll){
        log.info("PAYROLL_SERVICE ::: Get request on " + environment.getProperty("local.server.port") + " port");

        try {
            User user = feign.findById(workerId).getBody();

            if (Objects.nonNull(user)){
                return new Payroll(
                        user.getName(),
                        payroll.getDescription(),
                        user.getHourlyPrice(),
                        payroll.getWorkedHours(),
                        (payroll.getWorkedHours()) * user.getHourlyPrice()
                );
            }

        } catch (FeignException.NotFound exception ){
            throw new ObjectNotFoundException("Object not found exception");

        } catch (Exception exception) {
            throw new IllegalArgumentException("Illegal argument exception");
        }

        return null;
    }
}
