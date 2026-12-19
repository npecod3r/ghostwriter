package dev.portfolio.ghostwriter;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface DecisionLinkRepository extends JpaRepository<DecisionLink, UUID> {
    List<DecisionLink> findAllBySourceIdOrTargetId(UUID sourceId, UUID targetId);
}
