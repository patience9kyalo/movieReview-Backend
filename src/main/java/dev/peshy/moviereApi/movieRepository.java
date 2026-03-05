package dev.peshy.moviereApi;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface movieRepository extends MongoRepository<movie, ObjectId> {
    Optional<movie> findMovieByImdbId(String ImdbId);
}
