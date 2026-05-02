package com.klef.fsad.exam.fsadendsem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "movie_table")
public class Movie {

	@Id
	@Column(name = "movie_id")
	private int id;

	@Column(name = "movie_name", length = 100)
	private String name;

	@Column(name = "movie_status", length = 50)
	private String status;

	public Movie() {
	}

	public Movie(int id, String name, String status) {
		this.id = id;
		this.name = name;
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Movie [id=" + id + ", name=" + name + ", status=" + status + "]";
	}
}
