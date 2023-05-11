package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.Steps;
import br.com.fatec.clienthealthier.repository.ECGRepository;
import br.com.fatec.clienthealthier.repository.StepsRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HealthDataService {

    private final ECGRepository ecgRepository;
    private final StepsRepository stepsRepository;
    private final UserService userService;

    public HealthDataService(ECGRepository ecgRepository, StepsRepository stepsRepository, UserService userService){
        this.ecgRepository = ecgRepository;
        this.stepsRepository = stepsRepository;
        this.userService = userService;
    }

    @Transactional
    public void saveECG(List<ECG> ecgData){
        ecgRepository.saveAll(ecgData);
    }

    @Transactional
    public void saveECG(ECG ecgData){
        ecgData.setDate(LocalDateTime.now());
        ecgData.setUser(userService.findUserByEmail(ecgData.getUser().getEmail()));

        ecgRepository.save(ecgData);
    }

    public List<ECG> getLastMinutesECGRecord(User user, int minutes){
        user = userService.findUserByEmail(user.getEmail());

        return ecgRepository.findAllByUserAndDateAfter(user, LocalDateTime.now().minusMinutes(minutes));
    }

    public List<ECG> getLastMinutesECGRecord(String email, int minutes){
        User user = userService.findUserByEmail(email);

        return ecgRepository.findAllByUserAndDateAfter(user, LocalDateTime.now().minusMinutes(minutes));
    }

    @Transactional
    public void saveSteps(List<Steps> ecgData){
        stepsRepository.saveAll(ecgData);
    }

}
