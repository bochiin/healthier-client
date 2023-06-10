create sequence users_seq start with 1 increment by 1;

create table users (usr_id bigint not null, usr_email varchar(255) not null, usr_ativo boolean not null, usr_name varchar(15) not null, usr_password varchar(255) not null, usr_surname varchar(50) not null, usr_type varchar(255) not null, primary key (usr_id));
create table doctors (dtr_crm varchar(15) not null, dtr_usr_id bigint not null, primary key (dtr_usr_id));
create table patients (ptn_dt_birth date not null, ptn_gender varchar(4) not null, ptn_height numeric(3,2), ptn_usr_id bigint not null, primary key (ptn_usr_id));
create table administrators (adm_usr_id bigint not null, primary key (adm_usr_id));

alter table if exists doctors add constraint FKbdbb9jt9q34gwnyqqquc6im0y foreign key (dtr_usr_id) references users;
alter table if exists patients add constraint FKrobsa791k3xyuffe74bsv4uqb foreign key (ptn_usr_id) references users;
alter table if exists administrators add constraint FK9tsta1vn2l6kdoynbu45jpaam foreign key (adm_usr_id) references users;
