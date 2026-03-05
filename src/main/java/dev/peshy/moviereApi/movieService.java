package dev.peshy.moviereApi;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class movieService {
    @Autowired //lets the framework know that we want it to instantiate the movieRepository class for us
    private movieRepository movieRepository;

    public List<movie> allMovies(){
        return movieRepository.findAll();

    }

    public Optional<movie> singleMovie(String ImdbId){
        return movieRepository.findMovieByImdbId(ImdbId);
    }
}
