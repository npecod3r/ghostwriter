package dev.portfolio.ghostwriter;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "decision_links", uniqueConstraints = @UniqueConstraint(name = "uq_decision_link", columnNames = {"source_id", "target_id"}))
class DecisionLink {
    @Id UUID id;
    @Column(name = "source_id", nullable = false) UUID sourceId;
    @Column(name = "target_id", nullable = false) UUID targetId;
    @Column(nullable = false, length = 400) String rationale;
    @Column(nullable = false) Instant createdAt;
    protected DecisionLink() {}
    DecisionLink(UUID sourceId, UUID targetId, String rationale) {
        if (sourceId.equals(targetId)) throw new IllegalArgumentException("A decision cannot link to itself");
        this.id = UUID.randomUUID(); this.sourceId = sourceId; this.targetId = targetId;
        this.rationale = rationale; this.createdAt = Instant.now();
    }
}
