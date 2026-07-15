drop table bbs;

drop sequence seq_bbs;

create sequence seq_bbs
increment by 1
start with 1;

create table bbs(
	seq integer default nextval('seq_bbs') primary key,
	id varchar(50) not null, 
	
	ref decimal(8) not null,
	step decimal(8) not null,
	depth decimal(8) not null,
	
	title varchar(200) not null,
	content varchar(4000) not null,
	wdate timestamp not null, 
	
	del decimal(1) not null,
	readcount decimal(8) not null		
);

alter table bbs
add
foreign key(id) references member(id);

-- bbswrite

insert into bbs(id, ref, step, depth, title, content, 
				wdate, del, readcount)
value('', (select coalesce(max(ref), 0)+1 form bbs), 0, 0, 
             '', '', now(), 0, 0)
-- coalesce(컬럼, 값) -> 컬림이 null일 경우, 값을 대입        


select *
from bbs;

