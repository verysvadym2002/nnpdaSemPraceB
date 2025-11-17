
package com.example.tickets.es;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import java.time.Instant;
@Document(indexName = "tickets")
public class TicketDocument {
    @Id private String id;
    @Field(type = FieldType.Long) private Long ticketId;
    @Field(type = FieldType.Text) private String title;
    @Field(type = FieldType.Text) private String description;
    @Field(type = FieldType.Keyword) private String state;
    @Field(type = FieldType.Keyword) private String priority;
    @Field(type = FieldType.Keyword) private String type;
    @Field(type = FieldType.Long) private Long projectId;
    @Field(type = FieldType.Long) private Long assigneeId;
    @Field(type = FieldType.Keyword) private String assigneeUsername;
    @Field(type = FieldType.Date) private Instant updatedAt;
    // getters/setters omitted for brevity (use lombok in real project)
}
