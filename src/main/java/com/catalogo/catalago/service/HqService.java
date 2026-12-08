package com.catalogo.catalago.service;

import com.catalogo.catalago.entity.Hq;
import com.catalogo.catalago.entity.Usuario;
import com.catalogo.catalago.exception.RecursoNaoEncontradoException;
import com.catalogo.catalago.exception.RegraDeNegocioException;
import com.catalogo.catalago.repository.HqRepository;
import com.catalogo.catalago.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.time.Year;
import java.util.List;

@Service
public class HqService {

    private final HqRepository hqRepository;
    private final UsuarioRepository usuarioRepository;

    public HqService(HqRepository hqRepository, UsuarioRepository usuarioRepository) {
        this.hqRepository = hqRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Hq cadastrar(Hq hq) {
        if (hq.getUsuario() == null || hq.getUsuario().getId() == null) {
            throw new RegraDeNegocioException("É obrigatório informar o ID do usuário.");
        }

        Usuario usuario = usuarioRepository.findById(hq.getUsuario().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));

        if (hqRepository.existsByTituloIgnoreCaseAndEdicaoAndUsuarioId(hq.getTitulo(), hq.getEdicao(), usuario.getId())) {
            throw new RegraDeNegocioException("Você já possui esta edição cadastrada.");
        }

        int anoAtual = Year.now().getValue();
        if (hq.getAnoLancamento() < 1938 || hq.getAnoLancamento() > anoAtual) {
            throw new RegraDeNegocioException("O ano de lançamento deve estar entre 1938 e " + anoAtual + ".");
        }

        hq.setUsuario(usuario);
        return hqRepository.save(hq);
    }

    public List<Hq> listarTodas() {
        return hqRepository.findAll();
    }

    public Hq buscarPorId(Long id) {
        return hqRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("HQ não encontrada com o ID: " + id));
    }
}