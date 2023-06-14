package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import br.com.fatec.clienthealthier.model.health.Weight;
import br.com.fatec.clienthealthier.service.HealthDataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@RestController
public class HealthDataController {

    private HealthDataService service;

    public HealthDataController(HealthDataService service){
        this.service = service;
    }

    @PostMapping("/api/saveECGRecord")
    ResponseEntity<Iterable<ECG>> saveECGRecord(@RequestBody List<ECG> ecgData) {
        Iterable<ECG> ecgRecordsSaved = service.saveECG(ecgData);
        return ResponseEntity.status(HttpStatus.CREATED).body(ecgRecordsSaved);
    }

    @GetMapping("/api/getECGLastHour/{idPatient}")
    List<ECG> getECGLastHour(@PathVariable(name = "idPatient") String idPatient) {
        return service.getECGLastHour(Long.valueOf(idPatient));
    }

    @PostMapping("/api/saveWeight")
    ResponseEntity<Weight> saveWeight(@RequestBody Weight weight) {
        Weight weightSaved = service.saveWeight(weight);
        return ResponseEntity.status(HttpStatus.CREATED).body(weightSaved);
    }

    @GetMapping("/api/getWeight/{idPatient}")
    List<Weight> getWeight(@PathVariable(name = "idPatient") String idPatient) {
        return service.getWeight(idPatient);
    }

//    @GetMapping("/api/getSleepPeriodRecords/{idPatient}")
//    List<SleepPeriod> getSleepPeriodRecords(@PathVariable(name = "idPatient") String idPatient, LocalDateTime start, LocalDateTime end) {
//        return service.getSleepPeriodRecords(idPatient, start, end);
//    }

    @PostMapping("/api/saveSleepPeriod")
    ResponseEntity<SleepPeriod> saveSleepPeriod(@RequestBody SleepPeriod sleepPeriod) {
        SleepPeriod sleepPeriodSaved = service.saveSleepPeriod(sleepPeriod);
        return ResponseEntity.status(HttpStatus.CREATED).body(sleepPeriodSaved);
    }


    @GetMapping("/api/getSleepPeriodRecords/{idPatient}")
    List<SleepPeriod> getSleepPeriodRecords(@PathVariable(name = "idPatient") String idPatient) {
        return service.getSleepPeriodRecords(idPatient).stream()
                .sorted(Comparator.comparing(SleepPeriod::getDateStart))
                .toList();
    }


}
