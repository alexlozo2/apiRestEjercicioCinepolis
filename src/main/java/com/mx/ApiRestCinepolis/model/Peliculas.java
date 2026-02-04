package com.mx.ApiRestCinepolis.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PELICULAS")
@Getter@Setter
@AllArgsConstructor@NoArgsConstructor
public class Peliculas {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PELICULA", columnDefinition = "NUMBER")
	private Integer idPelicula;
	
	@Column(name = "NOMBRE", columnDefinition = "VARCHER2(50)")
	private String nombre;
	
	@Column(name = "PRECIO", columnDefinition = "NUMBER(5,2)")
	private Double precio;
	
	@Column(name = "GENERO", columnDefinition = "VARCHER2(50)")
	private String genero;
	
	@Column(name = "FECHA_LANZ", columnDefinition = "DATE")
	private LocalDate fechaLanzamiento;

}
