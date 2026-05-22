package cibertec.pe.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="tbl_Sucursal")
public class Sucursal {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="cod_Sucursal")
	
	private int codigo;
	
	
	@Column(name="nom_Sucursal")
    private String nombre;
	

	@OneToOne
	@JoinColumn(
			name="cod_Persona",
			referencedColumnName="cod_Persona"		
			)
	
	
	private Employee emp;


	public Sucursal() {
		
	}


	public Sucursal(int codigo, String nombre, Employee emp) {
		
		this.codigo = codigo;
		this.nombre = nombre;
		this.emp = emp;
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


	public Employee getEmp() {
		return emp;
	}


	public void setEmp(Employee emp) {
		this.emp = emp;
	}
	
	
	
	

}
