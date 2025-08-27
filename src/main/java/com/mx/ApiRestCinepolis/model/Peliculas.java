package com.mx.ApiRestCinepolis.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/*CREATE TABLE PELICULAS(
ID_PELI NUMBER PRIMARY KEY,
NOMBRE VARCHAR2(80),
GENERO VARCHAR2(80),
PRECIO NUMBER(6,2),
STOCK INT 
)*/


//REALIZAR EL MAPEO DE NUESTRA BD
@Entity
@Table (name="PELICULAS")
@Getter
@Setter
@Data
@AllArgsConstructor
public class Peliculas {
	
	
	 public Peliculas() {
	    }

	//MAPEAR LOS CAMBIOS DE LAS TABLAS
	@Id  //TODAS LAS TABLAS TIENEN SU IDENTIFICADOR UNICO 
	@Column(name="ID_PELI",columnDefinition = "NUMBER",nullable = false)
	private Integer idPeli;  //PARCEADO ACEPTE O NO VALORES NULOS 
	
	@Column(name="NOMBRE",columnDefinition = "VARCHAR2(80)",nullable = false)
	private String nombre;
	
	@Column(name="GENERO",columnDefinition = "VARCHAR2(80)",nullable = false)
	private String genero;
	

	@Column(name="PRECIO",columnDefinition = "NUMBER(6,2)",nullable = false)
	private Integer precio;
	 

	@Column(name="STOCK",columnDefinition = "INT",nullable = false)
	private Integer stock;
	
	
	
	
}
