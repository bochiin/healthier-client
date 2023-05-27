create sequence data_health_seq start with 1 increment by 1;

create table data_health (dth_id bigint not null, dth_date timestamp(6) not null, dth_ptn_usr_id bigint not null, primary key (dth_id));
create table weights (wgt_kilograms Decimal(3,2), dth_id bigint not null, dth_ptn_usr_id bigint, primary key (dth_id));
create table ecg (ecg_rate numeric(2,8), ecg_time time, ecg_dth_id bigint not null, dth_ptn_usr_id bigint, primary key (ecg_dth_id));
create table sleep_periods (slp_date_end timestamp(6) not null, slp_date_start timestamp(6) not null, dth_id bigint not null, dth_ptn_usr_id bigint, primary key (dth_id));

alter table if exists data_health add constraint FKhuep942eqx1xsx2ytifl6uox0 foreign key (dth_ptn_usr_id) references patients;
alter table if exists ecg add constraint FK22wti2qd43wrht3yvi4a0gw3p foreign key (ecg_dth_id) references data_health;
alter table if exists sleep_periods add constraint FK6016n4l39cejn5b1x6ix3f6lg foreign key (dth_id) references data_health;
alter table if exists weights add constraint FKqhm4l4iw41eynf9mem0c5jlg7 foreign key (dth_id) references data_health;

