package com.cooweb.dao;

import java.util.List;


import org.springframework.transaction.annotation.Transactional;

import com.cooweb.models.Departamento;

@Transactional
public interface DepartamentoDao {
	
	 List<Departamento>  getDepartamentos();
	
	 void eliminarDepto(Long id);

	 void registrarDepto(Departamento departamento);
	

}
