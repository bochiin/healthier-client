package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.advices.exceptions.UserNotFoundException;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.health.DataHealth;
import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import br.com.fatec.clienthealthier.model.health.Weight;
import br.com.fatec.clienthealthier.repository.ECGRepository;
import br.com.fatec.clienthealthier.repository.SleepPeriodRepository;
import br.com.fatec.clienthealthier.repository.WeightRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.List;

@Service
public class HealthDataService {

    private final ECGRepository ecgRepository;
    private final SleepPeriodRepository sleepPeriodRepository;
    private final WeightRepository weightRepository;
    private final UserService userService;
    private final PatientService patientService;

    public HealthDataService(ECGRepository ecgRepository, SleepPeriodRepository sleepPeriodRepository,
                             WeightRepository weightRepository, UserService userService,
                             PatientService patientService){
        this.sleepPeriodRepository = sleepPeriodRepository;
        this.weightRepository = weightRepository;
        this.ecgRepository = ecgRepository;
        this.userService = userService;
        this.patientService = patientService;
    }

    @Transactional
    public Iterable<ECG> saveECG(List<ECG> ecgRecords){
        Patient patient = userService.findPatientByEmail(ecgRecords.get(0).getPatient().getEmail());
        ecgRecords.forEach(ecgRecord -> ecgRecord.setPatient(patient));

        return ecgRepository.saveAll(ecgRecords);
    }

    @Transactional
    public void saveECG(ECG ecgData){
        ecgData.setDate(LocalDateTime.now());
        ecgData.setPatient(getPatientOfDataHealthRecord(ecgData));

        ecgRepository.save(ecgData);
    }

    @Transactional
    public Weight saveWeight(Weight weight) {
        weight.setPatient(getPatientOfDataHealthRecord(weight));
        return weightRepository.save(weight);
    }

    @Transactional
    public SleepPeriod saveSleepPeriod(SleepPeriod sleepPeriod) {
        sleepPeriod.setPatient(getPatientOfDataHealthRecord(sleepPeriod));
        return sleepPeriodRepository.save(sleepPeriod);
    }

    public List<ECG> getLastMinutesECGRecord(User user, int minutes){
        Patient patient = (Patient) userService.findUserByEmail(user.getEmail());

        return ecgRepository.findAllByPatientAndDateAfter(patient, LocalDateTime.now().minusMinutes(minutes));
    }

    public List<ECG> getLastMinutesECGRecord(String email, int minutes){
        Patient patient = (Patient) userService.findUserByEmail(email);

        return ecgRepository.findAllByPatientAndDateAfter(patient, LocalDateTime.now().minusMinutes(minutes));
    }

    public List<SleepPeriod> getSleepPeriodRecords(String idPatient, LocalDateTime start, LocalDateTime end) {
        Patient patient = patientService.findById(Long.valueOf(idPatient));
        return sleepPeriodRepository.findAllByPatientAndDateBetween(patient, start, end);
    }

    public List<Weight> getWeight(String idPatient) {
        Patient patient = patientService.findById(Long.valueOf(idPatient));
        return weightRepository.findAllByPatient(patient);
    }

    public List<Weight> getWeightRecords(String idPatient, LocalDateTime start, LocalDateTime end) {
        Patient patient = patientService.findById(Long.valueOf(idPatient));
        return weightRepository.findAllByPatientAndDateBetween(patient, start, end);
    }

    private Patient getPatientOfDataHealthRecord(DataHealth dataHealth) {
        return (Patient) userService.findUserByEmail(dataHealth.getPatient().getEmail());
    }

    public List<SleepPeriod> getSleepPeriodRecords(String idPatient) {
        return sleepPeriodRepository.findByPatientId(Long.valueOf(idPatient));
    }
}
