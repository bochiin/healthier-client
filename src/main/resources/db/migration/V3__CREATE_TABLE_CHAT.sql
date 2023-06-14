create sequence chat_seq start with 1 increment by 1;
create sequence message_seq start with 1 increment by 1;

create table chats (id integer not null, cht_doctor_id bigint, cht_patient_id bigint, primary key (id));
create table messages (id bigint not null, msg_content varchar(255), msg_time_sent timestamp(6), msg_cht_id integer, msg_usr_sent_id bigint, primary key (id));

alter table if exists chats add constraint FKhlpxd6g4h1la9oc1xevhiacd6 foreign key (cht_doctor_id) references users;
alter table if exists chats add constraint FK70lax2jo3uqlvwxq6ft4b0afe foreign key (cht_patient_id) references users;
alter table if exists messages add constraint FKpcv1w2bxdp2s4aurv1n4jsdlu foreign key (msg_cht_id) references chats;
alter table if exists messages add constraint FKsgb8cblqil1vvgh3eq7fqv5xf foreign key (msg_usr_sent_id) references users;