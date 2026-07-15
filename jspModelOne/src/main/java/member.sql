drop table member; -- 삭제

create table member( --생성
 	id varchar(50) primary key,
 	pw varchar(50) not null,
 	name varchar(50) not null,
 	email varchar(50) unique,
 	auth int

); 

select count(*)
from member
where id= 'abc';

select * from member;
