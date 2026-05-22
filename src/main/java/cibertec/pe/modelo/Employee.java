package cibertec.pe.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity

@Table (name ="tbl_Persona")

public class Employee {
	
	
	  @Id
	   @Column(name="cod_Persona")
	   @GeneratedValue(strategy =GenerationType.IDENTITY)
	private int codigo;
	
	   @Column(name="nombre_Persona", nullable=false,length=20)
	private String nombre;
	
	   @Column(name="correo_Persona",unique=true)
	private String correo;

	public Employee() {
		
	}

	public Employee(int codigo, String nombre, String correo) {
		
		this.codigo = codigo;
		this.nombre = nombre;
		this.correo = correo;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}
	
	
	
	   
	   
	   
}
