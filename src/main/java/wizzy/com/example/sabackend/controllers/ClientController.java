package wizzy.com.example.sabackend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wizzy.com.example.sabackend.entities.Client;
import wizzy.com.example.sabackend.services.ClientService;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
// pour recevoir des requetes des client ici c'est postman
@RestController
@RequestMapping(path = "client")
public class ClientController {
    private ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @ResponseStatus(value = HttpStatus.CREATED) // code de retour
    @PostMapping( consumes = APPLICATION_JSON_VALUE) // consumes veut dire consommer les données de type json
    public void create(@RequestBody Client client){
        this.clientService.create(client);

    }
    @ResponseStatus(value =  HttpStatus.OK)
    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public List<Client> search(){
        return this.clientService.search();
    }

    @GetMapping(path = "{id}", produces = APPLICATION_JSON_VALUE)
    public Client getClientById(@PathVariable int id){
       return this.clientService.getClientBYid(id);
    }
}
