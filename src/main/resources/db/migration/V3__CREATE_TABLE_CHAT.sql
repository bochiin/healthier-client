create sequence chat_seq start with 1 increment by 1;
create sequence message_seq start with 1 increment by 1;

create table chat (id integer not null, doctor_id bigint, pacient_id bigint, primary key (id));
create table message (id bigint not null, message varchar(255), chat_id integer, user_sent_id bigint, primary key (id));

alter table if exists chat add constraint FK8567mthwr2ku4i7vxot90mkv8 foreign key (doctor_id) references users;
alter table if exists chat add constraint FKg9siw1egx581lwriw9n09n0vc foreign key (pacient_id) references users;
alter table if exists message add constraint FKmejd0ykokrbuekwwgd5a5xt8a foreign key (chat_id) references chat;
alter table if exists message add constraint FKp73hbtm4w4yya0s0nx0e9d4v6 foreign key (user_sent_id) references users;
