alter table if exists category add column type varchar(255) not null check (type in ('OXQUIZ','BOARD')) default 'OXQUIZ';
ALTER TABLE category ALTER COLUMN type DROP DEFAULT;