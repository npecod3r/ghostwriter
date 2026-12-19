package dev.portfolio.ghostwriter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class DecisionServiceTest {
    private final DecisionRepository decisions = mock(DecisionRepository.class);
    private final DecisionLinkRepository links = mock(DecisionLinkRepository.class);
    private final DecisionService service = new DecisionService(decisions, links);

    @Test void requiresStableAdrKeyAndUsefulContent() {
        var request = new DecisionService.CreateRequest("x", "Title", "Platform", "Context", "Decision", "Impact", Decision.Status.ACCEPTED);
        assertThatThrownBy(() -> service.create(request)).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ADR-024");
    }

    @Test void createsAcceptedDecision() {
        when(decisions.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        Decision decision = service.create(new DecisionService.CreateRequest("ADR-024", "Kafka", "Messaging", "Context", "Use Kafka", "Operate a broker", Decision.Status.ACCEPTED));
        assertThat(decision.id).isNotNull();
        assertThat(decision.status).isEqualTo(Decision.Status.ACCEPTED);
    }

    @Test void refusesSelfLinks() {
        UUID id = UUID.randomUUID();
        Decision decision = new Decision("ADR-024", "Kafka", "Messaging", "Context", "Use Kafka", "Operate a broker", Decision.Status.ACCEPTED);
        when(decisions.findById(id)).thenReturn(Optional.of(decision));
        assertThatThrownBy(() -> service.link(id, new DecisionService.LinkRequest(id, "Related")))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("itself");
    }
}
