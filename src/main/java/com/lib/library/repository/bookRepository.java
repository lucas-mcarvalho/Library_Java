package com.lib.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lib.library.models.Book;

public interface bookRepository extends JpaRepository<Book, Long> {
}
