create sequence data_health_seq start with 1 increment by 1;

create table data_health (dth_id bigint not null, dth_date timestamp(6) not null, dth_ptn_usr_id bigint not null, primary key (dth_id));
create table weights (wgt_kilograms Decimal(3,2) not null, wgt_dth_id bigint not null, dth_ptn_usr_id bigint, primary key (wgt_dth_id));
create table ecg (ecg_rate numeric(10,8) not null, ecg_time time not null, ecg_dth_id bigint not null, dth_ptn_usr_id bigint, primary key (ecg_dth_id));
create table sleep_periods (slp_date_end timestamp(6) not null, slp_date_start timestamp(6) not null, slp_dth_id bigint not null, dth_ptn_usr_id bigint, primary key (slp_dth_id));

alter table if exists data_health add constraint FKhuep942eqx1xsx2ytifl6uox0 foreign key (dth_ptn_usr_id) references patients;
alter table if exists ecg add constraint FK22wti2qd43wrht3yvi4a0gw3p foreign key (ecg_dth_id) references data_health;
alter table if exists sleep_periods add constraint FK3um50kc2fuu6v88p7ks4qgtuq foreign key (slp_dth_id) references data_health;
alter table if exists weights add constraint FK3g1qcd6wvgselarotl0rfouib foreign key (wgt_dth_id) references data_health;

