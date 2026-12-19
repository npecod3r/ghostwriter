package dev.portfolio.ghostwriter;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/decisions")
class DecisionController {
    record StatusRequest(Decision.Status status) {}
    private final DecisionService service;
    DecisionController(DecisionService service) { this.service = service; }
    @GetMapping List<Decision> list(@RequestParam(required = false) String q) { return service.list(q); }
    @GetMapping("/{id}") Decision get(@PathVariable UUID id) { return service.get(id); }
    @GetMapping("/{id}/links") List<DecisionLink> links(@PathVariable UUID id) { return service.links(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) Decision create(@RequestBody DecisionService.CreateRequest request) { return service.create(request); }
    @PatchMapping("/{id}/status") Decision updateStatus(@PathVariable UUID id, @RequestBody StatusRequest request) { return service.updateStatus(id, request.status()); }
    @PostMapping("/{id}/links") @ResponseStatus(HttpStatus.CREATED) DecisionLink link(@PathVariable UUID id, @RequestBody DecisionService.LinkRequest request) { return service.link(id, request); }
    @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String, String> invalid(IllegalArgumentException error) { return Map.of("error", error.getMessage()); }
}
