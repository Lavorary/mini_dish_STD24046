CREATE TABLE IF NOT EXISTS Sale
(
    id               serial PRIMARY KEY UNIQUE NOT NULL,
    create_date_time timestamp
);


create type payment_status as enum ('UNPAID', 'PAID');

ALTER TABLE "order"
    ADD COLUMN status payment_status NOT NULL default 'UNPAID' ;

ALTER TABLE "order"
    ADD COLUMN id_sale int REFERENCES Sale(id);




