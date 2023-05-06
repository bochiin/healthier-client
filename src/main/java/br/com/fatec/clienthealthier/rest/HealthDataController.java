package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.service.HealthDataService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class HealthDataController {

    private HealthDataService service;

    public HealthDataController(HealthDataService service){
        this.service = service;
    }

    @PostMapping("/api/saveECGRecord")
    void saveECGRecord(@RequestBody ECG ecgData) {
        service.saveECG(ecgData);
    }

}
