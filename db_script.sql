create database employee_db;
use employee_db;

create table employees(
id int auto_increment,
name varchar(50) not null,
email varchar(255) not null,
password varchar(30) not null,
salary decimal(8,2) not null,
position varchar(20) not null,
img varchar(500),
department_id int not null,
primary key(id)
);

create database department_db;
use department_db;

create table departments(
id int auto_increment,
name varchar(50) not null,
primary key(id)
);

select * from employees;
select * from departments;