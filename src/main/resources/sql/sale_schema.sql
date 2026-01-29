CREATE TABLE IF NOT EXISTS Sale
(
    id               serial PRIMARY KEY UNIQUE NOT NULL,
    create_date_time timestamp
);


create type payment_status as enum ('UNPAID', 'PAID');








ALTER TABLE "order"
    ADD COLUMN id_sale int REFERENCES Sale(id);

delete from dish_order;


delete from "order";


insert into sale (id, create_date_time) values (1, now());

delete from "order";
insert into "order" (id, reference, creation_datetime, id_sale, status)
    values (1, '201', now(),1, 'PAID'),
           (2, '202', now(), 1, 'UNPAID');



