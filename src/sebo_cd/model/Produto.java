package sebo_cd.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Produto {
	
	int id;
	String artista;
	String album;
	int genero;
	int estado;
	
	public Produto(int id, String artista, String album, int genero, int estado) {
		this.id = id;
		this.artista = artista;
		this.album = album;
		this.genero = genero;
		this.estado = estado;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getArtista() {
		return artista;
	}

	public void setArtista(String artista) {
		this.artista = artista;
	}

	public String getAlbum() {
		return album;
	}

	public void setAlbum(String album) {
		this.album = album;
	}

	public int getGenero() {
		return genero;
	}

	public void setGenero(int genero) {
		this.genero = genero;
	}

	public int getEstado() {
		return estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}
	
	public void visualizar() {
		

		String genero = "";
		String estado = "";
		

		switch (this.genero) {
		case 1:
			genero = "POP";
			break;
		case 2:
			genero = "GOSPEL";
			break;
		case 3:
			genero = "FOLK POP";
			break;
		case 4:
			genero = "INDIE FOLK";
			break;
		case 5:
			genero = "K-POP";
			break;
		case 6:
			genero = "COUNTRY";
			break;
		case 7:
			genero = "INFANTIL";
			break;
		case 8:
			genero = "NACIONAL";
			break;
		default:
			genero = "Número Incorreto!";

		}
		
		switch (this.estado) {
		case 1:
			estado = "NOVO";
			break;
		case 2:
			estado = "SEMINOVO";
			break;
		case 3:
			estado = "USADO";
			break;
		default:
			estado = "Número Incorreto!";
		}
		
		System.out.println("*************************************");
		System.out.println("           DADOS DO PRODUTO          ");
		System.out.println("*************************************");
		System.out.printf("ID do Produto: %d%n", this.id);
		System.out.printf("Nome do Artista: %s%n", this.artista);
		System.out.printf("Nome do Álbum: %s%n", this.album);
		System.out.printf("Gênero: %s%n", genero);
		System.out.printf("Estado: %s%n", estado);
				
	}

}
