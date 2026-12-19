package dev.portfolio.ghostwriter;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

interface DecisionRepository extends JpaRepository<Decision, UUID> {
    boolean existsByKey(String key);
    @Query("select d from Decision d where lower(d.title) like lower(concat('%', :query, '%')) or lower(d.context) like lower(concat('%', :query, '%')) or lower(d.decision) like lower(concat('%', :query, '%')) or lower(d.key) like lower(concat('%', :query, '%')) order by d.decidedAt desc")
    List<Decision> search(String query);
    List<Decision> findAllByOrderByDecidedAtDesc();
}
