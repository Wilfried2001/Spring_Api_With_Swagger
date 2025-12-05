package wizzy.com.example.sabackend.services;

import org.springframework.stereotype.Service;
import wizzy.com.example.sabackend.entities.Client;
import wizzy.com.example.sabackend.entities.Sentiment;
import wizzy.com.example.sabackend.enums.TypeSentimentEnum;
import wizzy.com.example.sabackend.repositorys.SentimentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SentimentService {
    private ClientService clientService;
    private  SentimentRepository sentimentRepository;

    public SentimentService(ClientService clientService, SentimentRepository sentimentRepository) {
        this.clientService = clientService;
        this.sentimentRepository = sentimentRepository;
    }

    public void create (Sentiment sentiment){
        Client client = this.clientService.readOrCreate(sentiment.getClient());
        sentiment.setClient(client);
        if (sentiment.getTexte().contains("pas")) {
            sentiment.setType(TypeSentimentEnum.NEGATIF);
        }else {
            sentiment.setType(TypeSentimentEnum.POSITIF);
        }
        this.sentimentRepository.save(sentiment);
    }

    public List<Sentiment> search(TypeSentimentEnum type) {
        if (type == null) {
            return this.sentimentRepository.findAll();
        } else {
            return this.sentimentRepository.findByType(type);
        }

    }

    public Sentiment getSentimentById(int id) {
        Optional<Sentiment> optionalSentiment = this.sentimentRepository.findById(id);
        return optionalSentiment.orElse(null);
    }

    public void deleteSentiment(int id) {
         this.sentimentRepository.deleteById(id);
    }

    public Sentiment update(int id, Sentiment sentiment) {
       Optional<Sentiment> optionalSentiment =  this.sentimentRepository.findById(id);
       if (optionalSentiment.isPresent()) {
           return optionalSentiment.get();
       } else {
           return null;
       }
    }
}
