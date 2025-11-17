package com.example.tickets.dto;

import com.example.tickets.model.Comment;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CommentResponse {
    private Long id;
    private String text;
    private String author;
    private String createdAt;

    public static CommentResponse fromEntity(Comment c) {
        CommentResponse r = new CommentResponse();
        r.setId(c.getId());
        r.setText(c.getText());
        r.setAuthor(c.getAuthor().getUsername());
        r.setCreatedAt(c.getCreatedAt().toString());
        return r;
    }
}


