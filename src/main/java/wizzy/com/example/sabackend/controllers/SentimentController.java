package wizzy.com.example.sabackend.controllers;

import ch.qos.logback.classic.tyler.TylerConfiguratorBase;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wizzy.com.example.sabackend.entities.Sentiment;
import wizzy.com.example.sabackend.enums.TypeSentimentEnum;
import wizzy.com.example.sabackend.services.SentimentService;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "sentiment", produces = APPLICATION_JSON_VALUE)
public class SentimentController {
    private  SentimentService sentimentService;

    public SentimentController(SentimentService sentimentService) {
        this.sentimentService = sentimentService;
    }

    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public void create(@RequestBody Sentiment sentiment){
        this.sentimentService.create(sentiment);
    }

    @ResponseStatus(value =  HttpStatus.OK)
    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public @ResponseBody List<Sentiment> search(@RequestParam(required = false) TypeSentimentEnum type){
        return this.sentimentService.search(type);
    }

    @GetMapping(path = "{id}", produces = APPLICATION_JSON_VALUE)
    public Sentiment getSentimentById(@PathVariable int id){
        return this.sentimentService.getSentimentById(id);
    }

    @ResponseStatus(value = HttpStatus.ACCEPTED)
    @DeleteMapping(path = "{id}")
    public void deleteSentiment(@PathVariable int id){
        this.sentimentService.deleteSentiment(id);
    }

    @PutMapping(value = "{id}")
    public Sentiment update(@PathVariable int id, @RequestBody Sentiment sentiment){
        return this.sentimentService.update(id, sentiment);
    }
}
