package com.mx.ApiRestCinepolis.service;

import java.util.List;

import com.mx.ApiRestCinepolis.model.Peliculas;

public interface IPeliculasService {
	
	public List<Peliculas> listar();
	
	public String guardar(Peliculas pelicula);
	
	public Peliculas mostrar(Integer id);
	
	public String editar(Peliculas pelicula);
	
	public String eliminar(Integer id);

}
