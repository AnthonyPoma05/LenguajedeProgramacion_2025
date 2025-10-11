package com.jpa.test;

<<<<<<< HEAD
import java.util.Date;
import java.util.List;

import java.text.SimpleDateFormat;

=======
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

>>>>>>> e14ed520f4ccea8a3f59b2dcc7eee1ebc1af8586
import com.jpa.dao.ClassCrudEmpleadoImp;
import com.jpa.modelo.TblEmpleado;

public class TestEmpleado {

	public static void main(String[] args) {
<<<<<<< HEAD
		//realizamos la respectiva instancia...
		ClassCrudEmpleadoImp crud=new ClassCrudEmpleadoImp();
		TblEmpleado emp=new TblEmpleado();
		  //insertamos datos....
		emp.setNombre("lamine ");
		emp.setApellido("raven");
		emp.setDni("1035781");
		emp.setEmail("lamine@gmail.com");
		emp.setSexo("m");
		emp.setTelf("985471263");
		 Date fecha=new Date();
		 Date fechasql=new Date(fecha.getTime());
		emp.setFechanac(fechasql); 
		//invocamos el metodo registrar...
		crud.registrarEmpleado(emp);
		//enviamos mensaje por pantalla
		System.out.println("datos registrados en BD ****");
		
		
		//*********************TESTEAR ELIMINAR*************
			//emp.setIdempleado(2);
			//crud.eliminarEmpleado(emp);

		
		
		
		
		// *********testeando el listado.....
		List<TblEmpleado> listaempleado=crud.listadoEmpleado();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		 //aplicamos un bucle....
		for(TblEmpleado lista:listaempleado){
			//imprimimos por pantalla
			System.out.println("nombre "+lista.getNombre()+
					" apellido "+lista.getApellido()+" dni "+
					lista.getDni()+" email "+lista.getEmail()+
					" sexo "+lista.getSexo()
				+" telefono "+lista.getTelf()+
					" fechanaci "+sdf.format(lista.getFechanac()));
		} //fin del bucle for....

	} //fin del metodo principal.....

} //fin de la clase....
=======
		//realizamos la respectiva instancia
		ClassCrudEmpleadoImp crud= new ClassCrudEmpleadoImp();
		TblEmpleado tbl= new TblEmpleado();
		//tbl.setNombre("Brahim");
		//tbl.setApellido("Palmer");
		//tbl.setDni("108477");
		//tbl.setEmail("brahim_palmer9@gmail.com");
		//tbl.setSexo("m");
		//tbl.setTelf("911111455");
		 //Date fecha= new Date();
		 //Date fechasql= new Date(fecha.getYear());
		
		//tbl.setFechanac(fechasql);
		
		//crud.registrarEmpleado(tbl);
		//enviar mensaje por pantalla
		//System.out.println("Datos registrados en BD correctamente");
	
		//---Test Listado empleado--
		List<TblEmpleado> listaempleado= crud.listadoEmpleado();
		SimpleDateFormat data = new SimpleDateFormat("yyyy-MM-dd");
		//aplicamos un bucle
		for(TblEmpleado lista: listaempleado){
			String fechaformateda= data.format(lista.getFechanac());
			//imprimimos por pantalla
			System.out.println("nombre : "+ lista.getNombre()+" // apellido: " + lista.getApellido()+  "//  dni :"+
					lista.getDni() +  " //sexo : "+ lista.getSexo()+ " //email: "  + lista.getEmail() + " // telefono : " + lista.getTelf()
					+ " //fecha de nacimiento : " + fechaformateda);
		} //fin del bucle for
		
		
	}	//Fin del metodo Main

}	//Fin de la clase..
>>>>>>> e14ed520f4ccea8a3f59b2dcc7eee1ebc1af8586
