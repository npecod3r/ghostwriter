package dev.portfolio.ghostwriter;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "decisions", indexes = @Index(name = "idx_decision_date", columnList = "decided_at"))
class Decision {
    enum Status { PROPOSED, ACCEPTED, SUPERSEDED, REJECTED }
    @Id UUID id;
    @Column(nullable = false, unique = true, length = 24) String key;
    @Column(nullable = false, length = 240) String title;
    @Column(nullable = false, length = 60) String category;
    @Column(nullable = false, columnDefinition = "text") String context;
    @Column(nullable = false, columnDefinition = "text") String decision;
    @Column(nullable = false, columnDefinition = "text") String consequences;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) Status status;
    @Column(nullable = false) Instant decidedAt;
    @Column(nullable = false) Instant updatedAt;
    @Version long version;
    protected Decision() {}
    Decision(String key, String title, String category, String context, String decision, String consequences, Status status) {
        this.id = UUID.randomUUID(); this.key = key; this.title = title; this.category = category;
        this.context = context; this.decision = decision; this.consequences = consequences; this.status = status;
        this.decidedAt = Instant.now(); this.updatedAt = this.decidedAt;
    }
}
