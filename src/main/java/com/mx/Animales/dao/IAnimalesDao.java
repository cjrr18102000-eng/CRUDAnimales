package com.mx.Animales.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Animales.dominio.Animales;

@Repository
public interface IAnimalesDao extends JpaRepository<Animales, Integer> {
	
	/*estos metodos pertenecen a Spring Data JPA. son query methodos que generar
	 * una consulta automatica directamnete la DB a partir del nomde del metodo*/
	
	//SELECT * FROM ANIMALES WHETE NOMBRE = nombre;
	Animales findByNombreIgnoreCase(String nombre);
	
	//SELECT * FROM ANIMALES WHERE TIPO = tipo;
	List<Animales> findByTipoIgnoreCase(String tipo);
	
	
	
    
}