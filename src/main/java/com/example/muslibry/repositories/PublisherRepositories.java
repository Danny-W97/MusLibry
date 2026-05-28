package com.example.muslibry.repositories;

import com.example.muslibry.model.Publisher;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublisherRepositories extends CrudRepository<Publisher, Long> {
}
