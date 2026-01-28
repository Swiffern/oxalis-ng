
drop table if exists raw_stats;


/**
 * Creates the table to hold the raw statistics, which everybody needs.
 */
create table if not exists raw_stats(
                                        id integer auto_increment primary key,
                                        timestamp timestamp not null default current_timestamp,
                                        sending_provider_id varchar(50) not null,
    receiving_provider_id varchar(50) not null,
    document_id varchar(255) not null,
    process_id varchar(255),
    transport_protocol varchar(255),
    direction varchar(8),
    sending_end_user varchar(50) not null,
    receiving_end_user varchar(50) not null,
    sending_end_user_country_code varchar(10) not null,
    receiving_end_user_contry_code varchar(10)
    CONSTRAINT unique_direction_stats check(direction in ('IN','OUT'))
    );

