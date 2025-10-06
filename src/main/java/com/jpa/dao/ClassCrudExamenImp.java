package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IExamen;
import com.jpa.modelo.TblExamen;

public class ClassCrudExamenImp implements IExamen{

	@Override
	public void registrarEmpleado(TblExamen tblexamen) {
		// 
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("Proyecto_examen");
		EntityManager em=conex.createEntityManager();
		
		//Realizando el proceso
		//inicamos transaccion
		em.getTransaction().begin();
		em.persist(tblexamen);
		em.getTransaction().commit();
		em.close();
	}

	@Override
	public void actualizarEmpleado(TblExamen tblexamen) {
		// 

	}

	@Override
	public void eliminarEmpleado(TblExamen tblexamen) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<TblExamen> listadoEmpleado() {
		// 
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("Proyecto_examen");
		EntityManager em=conex.createEntityManager();
		
		//Realizando el proceso
		//inicamos transaccion
		em.getTransaction().begin();
		List<TblExamen> listado = em.createQuery("select e from TblExamen e",TblExamen.class).getResultList();
		em.getTransaction().commit();
		em.close();

		return listado;
	}

	@Override
	public TblExamen buscarEmpleado(TblExamen tblexamen) {
		// TODO Auto-generated method stub
		return null;
	}

}
