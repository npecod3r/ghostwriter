package dev.portfolio.ghostwriter;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class DecisionService {
    record CreateRequest(String key, String title, String category, String context, String decision, String consequences, Decision.Status status) {}
    record LinkRequest(UUID targetId, String rationale) {}
    private final DecisionRepository decisions;
    private final DecisionLinkRepository links;
    DecisionService(DecisionRepository decisions, DecisionLinkRepository links) { this.decisions = decisions; this.links = links; }
    List<Decision> list(String query) { return query == null || query.isBlank() ? decisions.findAllByOrderByDecidedAtDesc() : decisions.search(query.trim()); }
    Decision get(UUID id) { return decisions.findById(id).orElseThrow(() -> new IllegalArgumentException("Decision not found")); }
    List<DecisionLink> links(UUID id) { get(id); return links.findAllBySourceIdOrTargetId(id, id); }
    @Transactional Decision create(CreateRequest request) {
        if (request.key() == null || !request.key().matches("ADR-[0-9]{3,6}")) throw new IllegalArgumentException("Key must look like ADR-024");
        if (decisions.existsByKey(request.key())) throw new IllegalArgumentException("Decision key already exists: " + request.key());
        return decisions.save(new Decision(request.key(), required(request.title(), "title"), required(request.category(), "category"),
                required(request.context(), "context"), required(request.decision(), "decision"), required(request.consequences(), "consequences"),
                request.status() == null ? Decision.Status.PROPOSED : request.status()));
    }
    @Transactional Decision updateStatus(UUID id, Decision.Status status) {
        Decision decision = get(id); decision.status = status; decision.updatedAt = java.time.Instant.now(); return decision;
    }
    @Transactional DecisionLink link(UUID source, LinkRequest request) {
        get(source); get(request.targetId());
        return links.save(new DecisionLink(source, request.targetId(), required(request.rationale(), "rationale")));
    }
    private String required(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " is required");
        return value.trim();
    }
}
