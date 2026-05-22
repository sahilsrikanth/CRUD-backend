package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tweets")
@CrossOrigin(origins = "http://localhost:4200")
public class TweetController {

    private final TweetRepository repository;

    public TweetController(TweetRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Tweet> listTweets() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tweet createTweet(@RequestBody Tweet tweet) {
        if (tweet.getAuthor() == null || tweet.getAuthor().isBlank()) {
            tweet.setAuthor("anonymous");
        }
        return repository.save(tweet);
    }

    @PutMapping("/{id}")
    public Tweet updateTweet(@PathVariable Long id, @RequestBody Tweet tweet) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setContent(tweet.getContent());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new TweetNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTweet(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

@ResponseStatus(HttpStatus.NOT_FOUND)
class TweetNotFoundException extends RuntimeException {
    public TweetNotFoundException(Long id) {
        super("Tweet not found: " + id);
    }
}
