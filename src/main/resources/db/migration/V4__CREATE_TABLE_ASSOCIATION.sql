create sequence association_doctor_patient_seq start with 1 increment by 1;
create table association_doctor_patient (id bigint not null, ass_doctor_id bigint, ass_patient_id bigint, primary key (id));
alter table if exists association_doctor_patient add constraint FKsv97hyu3w4ral8fixigaqxh1p foreign key (ass_doctor_id) references doctors;
alter table if exists association_doctor_patient add constraint FKlury1kfv9fjg58bl0um1t7lec foreign key (ass_patient_id) references patients;
