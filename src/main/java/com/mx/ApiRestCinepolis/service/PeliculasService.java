package com.mx.ApiRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.ApiRestCinepolis.dao.PeliculasDao;
import com.mx.ApiRestCinepolis.model.Peliculas;

@Service
public class PeliculasService implements IPeliculasService{
	
	@Autowired
	private PeliculasDao peliculasDao;

	@Override
	public List<Peliculas> listar() {
		
		return peliculasDao.findAll();
		
	}

	@Override
	public String guardar(Peliculas pelicula) {
		
		String mensaje = null;
	
		try {
			
			boolean peliculaRepetida = listar().stream().anyMatch(p -> pelicula.getNombre().equals(p.getNombre()));
			mensaje = "Ya existe ese nombre "+pelicula.getNombre();
			
			if(!peliculaRepetida) {
				mensaje = "Se guaardo correctamente";
				peliculasDao.save(pelicula);
			}
			
			
			
		} catch (Exception e) {
			
			mensaje = "ERROR AL GUARDAR "+e.getMessage();
			
		}
		
		return mensaje;
	}

	@Override
	public Peliculas mostrar(Integer id) {
		
		return peliculasDao.findById(id).orElse(null);
	}

	@Override
	public String editar(Peliculas pelicula) {
		
		String mensaje = null;
		
		try {
			
			mensaje = "No existe pelicula con el id "+pelicula.getIdPelicula();
			
			if(mostrar(pelicula.getIdPelicula()) != null) {
				mensaje = "Se actualizo correctamente";
				peliculasDao.save(pelicula);
			}
			
			
			
		} catch (Exception e) {
			
			mensaje = "ERROR AL EDITAR "+e.getMessage();
		}
		
		return mensaje;
	}

	@Override
	public String eliminar(Integer id) {
		
		String mensaje = null;
		
		try {
			
			mensaje = "No existe pelicula con el id "+id;
			
			if(mostrar(id) != null) {
				mensaje = "Se elimino correctamente";
				peliculasDao.deleteById(id);;
			}
			
			
			
		} catch (Exception e) {
			
			mensaje = "ERROR AL ELIMINAR "+e.getMessage();
			
		}
		
		return mensaje;
	}

}
