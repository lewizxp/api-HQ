package com.catalogo.catalago.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;


 @Entity
 @Table (name = "usuarios")

 public class Usuario {


 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @NotBlank (message="O nome é obrigatório ")
  @Column (nullable = false , length = 100)
  private String nome;

  @NotBlank (message = "O email é obrigatório ")
  @Email (message = "E-mail inválido")
  @Column (nullable = false , unique = true, length = 150)
   private String email;

  @NotBlank(message = "A senha é obrigatória")
  @Column (nullable = false)
  private String senha;

  @JsonIgnore
  @OneToMany (mappedBy = "usuario", cascade = CascadeType.ALL)
  private List<Hq>   hqs = new ArrayList<>();

     public Long getId() { return id; }
     public void setId(Long id) { this.id = id; }

     public String getNome() { return nome; }
     public void setNome(String nome) { this.nome = nome; }

     public String getEmail() { return email; }
     public void setEmail(String email) { this.email = email; }

     public String getSenha() { return senha; }
     public void setSenha(String senha) { this.senha = senha; }

     public List<Hq> getHqs() { return hqs; }
     public void setHqs(List<Hq> hqs) { this.hqs = hqs; }

}
