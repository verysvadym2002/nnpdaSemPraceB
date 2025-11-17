package com.example.tickets.dto;

import com.example.tickets.model.Attachment;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttachmentResponse {
    private Long id;
    private String fileName;
    private long size;

    public static AttachmentResponse fromEntity(Attachment a) {
        AttachmentResponse r = new AttachmentResponse();
        r.setId(a.getId());
        r.setFileName(a.getFileName());
        r.setSize(a.getSize());
        return r;
    }
}

