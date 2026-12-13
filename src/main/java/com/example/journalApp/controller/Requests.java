package com.example.journalApp.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Request bodies. Clients can only set these fields, never ids or owners. */
public final class Requests {
    private Requests() {}

    public record Register(
            @NotNull @Pattern(regexp = "[a-zA-Z0-9_]{3,30}", message = "use 3-30 letters, digits or _") String username,
            @NotNull @Size(min = 8, max = 64, message = "use 8-64 characters") String password) {}

    public record EntryRequest(
            @NotBlank @Size(max = 120) String title,
            @NotNull @Size(max = 20000) String content,
            @Size(max = 20) String mood) {}
}
