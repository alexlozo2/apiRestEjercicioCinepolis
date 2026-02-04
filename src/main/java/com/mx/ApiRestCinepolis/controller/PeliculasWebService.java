package com.mx.ApiRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.service.IPeliculasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/apiRest/v1")
@CrossOrigin
public class PeliculasWebService {
	
	@Autowired
	private IPeliculasService iPeliculasService;
	
	@GetMapping("/peliculas")
	public ResponseEntity<List<Peliculas>> listar() {
		
		List<Peliculas> peliculas = iPeliculasService.listar();
		
		return new ResponseEntity<List<Peliculas>>(peliculas, HttpStatus.OK);
	}
	
	@PostMapping("/guardar")
	public ResponseEntity<String> guardar(@RequestBody Peliculas entity) {
		//TODO: process POST request
		
		String mensaje = iPeliculasService.guardar(entity);
		
		return new ResponseEntity<String>(mensaje, HttpStatus.OK);
	}
	
	@GetMapping("/buscarPorId")
	public ResponseEntity<Peliculas> mostrar(@RequestBody Peliculas param) {
		
		Peliculas pelicula = iPeliculasService.mostrar(param.getIdPelicula());
		
		return new ResponseEntity<Peliculas>(pelicula, HttpStatus.OK);
	}
	
	@PutMapping("/editar")
	public ResponseEntity<String> editar(@RequestBody Peliculas entity) {
		
		String mensaje = iPeliculasService.editar(entity);
		
		return new ResponseEntity<String>(mensaje, HttpStatus.OK);
	}
	
	
	@DeleteMapping("/eliminar")
	public ResponseEntity<String> eliminar(@RequestParam Integer id){
		
		String mensaje = iPeliculasService.eliminar(id);
		
		return new ResponseEntity<String>(mensaje, HttpStatus.OK);

	}
	

}
