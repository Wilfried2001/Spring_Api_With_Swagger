package wizzy.com.example.sabackend.services;

import org.springframework.stereotype.Service;
import wizzy.com.example.sabackend.entities.Client;
import wizzy.com.example.sabackend.repositorys.ClientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private  ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void create(Client client){ // Pas besoin du @RequestBody ici il est nécéssaire dans le controller pour mapper les données json et spring va prendre ce json la et le transformé en objet java que l'on peut manipuler
        Client clientdansLaBdd =  this.clientRepository.findByEmail(client.getEmail());
        if (clientdansLaBdd != null){
            throw new RuntimeException("Cet email existe déja");
        }
        this.clientRepository.save(client);
    }
    public List<Client> search(){
        return this.clientRepository.findAll();
    }
    public Client getClientBYid(int id){
         Optional<Client> optionalClient =  this.clientRepository.findById(id);
        return optionalClient.orElse(null);
    }

    public Client readOrCreate(Client clientAcreer) {
        Client clientdansLaBdd =  this.clientRepository.findByEmail(clientAcreer.getEmail());
        if (clientdansLaBdd == null){
            clientdansLaBdd = this.clientRepository.save(clientAcreer);
        }
        return clientdansLaBdd;
    }
}
