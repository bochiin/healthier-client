package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.service.HealthDataService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class HealthDataController {

    private HealthDataService service;

    public HealthDataController(HealthDataService service){
        this.service = service;
    }

    @PostMapping("/api/saveECGRecord")
    void saveECGRecord(@RequestBody List<ECG> ecgData) {
        service.saveECG(ecgData);
    }

    @GetMapping("/api/getLast5MinutesECGRecord")
    List<ECG> getLast5MinutesECGRecord(@RequestParam String email) {
        return service.getLastMinutesECGRecord(email, 5);
    }


}
