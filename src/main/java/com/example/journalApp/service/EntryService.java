package com.example.journalApp.service;

import com.example.journalApp.controller.Requests.EntryRequest;
import com.example.journalApp.entity.Entry;
import com.example.journalApp.repository.EntryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.List;

@Service
public class EntryService {
    private static final int MAX_ENTRIES = 500;
    private final EntryRepository entries;

    public EntryService(EntryRepository entries) {
        this.entries = entries;
    }

    public List<Entry> list(String owner) {
        return entries.findByOwnerOrderByCreatedAtDesc(owner);
    }

    public Entry create(String owner, EntryRequest body) {
        if (entries.countByOwner(owner) >= MAX_ENTRIES) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Entry limit reached");
        }
        Entry entry = new Entry();
        entry.setOwner(owner);
        entry.setCreatedAt(Instant.now());
        return save(entry, body);
    }

    public Entry update(String owner, String id, EntryRequest body) {
        return save(find(owner, id), body);
    }

    public void delete(String owner, String id) {
        entries.delete(find(owner, id));
    }

    private Entry find(String owner, String id) {
        return entries.findByIdAndOwner(id, owner)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entry not found"));
    }

    private Entry save(Entry entry, EntryRequest body) {
        entry.setTitle(body.title());
        entry.setContent(body.content());
        entry.setMood(body.mood());
        entry.setUpdatedAt(Instant.now());
        return entries.save(entry);
    }
}
