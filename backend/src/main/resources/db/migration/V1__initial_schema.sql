create table decisions (
  id uuid primary key,
  key varchar(24) not null unique,
  title varchar(240) not null,
  category varchar(60) not null,
  context text not null,
  decision text not null,
  consequences text not null,
  status varchar(20) not null,
  decided_at timestamptz not null,
  updated_at timestamptz not null,
  version bigint not null default 0,
  constraint ck_decision_status check (status in ('PROPOSED','ACCEPTED','SUPERSEDED','REJECTED'))
);
create index idx_decision_date on decisions(decided_at desc);
create table decision_links (
  id uuid primary key,
  source_id uuid not null references decisions(id),
  target_id uuid not null references decisions(id),
  rationale varchar(400) not null,
  created_at timestamptz not null,
  constraint uq_decision_link unique(source_id,target_id),
  constraint ck_decision_link_distinct check(source_id <> target_id)
);
