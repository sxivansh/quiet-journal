package com.example.journalApp.controller;

import com.example.journalApp.controller.Requests.EntryRequest;
import com.example.journalApp.entity.Entry;
import com.example.journalApp.service.EntryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/entries")
public class EntryController {
    private final EntryService service;

    public EntryController(EntryService service) {
        this.service = service;
    }

    @GetMapping
    public List<Entry> list(Principal user) {
        return service.list(user.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entry create(Principal user, @Valid @RequestBody EntryRequest body) {
        return service.create(user.getName(), body);
    }

    @PutMapping("/{id}")
    public Entry update(Principal user, @PathVariable String id, @Valid @RequestBody EntryRequest body) {
        return service.update(user.getName(), id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(Principal user, @PathVariable String id) {
        service.delete(user.getName(), id);
    }
}
