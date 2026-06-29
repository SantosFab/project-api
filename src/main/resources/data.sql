create table if not exists production (
  id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
  name varchar(255) not null,
  description varchar(255) not null,
  price decimal(10, 2) not null,
  created_at timestamp default current_timestamp
);
