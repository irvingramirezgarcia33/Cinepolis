package com.mx.ApiRestCinepolis.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestCinepolis.model.Peliculas;

//Repositori0s----Spring data
//1----Jparepository--------LOS METODOS DEL CRUD Y LA PAGINACION 


public interface PeliculasDao extends JpaRepository<Peliculas, Integer> {
	
	
	

}
