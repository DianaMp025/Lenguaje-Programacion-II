package com.jpa.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.ClassCrudExamenImp;
import com.jpa.modelo.TblExamen;

public class TestExamen {

	public static void main(String[] args) {
		// realizamos la respectiva instancia 
		ClassCrudExamenImp crud = new ClassCrudExamenImp();
		TblExamen examen = new TblExamen();
		
		/*//insertando datos
		examen.setNombre("mario");
		examen.setApellido("diaz");
		examen.setDni("07397480");
		examen.setEmail("marito@gmail.com");
		examen.setSexo("masculino");
		examen.setTelf("987654321");
		Date fecha = new Date();
		Date fechasql = new Date(fecha.getTime());
		examen.setFechanac(fechasql);
		crud.registrarEmpleado(examen);
		
		System.out.println("Base de datos registrados");
*/
		
		List<TblExamen> listadoexamen= crud.listadoEmpleado();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		for(TblExamen lista:listadoexamen){
			System.out.println(
					"nombre "+lista.getNombre()+"|"+
					"apellido "+lista.getApellido()+"|"+
					"dni "+lista.getDni()+"|"+
					"email "+lista.getEmail()+"|"+
					"sexo "+lista.getSexo()+"|"+
					"telefono "+lista.getTelf()+"|"+
					"fecha nacimiento "+sdf.format(lista.getFechanac())
					);
		}
		
		
	}

}
