package org.suthaphas.termprojectdashboard.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.suthaphas.termprojectdashboard.controller.DashboardController;
import org.suthaphas.termprojectdashboard.models.PaymentDTO;
import org.suthaphas.termprojectdashboard.models.PaymentMonthly;
import org.suthaphas.termprojectdashboard.models.PaymentResponse;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

@Service
public class PaymentService {
    private static final Logger log = LogManager.getLogger(DashboardController.class);
    private final PaymentDTO paymentDTO = new PaymentDTO();

    public PaymentService() {

    }

    @Async
    @Scheduled(cron="0 * * * * *")
    public void getDashboard() throws Exception {
        log.info("GET data...");
        try{
            RestClient restClient = RestClient.create();
            String resp = restClient.get()
                    .uri("https://cstu-payment-team.onrender.com/settlement/api/summary")
                    .retrieve()
                    .body(String.class);
            ObjectMapper mapper = new ObjectMapper();
            PaymentDTO obj = mapper.readValue(resp, PaymentDTO.class);
            log.info("obj = "+ obj);
            if(obj.isSuccess()){
                  paymentDTO.setData(obj.getData());
//                  ObjectMapper mapper = new ObjectMapper();
//                  PaymentMonthly paymentMonthly = mapper.readValue(obj.getData(), PaymentMonthly.class);
                  log.info("dto data" + paymentDTO.getData().toString());
//                PaymentMonthly paymentMonthly = new PaymentMonthly();
//                PaymentResponse paymentResponse = new PaymentResponse();
            }


//        try {
////            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
