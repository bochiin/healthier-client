package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.Steps;
import br.com.fatec.clienthealthier.repository.ECGRepository;
import br.com.fatec.clienthealthier.repository.StepsRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HealthDataService {

    private final ECGRepository ecgRepository;
    private final StepsRepository stepsRepository;

    public HealthDataService(ECGRepository ecgRepository, StepsRepository stepsRepository){
        this.ecgRepository = ecgRepository;
        this.stepsRepository = stepsRepository;
    }

    @Transactional
    public void saveECG(List<ECG> ecgData){
        ecgRepository.saveAll(ecgData);
    }

    @Transactional
    public void saveECG(ECG ecgData){
        ecgRepository.save(ecgData);
    }

    @Transactional
    public void saveSteps(List<Steps> ecgData){
        stepsRepository.saveAll(ecgData);
    }

}
