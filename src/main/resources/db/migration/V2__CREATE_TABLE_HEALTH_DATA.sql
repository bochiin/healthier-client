create sequence heart_beat_seq start with 1 increment by 50;
create table heart_beat (id bigint not null, date timestamp(6) not null, user_id bigint, primary key (id));
alter table if exists heart_beat add constraint FK7g9bccuraapxt5rhy1goodf9v foreign key (user_id) references users;

