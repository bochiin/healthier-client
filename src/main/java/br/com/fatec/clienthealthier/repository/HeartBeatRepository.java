package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.health.HeartBeat;
import org.springframework.data.repository.CrudRepository;

interface HeartBeatRepository extends CrudRepository<HeartBeat, Long> {
}
