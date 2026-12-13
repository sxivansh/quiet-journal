package com.example.journalApp.repository;

import com.example.journalApp.entity.Entry;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

/** Every query includes the owner, so one user can never reach another user's entry. */
public interface EntryRepository extends MongoRepository<Entry, String> {
    List<Entry> findByOwnerOrderByCreatedAtDesc(String owner);
    Optional<Entry> findByIdAndOwner(String id, String owner);
    long countByOwner(String owner);
}
