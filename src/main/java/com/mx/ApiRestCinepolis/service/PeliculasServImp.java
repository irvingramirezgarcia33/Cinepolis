package com.mx.ApiRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.ApiRestCinepolis.dao.PeliculasDao;
import com.mx.ApiRestCinepolis.model.Peliculas;

//PARA INDICAR QUE VAMOS A REALIZAR UN SERVICIO 
@Service
public class PeliculasServImp {

//INYECCION DE DEPENDENCIA 	
	@Autowired

	PeliculasDao productosDao;

	// CRUD BASICO

	public List<Peliculas> mostrar() {
		return productosDao.findAll();

	}
}
