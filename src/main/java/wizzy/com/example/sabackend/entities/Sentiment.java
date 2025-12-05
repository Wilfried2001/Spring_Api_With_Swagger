package wizzy.com.example.sabackend.entities;

import jakarta.persistence.*;
import wizzy.com.example.sabackend.enums.TypeSentimentEnum;

@Entity
public class Sentiment {
    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String texte;
    private TypeSentimentEnum type;
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "client_id")
    private Client client;

    public Sentiment(){
        super();
    }

    public Sentiment(String texte, TypeSentimentEnum type, Client client) {
        this.texte = texte;
        this.type = type;
        this.client = client;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public TypeSentimentEnum getType() {
        return type;
    }

    public void setType(TypeSentimentEnum type) {
        this.type = type;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
