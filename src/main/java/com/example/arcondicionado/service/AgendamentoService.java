package com.example.arcondicionado.service;

import com.example.arcondicionado.domain.entity.*;
import com.example.arcondicionado.dto.request.AgendamentoRequest;
import com.example.arcondicionado.dto.response.AgendamentoResponse;
import com.example.arcondicionado.mapper.AgendamentoMapper;
import com.example.arcondicionado.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteRepository clienteRepository;
    private final TecnicoRepository tecnicoRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final PagamentoRepository pagamentoRepository;
    private final ServicoRepository servicoRepository;
    private final NotificacaoRepository notificacaoRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, ClienteRepository clienteRepository, TecnicoRepository tecnicoRepository, EquipamentoRepository equipamentoRepository, PagamentoRepository pagamentoRepository, ServicoRepository servicoRepository, NotificacaoRepository notificacaoRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.clienteRepository = clienteRepository;
        this.tecnicoRepository = tecnicoRepository;
        this.equipamentoRepository = equipamentoRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.servicoRepository = servicoRepository;
        this.notificacaoRepository = notificacaoRepository;
    }

    public Page<AgendamentoResponse> listar(Pageable pageable) {
        return agendamentoRepository.findAll(pageable).map(AgendamentoMapper::toDTO);
    }

    @Transactional
    public AgendamentoResponse criar(AgendamentoRequest req) {
        Cliente cliente = clienteRepository.findById(req.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Tecnico tecnico = tecnicoRepository.findById(req.tecnicoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Equipamento equipamento = equipamentoRepository.findById(req.equipamentoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Pagamento pagamento = pagamentoRepository.findById(req.pagamentoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Servico servico = servicoRepository.findById(req.servicoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Notificacao notificacao = notificacaoRepository.findById(req.notificacaoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Agendamento entity = AgendamentoMapper.toEntity(req, cliente, equipamento, pagamento, servico, tecnico, notificacao);
        agendamentoRepository.save(entity);

        return AgendamentoMapper.toDTO(entity);
    }

    @Transactional
    public AgendamentoResponse atualizar(Long id, AgendamentoRequest req, Authentication auth) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!agendamento.getCliente().getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        agendamento.setObservacao(req.observacao());
        agendamento.setHorario(req.horario());
        agendamento.setEndereco(req.endereco());
        agendamento.setData(req.data());
        agendamentoRepository.save(agendamento);

        return AgendamentoMapper.toDTO(agendamento);
    }

    @Transactional
    public AgendamentoResponse atualizarLTecnico(Long id, AgendamentoRequest req, Authentication auth) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!agendamento.getTecnico().getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }


        Cliente cliente = clienteRepository.findById(req.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Tecnico tecnico = tecnicoRepository.findById(req.tecnicoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Equipamento equipamento = equipamentoRepository.findById(req.equipamentoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Pagamento pagamento = pagamentoRepository.findById(req.pagamentoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Servico servico = servicoRepository.findById(req.servicoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Notificacao notificacao = notificacaoRepository.findById(req.notificacaoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        agendamento.setData(req.data());
        agendamento.setEndereco(req.endereco());
        agendamento.setHorario(req.horario());
        agendamento.setObservacao(req.observacao());
        agendamento.setTecnico(tecnico);
        agendamento.setServico(servico);
        agendamento.setPagamento(pagamento);
        agendamento.setNotificacao(new ArrayList<>(List.of(notificacao)));
        agendamento.setEquipamento(equipamento);
        agendamento.setCliente(cliente);

        Agendamento save = agendamentoRepository.save(agendamento);

        return AgendamentoMapper.toDTO(save);
    }

    @Transactional
    public void deletar(Long id, Authentication auth) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!agendamento.getCliente().getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        agendamentoRepository.delete(agendamento);
    }

    @Transactional
    public void deletarLTecnico(Long id, Authentication auth) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!agendamento.getTecnico().getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        agendamentoRepository.delete(agendamento);
    }

}
