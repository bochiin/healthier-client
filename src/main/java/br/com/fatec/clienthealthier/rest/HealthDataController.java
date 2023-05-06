package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.health.DataHealth;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.service.HealthDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.List;

public class HealthDataController {

    private HealthDataService service;

    public HealthDataController(HealthDataService service){
        this.service = service;
    }

    @PostMapping("/saveECGRecord")
    void saveECGRecord(@RequestBody ECG ecgData) {
        service.saveECG(ecgData);
    }

}
