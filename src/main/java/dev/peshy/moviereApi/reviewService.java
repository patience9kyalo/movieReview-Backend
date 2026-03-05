package dev.peshy.moviereApi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.mongodb.core.query.UpdateDefinition;
import org.springframework.stereotype.Service;

@Service
public class reviewService {
    @Autowired
    private reviewRepository reviewRepository;
    @Autowired
    private MongoTemplate mongoTemplate;

    public review createReview(String reviewBody, String ImdbId){
        review reviews = reviewRepository.insert(new review(reviewBody));

        mongoTemplate.update(movie.class)
                .matching(Criteria.where("ImdbId").is(ImdbId))
                .apply(new Update().push("reviewIds").value(reviews))
                .first();

        return reviews;
    }
}
