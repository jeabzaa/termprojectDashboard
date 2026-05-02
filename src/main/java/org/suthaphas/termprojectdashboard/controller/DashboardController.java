package org.suthaphas.termprojectdashboard.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.suthaphas.termprojectdashboard.models.PaymentMonthly;
import org.suthaphas.termprojectdashboard.models.PaymentResponse;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/ceo/api")


public class DashboardController {
    private static final Logger log = LogManager.getLogger(DashboardController.class);
//    private final Sinks.Many<PaymentResponse> sink = Sinks.many().multicast().onBackpressureBuffer();
//    @GetMapping("/dashboard")
//    @Async
//    @Scheduled(cron="0 * * * * *")
//    public void getDashboard() throws InterruptedException {
//        log.info("Retriev data.");
//        RestClient restClient = RestClient.create();
//        String resp = restClient.get()
//                .uri("https://cstu-payment-team.onrender.com/settlement/api/summary")
//                .retrieve()
//                .body(String.class);
//
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        log.info("response"+ resp);
//    }

//    @GetMapping("/mock")
//    public String MockProperty() throws Exception{
//        String jsonMock;
//        try {
//            List<Map<String, Object>> properties = new ArrayList<>();
//
//            String[] types = {"House", "Condominium"};
//            String[] devs = {"Sansiri", "AP Thai"};
//            String[] teams = {"Team A", "Team B", "Team C", "Team D"};
//            Random random = new Random();
//            int totalProperties = 20;
//            for (int p = 1; p <= 10; p++) {
//
//                String dev = devs[p % 2];
//                String propertyId = UUID.randomUUID().toString();
//
//                Map<String, Object> property = new HashMap<>();
//                property.put("propertyId", propertyId);
//                property.put("property_developer", dev);
//                property.put("property_name", "Project " + p);
//                property.put("property_type", types[p % 2]);
//                property.put("property_code", "P" + String.format("%03d", p));
//                property.put("location", "Bangkok");
//                property.put("city", "Bangkok");
//                property.put("address", "Address " + p);
//                property.put("currency", "THB");
//                property.put("registratyion", "Freehold");
//                property.put("publish_date", "2025-01-01");
//                property.put("created_dtm", "2025-01-01T10:00:00+07:00");
//                property.put("created_by", "system");
//
//                List<Map<String, Object>> units = new ArrayList<>();
//
//                for (int u = 1; u <= 5; u++) {
//
//                    int index = (p - 1) * 5 + u;
//
//                    int price = 2000000 + index * 150000;
//
//                    Map<String, Object> unit = new HashMap<>();
//                    unit.put("unitid", UUID.randomUUID().toString());
//                    unit.put("unitcode", "U-" + String.format("%03d", index));
//                    unit.put("unit_area", 35 + (index % 3) * 10);
//                    unit.put("bedroom_type", index % 2 == 0 ? "1 Bedroom" : "2 Bedroom");
//                    unit.put("bathrooms", index % 2 == 0 ? 1 : 2);
//                    unit.put("view", "City View");
//                    unit.put("furniture", "Fully Furnished");
//                    unit.put("facility", "Pool, Gym");
//
//                    // 🔥 S3-style mock upload URL
//                    unit.put("pictures", generatePictures(dev).stream()
//                            .map(url -> "https://s3.amazonaws.com/mock-bucket/" + UUID.randomUUID() + ".jpg")
//                            .toList()
//                    );
//
//                    unit.put("cost", price);
//                    unit.put("min_sale_price", price + 200000);
//                    unit.put("price", price + 500000);
//                    unit.put("commission", 100000 + index * 5000);
//                    unit.put("sale_team_lead", teams[random.nextInt(teams.length)]);
//                    unit.put("status", "RESERVED");
//
//                    units.add(unit);
//                }
//
//                property.put("units", units);
//                properties.add(property);
//            }
//
//            ObjectMapper mapper = new ObjectMapper();
//            jsonMock = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(properties);
//        } catch (Exception e) {
//            e.printStackTrace();
//            log.info("mock", e.getMessage());
//            throw new Exception(e);
//        }
//        return jsonMock;
//    }

//    @GetMapping("/stream")
//    public Flux<PaymentResponse> stream() {
//        return sink.asFlux();
//    }

//    @GetMapping(path = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
//    public Flux<ServerSentEvent<PaymentResponse>> streamData() {
//        return Flux.interval(Duration.ofSeconds(1))
//                .map(sequence -> new PaymentResponse(
//                        "200",
//                        "OK",
//                        List<PaymentMonthly> = new PaymentMonthly(sequence),

//                    return new PaymentResponse("", "", List<PaymentMonthly>(new PaymentMonthly("", "", "", "", "", "", "")));
//                ));
//    }

}
