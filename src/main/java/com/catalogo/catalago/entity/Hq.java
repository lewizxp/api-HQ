package com.catalogo.catalago.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "hqs")
public class Hq {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título da HQ é obrigatório")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "A editora da HQ é obrigatória")
    @Column(nullable = false, length = 80)
    private String editora;

    @NotBlank(message = "O roterista é obrigatório")
    @Column(nullable = false, length = 100)
    private String roterista;

    @NotNull(message = "O número da edição é obrigatório")
    @Positive(message = "A edição deve ser maior que zero")
    @Column(nullable = false)
    private Integer edicao;

    @NotNull(message = "O ano de lançamento é obrigatório")
    @Column(name = "ano_lancamento", nullable = false)
    private Integer anoLancamento;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }

    public String getRoterista() { return roterista; }
    public void setRoterista(String roterista) { this.roterista = roterista; }

    public Integer getEdicao() { return edicao; }
    public void setEdicao(Integer edicao) { this.edicao = edicao; }

    public Integer getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(Integer anoLancamento) { this.anoLancamento = anoLancamento; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}