create table loans (
  id varchar(255) primary key,
  user_id varchar(255) not null,
  loan_number varchar(255) not null unique,
  principal_amount decimal(15,2) not null,
  interest_rate decimal(5,4) not null,
  term_months integer not null,
  status varchar(50) not null default 'ACTIVE',
  created_at timestamp not null,
  updated_at timestamp not null default current_timestamp
);

create table loan_payments (
  id varchar(255) primary key,
  loan_id varchar(255) not null,
  amount decimal(15,2) not null,
  principal_amount decimal(15,2) not null,
  interest_amount decimal(15,2) not null,
  payment_type varchar(50) not null,
  payment_date timestamp not null,
  status varchar(50) not null default 'COMPLETED',
  reference_number varchar(255),
  created_at timestamp not null,
  foreign key (loan_id) references loans(id)
);
