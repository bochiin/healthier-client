create sequence users_seq start with 1 increment by 1;
create table users (id bigint not null, email varchar(255), name varchar(255), password varchar(255), surname varchar(255), primary key (id));
