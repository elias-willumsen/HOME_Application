
drop database if exists task_manager;

drop table if exists task;
drop table if exists user;
-- drop table if exists group;

create table user (
    id int primary key auto_increment,
    username varchar(255) not null,
    password varchar(255) not null,
    salt varchar(255) not null
);

create table task (
    id int primary key auto_increment,
    user_id int,
    title varchar(255) not null,
    description text not null,
    due_date date not null,
    status varchar(255) not null,
    is_recurrent boolean not null,
    recurrence_interval int not null,
    created_at timestamp not null,
    updated_at timestamp not null,
    foreign key (user_id) references user(id)
);

-- create table group (
--     id int primary key auto_increment,
--     name varchar(255) not null,
--     user_id int not null,
--     task_id int not null,
--     invite_code varchar(255) not null,
--     foreign key (user_id) references user(id),
--    foreign key (task_id) references task(id)
--);

create table settings (
    user_id int not null,
    language varchar(100) not null,
    theme varchar(100) not null,
    font varchar (100) not null,
    font_size int not null,
    foreign key (user_id) references user(id)
);