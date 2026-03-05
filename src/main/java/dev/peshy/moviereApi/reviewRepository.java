package dev.peshy.moviereApi;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface reviewRepository extends MongoRepository<review, ObjectId> {
}
