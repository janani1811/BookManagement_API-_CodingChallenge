package com.hexaware.codingchallenge.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.codingchallenge.Entity.Book;

public interface BookRepository extends JpaRepository <Book, String>
{
	
}