package personal.lettermaker.infrastructure.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import personal.lettermaker.application.dto.CardResponse;
import personal.lettermaker.application.dto.CreateCardRequest;
import personal.lettermaker.application.dto.RespondAppointmentRequest;
import personal.lettermaker.application.service.CardService;
import personal.lettermaker.application.service.CollectionService;
import personal.lettermaker.domain.model.Card;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CardController {

    private final CardService cardService;
    private final CollectionService collectionService;

    public CardController(CardService cardService, CollectionService collectionService) {
        this.cardService = cardService;
        this.collectionService = collectionService;
    }

    @PostMapping("/collections/{collectionId}/cards")
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse addCard(@PathVariable String collectionId, @Valid @RequestBody CreateCardRequest request) {
        return CardResponse.from(cardService.addCard(collectionId, request));
    }

    @GetMapping("/collections/{collectionId}/cards")
    public List<CardResponse> listByCollection(@PathVariable String collectionId) {
        return cardService.listByCollection(collectionId).stream()
                .map(CardResponse::from)
                .toList();
    }

    @GetMapping("/cards/{id}")
    public CardResponse getById(@PathVariable String id) {
        return CardResponse.from(cardService.getById(id));
    }

    @PostMapping("/cards/{cardId}/appointment/response")
    public CardResponse respondToAppointment(@PathVariable String cardId,
                                             @Valid @RequestBody RespondAppointmentRequest request) {
        return CardResponse.from(cardService.respondToAppointment(cardId, request.userId(), request.status()));
    }
}
