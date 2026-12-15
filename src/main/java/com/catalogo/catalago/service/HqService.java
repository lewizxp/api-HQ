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

        validarAnoLancamento(hq.getAnoLancamento());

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

    public Hq atualizarCompleto(Long id, Hq dadosAtualizados) {
        Hq hqExistente = buscarPorId(id);

        if (dadosAtualizados.getUsuario() == null || dadosAtualizados.getUsuario().getId() == null) {
            throw new RegraDeNegocioException("É obrigatório informar o ID do usuário.");
        }

        Usuario usuario = usuarioRepository.findById(dadosAtualizados.getUsuario().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));

        boolean mudouIdentificacao = !hqExistente.getTitulo().equalsIgnoreCase(dadosAtualizados.getTitulo())
                || !hqExistente.getEdicao().equals(dadosAtualizados.getEdicao())
                || !hqExistente.getUsuario().getId().equals(usuario.getId());

        if (mudouIdentificacao && hqRepository.existsByTituloIgnoreCaseAndEdicaoAndUsuarioId(
                dadosAtualizados.getTitulo(), dadosAtualizados.getEdicao(), usuario.getId())) {
            throw new RegraDeNegocioException("Você já possui esta edição cadastrada.");
        }

        validarAnoLancamento(dadosAtualizados.getAnoLancamento());

        hqExistente.setTitulo(dadosAtualizados.getTitulo());
        hqExistente.setEdicao(dadosAtualizados.getEdicao());
        hqExistente.setAnoLancamento(dadosAtualizados.getAnoLancamento());
        hqExistente.setUsuario(usuario);

        return hqRepository.save(hqExistente);
    }

    public Hq atualizarParcial(Long id, Hq dadosParciais) {
        Hq hqExistente = buscarPorId(id);

        if (dadosParciais.getTitulo() != null && !dadosParciais.getTitulo().isBlank()) {
            hqExistente.setTitulo(dadosParciais.getTitulo());
        }

        if (dadosParciais.getEdicao() != null) {
            hqExistente.setEdicao(dadosParciais.getEdicao());
        }

        if (dadosParciais.getAnoLancamento() != null) {
            validarAnoLancamento(dadosParciais.getAnoLancamento());
            hqExistente.setAnoLancamento(dadosParciais.getAnoLancamento());
        }

        if (dadosParciais.getUsuario() != null && dadosParciais.getUsuario().getId() != null) {
            Usuario usuario = usuarioRepository.findById(dadosParciais.getUsuario().getId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));
            hqExistente.setUsuario(usuario);
        }

        return hqRepository.save(hqExistente);
    }

    public void deletar(Long id) {
        Hq hqExistente = buscarPorId(id);
        hqRepository.delete(hqExistente);
    }

    private void validarAnoLancamento(Integer anoLancamento) {
        int anoAtual = Year.now().getValue();
        if (anoLancamento == null || anoLancamento < 1938 || anoLancamento > anoAtual) {
            throw new RegraDeNegocioException("O ano de lançamento deve estar entre 1938 e " + anoAtual + ".");
        }
    }
}