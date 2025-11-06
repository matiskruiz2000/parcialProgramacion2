package com.cooweb.dao;

import com.cooweb.models.Departamento;
import com.cooweb.models.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
 public class DepartamentoDaoImpl implements DepartamentoDao{
    
	@PersistenceContext
	private EntityManager entityManager;
	
	@Override   
	@Transactional
	public List<Departamento> getDepartamentos() {
		
		String query="FROM Departamento";
		List<Departamento> resultado=entityManager.createQuery(query).getResultList();
		
		return resultado;
	}
	
	
	@Override
	public void eliminarDepto(Long id) {
		Departamento departamento=entityManager.find(Departamento.class, id);
		
		entityManager.remove(departamento);
	}

	@Override
	public void registrarDepto(Departamento departamento) {
		
		entityManager.merge(departamento);
		
	}
	
	

}

