package wizzy.com.example.sabackend.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import wizzy.com.example.sabackend.entities.Sentiment;
import wizzy.com.example.sabackend.enums.TypeSentimentEnum;

import java.util.List;

public interface SentimentRepository extends JpaRepository<Sentiment, Integer> {
    List<Sentiment> findByType(TypeSentimentEnum type);
}
