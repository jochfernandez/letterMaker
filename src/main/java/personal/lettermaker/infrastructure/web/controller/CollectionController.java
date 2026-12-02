package personal.lettermaker.infrastructure.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import personal.lettermaker.application.dto.CollectionResponse;
import personal.lettermaker.application.dto.CreateCollectionRequest;
import personal.lettermaker.application.service.CollectionService;

import java.util.List;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    private final CollectionService collectionService;

    public CollectionController(CollectionService collectionService) {
        this.collectionService = collectionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CollectionResponse create(@Valid @RequestBody CreateCollectionRequest request) {
        return CollectionResponse.from(collectionService.create(request));
    }

    @GetMapping("/{id}")
    public CollectionResponse getById(@PathVariable String id) {
        return CollectionResponse.from(collectionService.getById(id));
    }

    @GetMapping
    public List<CollectionResponse> listByOwner(@RequestParam String ownerId) {
        return collectionService.listByOwner(ownerId).stream()
                .map(CollectionResponse::from)
                .toList();
    }

    @GetMapping("/for-recipient/{userId}")
    public List<CollectionResponse> listForRecipient(@PathVariable String userId) {
        return collectionService.listForRecipient(userId).stream()
                .map(CollectionResponse::from)
                .toList();
    }
}
