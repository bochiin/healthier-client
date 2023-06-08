package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.repository.ECGRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HealthDataService {

    private final ECGRepository ecgRepository;
    private final UserService userService;

    public HealthDataService(ECGRepository ecgRepository, UserService userService){
        this.ecgRepository = ecgRepository;
        this.userService = userService;
    }

    @Transactional
    public void saveECG(List<ECG> ecgRecords){
        Patient patient = userService.findPatientByEmail(ecgRecords.get(0).getPatient().getEmail());
        ecgRecords.forEach(ecgRecord -> ecgRecord.setPatient(patient));

        ecgRepository.saveAll(ecgRecords);
    }

    @Transactional
    public void saveECG(ECG ecgData){
        ecgData.setDate(LocalDateTime.now());
        ecgData.setPatient((Patient) userService.findUserByEmail(ecgData.getPatient().getEmail()));

        ecgRepository.save(ecgData);
    }

    public List<ECG> getLastMinutesECGRecord(User user, int minutes){
        Patient patient = (Patient) userService.findUserByEmail(user.getEmail());

        return ecgRepository.findAllByPatientAndDateAfter(patient, LocalDateTime.now().minusMinutes(minutes));
    }

    public List<ECG> getLastMinutesECGRecord(String email, int minutes){
        Patient patient = (Patient) userService.findUserByEmail(email);

        return ecgRepository.findAllByPatientAndDateAfter(patient, LocalDateTime.now().minusMinutes(minutes));
    }

}
