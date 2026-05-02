package com.klef.fsad.exam.fsadendsem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.fsadendsem.model.Movie;
import com.klef.fsad.exam.fsadendsem.service.MovieService;

@RestController
public class MovieController {

	@Autowired
	private MovieService movieService;

	@PostMapping("/addmovie")
	public String addMovie(@RequestBody Movie movie) {
		return movieService.addMovie(movie);
	}

	@PutMapping("/updatemovie/{id}/{name}/{status}")
	public String updateMovie(@PathVariable int id,
			@PathVariable String name,
			@PathVariable String status) {
		return movieService.updateMovieNameAndStatus(id, name, status);
	}
}
