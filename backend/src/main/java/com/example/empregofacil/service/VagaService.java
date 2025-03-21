package com.example.empregofacil.service;

import com.example.empregofacil.model.*;
import com.example.empregofacil.repository.VagaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VagaService {

    private final VagaRepository vagaRepository;
    private final UsuarioService usuarioService;

    @Autowired
    public VagaService(VagaRepository vagaRepository, UsuarioService usuarioService) {
        this.vagaRepository = vagaRepository;
        this.usuarioService = usuarioService;
    }

    public List<Vaga> listarTodasVagas() {
        return vagaRepository.findAll();
    }
    
    public List<Vaga> listarVagasAtivas() {
        return vagaRepository.findByAtivaTrue();
    }

    public Vaga buscarPorId(Long id) {
        return vagaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vaga não encontrada com ID: " + id));
    }

    public List<Vaga> buscarPorTitulo(String titulo) {
        return vagaRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Vaga> buscarPorEmpresa(Long empresaId) {
        // Verifica se a empresa existe
        usuarioService.buscarPorId(empresaId);
        return vagaRepository.findByEmpresaId(empresaId);
    }

    public List<Vaga> buscarPorLocalizacao(String localizacao) {
        return vagaRepository.findByLocalizacaoContainingIgnoreCase(localizacao);
    }
    
    public List<Vaga> buscarPorModalidade(ModalidadeTrabalho modalidadeTrabalho) {
        return vagaRepository.findByModalidadeTrabalho(modalidadeTrabalho);
    }
    
    public List<Vaga> buscarPorTipoContrato(TipoContrato tipoContrato) {
        return vagaRepository.findByTipoContrato(tipoContrato);
    }
    
    public List<Vaga> buscarPorNivelExperiencia(NivelExperiencia nivelExperiencia) {
        return vagaRepository.findByNivelExperiencia(nivelExperiencia);
    }
    
    public List<Vaga> buscarPorHabilidade(Long habilidadeId) {
        return vagaRepository.findByHabilidade(habilidadeId);
    }
    
    public List<Vaga> buscarPorFaixaSalarial(Double minimo, Double maximo) {
        return vagaRepository.findBySalarioRange(minimo, maximo);
    }

    @Transactional
    public Vaga salvar(Vaga vaga, Long empresaId) {
        // Verifica se a empresa existe e tem o tipo correto
        Usuario empresa = usuarioService.buscarPorId(empresaId);
        if (empresa.getTipoUsuario() != TipoUsuario.EMPRESA) {
            throw new IllegalArgumentException("O usuário não é uma empresa");
        }
        
        vaga.setEmpresa(empresa);
        
        // Define valores padrão se não informados
        if (vaga.getDataExpiracao() == null) {
            // Por padrão, a vaga expira em 30 dias
            vaga.setDataExpiracao(LocalDateTime.now().plusDays(30));
        }
        
        return vagaRepository.save(vaga);
    }

    @Transactional
    public Vaga atualizar(Long id, Vaga vagaAtualizada) {
        Vaga vaga = buscarPorId(id);
        
        // Mantém a empresa original
        vagaAtualizada.setEmpresa(vaga.getEmpresa());
        
        // Atualiza os campos
        vaga.setTitulo(vagaAtualizada.getTitulo());
        vaga.setDescricao(vagaAtualizada.getDescricao());
        vaga.setLocalizacao(vagaAtualizada.getLocalizacao());
        vaga.setTipoContrato(vagaAtualizada.getTipoContrato());
        vaga.setSalarioMinimo(vagaAtualizada.getSalarioMinimo());
        vaga.setSalarioMaximo(vagaAtualizada.getSalarioMaximo());
        vaga.setRequisitos(vagaAtualizada.getRequisitos());
        vaga.setBeneficios(vagaAtualizada.getBeneficios());
        vaga.setNivelExperiencia(vagaAtualizada.getNivelExperiencia());
        vaga.setHabilidades(vagaAtualizada.getHabilidades());
        vaga.setModalidadeTrabalho(vagaAtualizada.getModalidadeTrabalho());
        vaga.setDataExpiracao(vagaAtualizada.getDataExpiracao());
        vaga.setAtiva(vagaAtualizada.isAtiva());
        vaga.setNumVagas(vagaAtualizada.getNumVagas());
        
        return vagaRepository.save(vaga);
    }
    
    @Transactional
    public void desativar(Long id) {
        Vaga vaga = buscarPorId(id);
        vaga.setAtiva(false);
        vagaRepository.save(vaga);
    }

    @Transactional
    public void excluir(Long id) {
        if (!vagaRepository.existsById(id)) {
            throw new EntityNotFoundException("Vaga não encontrada com ID: " + id);
        }
        vagaRepository.deleteById(id);
    }
    
    /**
     * Adiciona uma habilidade à vaga
     */
    @Transactional
    public Vaga adicionarHabilidade(Long vagaId, Habilidade habilidade) {
        Vaga vaga = buscarPorId(vagaId);
        vaga.getHabilidades().add(habilidade);
        return vagaRepository.save(vaga);
    }
    
    /**
     * Remove uma habilidade da vaga
     */
    @Transactional
    public Vaga removerHabilidade(Long vagaId, Long habilidadeId) {
        Vaga vaga = buscarPorId(vagaId);
        vaga.getHabilidades().removeIf(h -> h.getId().equals(habilidadeId));
        return vagaRepository.save(vaga);
    }
} 