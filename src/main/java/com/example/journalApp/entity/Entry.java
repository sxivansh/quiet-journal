package com.example.journalApp.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Data
@Document("journal_entries")
public class Entry {
    @Id private String id;
    @Indexed private String owner;
    private String title;
    private String content;
    private String mood;
    private Instant createdAt;
    private Instant updatedAt;
}
