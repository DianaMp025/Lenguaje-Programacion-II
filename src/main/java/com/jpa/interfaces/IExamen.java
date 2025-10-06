package com.jpa.interfaces;

import java.util.List;

import com.jpa.modelo.TblExamen;

public interface IExamen {

	void registrarEmpleado (TblExamen tblexamen);
	void actualizarEmpleado (TblExamen tblexamen);
	void eliminarEmpleado (TblExamen tblexamen);
	List<TblExamen> listadoEmpleado();
	TblExamen buscarEmpleado (TblExamen tblexamen);
}
