package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import br.com.fatec.clienthealthier.model.health.Weight;
import br.com.fatec.clienthealthier.service.HealthDataService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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

    @PostMapping("/api/saveWeight")
    void saveWeight(@RequestBody Weight weight) {
        service.saveWeight(weight);
    }

//    @GetMapping("/api/getSleepPeriodRecords/{idPatient}")
//    List<SleepPeriod> getSleepPeriodRecords(@PathVariable(name = "idPatient") String idPatient, LocalDateTime start, LocalDateTime end) {
//        return service.getSleepPeriodRecords(idPatient, start, end);
//    }

    @PostMapping("/api/saveSleepPeriod")
    void saveSleepPeriod(@RequestBody SleepPeriod sleepPeriod) {
        service.saveSleepPeriod(sleepPeriod);
    }


    @GetMapping("/api/getSleepPeriodRecords/{idPatient}")
    List<SleepPeriod> getSleepPeriodRecords(@PathVariable(name = "idPatient") String idPatient) {
        return service.getSleepPeriodRecords(idPatient);
    }


}
