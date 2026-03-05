package dev.peshy.moviereApi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.List;

@Document(collection = "movies")//this document annotation will let the framework know that ths class represents each document in the movies collection.
@Data //takes care of getters and setters
@AllArgsConstructor //annotation for creating a constructor
@NoArgsConstructor // an annotation that takes no arguments

public class movie {
    @Id
    private ObjectId id;
    private String title;
    private String imdbId;
    private String releaseDate;
    private String trailerLink;
    private String poster;
    private List<String> genres;
    private List<String> backdrops;
    @DocumentReference//this will cause the database to store only the ids of the reviews and the reviews will be in a separate collection, this is called manual reference relationship
    private List<review>reviewIds;


}
