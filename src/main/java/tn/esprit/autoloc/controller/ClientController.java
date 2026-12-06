package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@Tag(name = "Gestion De Clients", description = "CRUD")
@RestController
@AllArgsConstructor
public class ClientController {
    private final IClientService clientService;

    @Operation(summary = "afficher tous les clients")
    @GetMapping("/afficherTousClients")
    public List<Client> getAllClient(){
        return clientService.afficherAllClient();
    }

    @Operation(summary = "ajouter un client")
    @PostMapping("/ajouterClient")
    public Client ajouterClient(@RequestBody Client client){
        return clientService.ajouterClient(client);
    }

    @Operation(summary = "modifier un client")
    @PutMapping("/modifierclient")
    public Client modifierClient(@RequestBody Client client){
        return clientService.modifierClient(client);
    }

    @Operation(summary = "afficher un client par id")
    @GetMapping("/afficherClient/{id}")
    public Client afficheClient(@PathVariable Long id){
        return clientService.afficherClientById(id);
    }

    @Operation(summary = "supprimer un client par id")
    @DeleteMapping("/supprimerClient/{id}")
    public void supprimerClient(@PathVariable Long id){
        clientService.supprimerClient(id);
    }
}