package com.atividade.pos.applivraria.model;

import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.dto.AutorDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_autores")
public class Autor {

  @Id
  @GeneratedValue
  private UUID id;

  @Column(length = 100, nullable = false)
  private String nome;

  @ManyToMany(mappedBy = "autores")
  private List<Livro> livros;

  public static Autor fromDto(AutorDto autorDto){
    var autor = new Autor();

    autor.setId(autorDto.id());
    autor.setNome(autorDto.nome());
    // autor.setLivros(autorDto.livros());

    return autor;
  }
  
}
