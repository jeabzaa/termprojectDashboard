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


    public String MockProperty() throws Exception{
        String jsonMock;
        try {
            List<Map<String, Object>> properties = new ArrayList<>();
            List<Map<String, Object>> list = new ArrayList<>();
            String[] types = {"House", "Condominium"};
            String[] teams = {"Team A", "Team B", "Team C", "Team D"};
            Random random = new Random();
            int totalProperties = 20;
            for (int p = 1; p <= totalProperties; p++) {

                String propertyId = UUID.randomUUID().toString();

                Map<String, Object> property = new HashMap<>();
                property.put("propertyId", propertyId);
                property.put("property_developer", p % 2 == 0 ? "Sansiri" : "AP Thai");
                property.put("property_name", "Project " + p);
                property.put("property_type", types[p % 2]);
                property.put("property_code", "P" + String.format("%03d", p));
                property.put("location", "Bangkok");
                property.put("city", "Bangkok");
                property.put("address", "Address " + p);
                property.put("currency", "THB");
                property.put("registratyion", "Freehold");
                property.put("publish_date", "2025-01-01");
                property.put("created_dtm", "2025-01-01T10:00:00+07:00");
                property.put("created_by", "system");

                List<Map<String, Object>> units = new ArrayList<>();

                for (int u = 1; u <= 5; u++) {

                    int index = (p - 1) * 5 + u;

                    Map<String, Object> unit = new HashMap<>();
                    unit.put("unitid", UUID.randomUUID().toString());
                    unit.put("unitcode", "U-" + String.format("%03d", index));
                    unit.put("unit_area", (index % 2 == 0 ? 35 : 120));
                    unit.put("bedroom_type", index % 2 == 0 ? "1 Bedroom" : "3 Bedroom");
                    unit.put("bathrooms", index % 2 == 0 ? 1 : 2);
                    unit.put("view", "City View");
                    unit.put("furniture", "Fully Furnished");
                    unit.put("facility", "Pool, Gym");
                    unit.put("picture_url", "base64string");
                    unit.put("cost", 2000000 + index * 10000);
                    unit.put("min_sale_price", 2200000 + index * 10000);
                    unit.put("price", 2500000 + index * 15000);
                    unit.put("commission", 100000 + index * 1000);
                    unit.put("sale_team_lead", teams[random.nextInt(teams.length)]);
                    unit.put("status", "RESERVED");

                    units.add(unit);
                }

                property.put("units", units);
                properties.add(property);
            }

            ObjectMapper mapper = new ObjectMapper();
            jsonMock = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(properties);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("mock", e.getMessage());
            throw new Exception(e);
        }
        return jsonMock;
    }
}
