package com.klef.fsad.exam.fsadendsem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.fsadendsem.model.Movie;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Service
public class MovieService {

	@Autowired
	private EntityManager entityManager;

	@Transactional
	public String addMovie(Movie movie) {
		entityManager.persist(movie);
		return "Movie added successfully with ID: " + movie.getId();
	}

	@Transactional
	public String updateMovieNameAndStatus(int id, String name, String status) {
		String hql = "UPDATE Movie m SET m.name = ?1, m.status = ?2 WHERE m.id = ?3";
		int rowsUpdated = entityManager.createQuery(hql)
				.setParameter(1, name)
				.setParameter(2, status)
				.setParameter(3, id)
				.executeUpdate();

		if (rowsUpdated > 0) {
			return "Movie updated successfully. Rows affected: " + rowsUpdated;
		} else {
			return "Movie not found with ID: " + id;
		}
	}
}
