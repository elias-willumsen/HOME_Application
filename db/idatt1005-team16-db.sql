

drop table if exists task;
drop table if exists user;
-- drop table if exists group;

create table user (
    user_id int primary key auto_increment,
    username varchar(255) not null,
    password varchar(255) not null,
    salt varbinary(255) not null
);

create table task_new (
    id int primary key auto_increment,
    user_id int,
    title varchar(255) not null,
    description text not null,
    due_date date not null,
    status varchar(255) not null,
    is_recurrent boolean not null,
    recurrence_interval int not null,
    task_difficulty int not null,
    estimated_time int not null,
    foreign key (user_id) references user(user_id)
);

create table task_backlog (
    id int primary key auto_increment,
    user_id int,
    title varchar(255) not null,
    description text not null,
    due_date date not null,
    status varchar(255) not null,
    is_recurrent boolean not null,
    recurrence_interval int not null,
    task_difficulty int not null,
    estimated_time int not null,
);

-- create table group (
--     id int primary key auto_increment,
--     name varchar(255) not null,
--     user_id int not null,
--     task_id int not null,
--     invite_code varchar(255) not null,
--     foreign key (user_id) references user(id),
--    foreign key (task_id) references task(id)
-- );

create table settings (
    user_id int not null,
    language varchar(100) not null,
    theme varchar(100) not null,
    font varchar (100) not null,
    font_size int not null,
    foreign key (user_id) references user(id)
);

CREATE TABLE task_swap_requests (
    id INT PRIMARY KEY AUTO_INCREMENT,
    task_id INT NOT NULL,
    requester_id INT NOT NULL,
    requested_user_id INT NOT NULL,
    FOREIGN KEY (task_id) REFERENCES task_new(id),
    FOREIGN KEY (requester_id) REFERENCES user(user_id),
    FOREIGN KEY (requested_user_id) REFERENCES user(user_id)
);

CREATE TABLE jvmruntime(
    id int AUTO_INCREMENT,
    runtime BIGINT NOT NULL
);


CREATE TABLE settings(
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    language VARCHAR(255) NOT NULL,
    dark_mode boolean NOT NULL,
    font VARCHAR(255) NOT NULL,
    font_size INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES user(user_id)
);