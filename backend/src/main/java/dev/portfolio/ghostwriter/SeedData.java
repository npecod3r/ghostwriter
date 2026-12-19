package dev.portfolio.ghostwriter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
class SeedData {
    @Bean CommandLineRunner seedDecisions(JdbcTemplate jdbc) {
        return args -> {
            Integer count = jdbc.queryForObject("select count(*) from decisions", Integer.class);
            if (count != null && count > 0) return;
            jdbc.update("insert into decisions(id,key,title,category,context,decision,consequences,status,decided_at,updated_at,version) values (gen_random_uuid(),'ADR-024','Why we chose Kafka','Messaging','Our services need asynchronous communication with replayable history.','Use Kafka for durable event streams.','Adds broker operations and consumer lag monitoring; enables replay and decoupling.','ACCEPTED',now() - interval '7 days',now() - interval '7 days',0)");
            jdbc.update("insert into decisions(id,key,title,category,context,decision,consequences,status,decided_at,updated_at,version) values (gen_random_uuid(),'ADR-023','PostgreSQL as the system of record','Data','We need transactions, relational constraints and a clear source of truth.','Use PostgreSQL for domain data.','Strong transactional guarantees; schema changes need migrations.','ACCEPTED',now() - interval '14 days',now() - interval '14 days',0)");
            jdbc.update("insert into decision_links(id,source_id,target_id,rationale,created_at) select gen_random_uuid(),a.id,b.id,'Kafka events carry references to durable PostgreSQL records.',now() from decisions a, decisions b where a.key='ADR-024' and b.key='ADR-023'");
        };
    }
}
