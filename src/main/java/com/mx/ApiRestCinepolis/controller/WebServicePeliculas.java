package com.mx.ApiRestCinepolis.controller;

//import org.hibernate.mapping.List;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.service.PeliculasServImp;

//productosDao ES UNA TECNOLOGIA QUE ME PERMITE COMUNICAR 2 SISTEMAS EN DIFERENTES LENGUAJES
//

@RestController
@RequestMapping(path = "WebServicePeliculas")
@CrossOrigin

public class WebServicePeliculas {
	// Inyectamos dependencia

	@Autowired
	PeliculasServImp peliculasServImp;

	// Realizamos la peticion get se ocupa cuando tenemos que obtener informacion
	// cuando enviamos put
	
	//URL DEL PROYECTO http://localhost:9000/WebServicePeliculas/mostrarDatos
	@GetMapping(path = "mostrarDatos")
	public List<Peliculas> mostrar() {
		return peliculasServImp.mostrar();

	}
}