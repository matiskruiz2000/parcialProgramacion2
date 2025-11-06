package com.cooweb.controllers;

import com.cooweb.dao.DepartamentoDao;
import com.cooweb.models.Departamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartamentoController {
	
	@Autowired
	private DepartamentoDao departamentoDao;
	
    @GetMapping(value="api/departamentos")
    public List<Departamento>  getDepartamentos() {
    	
    	List<Departamento> depto=departamentoDao.getDepartamentos();
    	
    	return depto;
    }
	
	
    @RequestMapping(value="api/departamentos/{id}",method=RequestMethod.DELETE)
	public void eliminarDepto(@PathVariable Long id){
		
		departamentoDao.eliminarDepto(id);
		
	}
	
	
	@RequestMapping(value="api/departamentos",method=RequestMethod.POST)
	public void registarDepto(@RequestBody Departamento departamento){
		 
		 departamentoDao.registrarDepto(departamento);
		
	}
    
}
