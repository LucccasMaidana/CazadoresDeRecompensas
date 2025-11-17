package ar.edu.unlam.pb2.sistemaGestion;

public class Profugo {
	
	private Integer nivelInocencia = 0;
	private Integer nivelHabilidad = 0;
	private Boolean esNervioso = false;
	
	
	
	public Profugo() {
		
		this.nivelInocencia = (int) (Math.random() * 100 + 1);
		
		this.nivelHabilidad = (int) (Math.random() * 100 + 1);
		
		Integer auxiliar = (int) (Math.random() * 10 + 1);
		if (auxiliar % 2 == 0) esNervioso = true;
	}
	
	
	
	public Integer getNivelInocencia() {
		return nivelInocencia;
	}
	public Integer getNivelHabilidad() {
		return nivelHabilidad;
	}
	public Boolean getEsNervioso() {
		return esNervioso;
	}
	
}
