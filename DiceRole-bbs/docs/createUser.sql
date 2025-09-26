drop user DiceRoleBBS cascade;

create user DiceRoleBBS
identified by WishYourLuck
default tablespace users
temporary tablespace temp
quota unlimited on users;

grant create session, create table, create sequence to DiceRoleBBS;