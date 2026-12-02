package tema4.modelo.javabean;

import java.util.Objects;

public class Vehiculo {
	
	private int id;
	private String marca;
	private String modelo;
	private double precioPorDia;
	private boolean alquilado;
	
	
	public Vehiculo(int id, String marca, String modelo, double precioPorDia, boolean alquilado) {
		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.precioPorDia = precioPorDia;
		this.alquilado = false;
	}
	
	public Vehiculo() {
		super();
	}
	
	//geters y setters 
	
	
	public int getId() {
		return this.id;
	}
	
	public void setId(int id) {
		this.id=id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecioPorDia() {
		return precioPorDia;
	}

	public void setPrecioPorDia(double precioPorDia) {
		this.precioPorDia = precioPorDia;
	}

	public boolean isAlquilado() {
		return alquilado;
	}

	public void setAlquilado(boolean alquilado) {
		this.alquilado = alquilado;
	}

	public double calcularCOstoAlquiler(int dias) {
		return (dias*this.precioPorDia);
	}

	@Override
	public int hashCode() {
		return Objects.hash(Boolean.valueOf(alquilado), Integer.valueOf(id), marca, modelo,
				Double.valueOf(precioPorDia));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Vehiculo))
			return false;
		Vehiculo other = (Vehiculo) obj;
		return alquilado == other.alquilado && id == other.id && Objects.equals(marca, other.marca)
				&& Objects.equals(modelo, other.modelo)
				&& Double.doubleToLongBits(precioPorDia) == Double.doubleToLongBits(other.precioPorDia);
	}

	@Override
	public String toString() {
		return "Vehiculo [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", precioPorDia=" + precioPorDia
				+ ", alquilado=" + alquilado + "]";
	}
	
	
	
	
	
	
}
