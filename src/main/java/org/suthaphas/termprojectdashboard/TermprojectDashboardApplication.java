package org.suthaphas.termprojectdashboard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.suthaphas.termprojectdashboard.controller.DashboardController;
import org.suthaphas.termprojectdashboard.service.PaymentService;

@SpringBootApplication
@EnableScheduling
public class TermprojectDashboardApplication {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        try {
            paymentService.getDashboard();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        SpringApplication.run(TermprojectDashboardApplication.class, args);
    }

}
