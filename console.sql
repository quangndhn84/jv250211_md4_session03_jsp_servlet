create database JSP_Servlet_db;
use JSP_Servlet_db;
create table category(
    catalog_id int primary key auto_increment,
    catalog_name varchar(100) not null unique,
    catalog_description text,
    catalog_status bit
);
DELIMITER &&
create procedure find_all_categories()
begin
    select * from category;
end &&
DELIMITER &&
DELIMITER &&
create procedure create_category(
    name_in varchar(100),
    des_in text,
    status_in bit
)
begin
    insert into category(catalog_name, catalog_description, catalog_status)
        values (name_in,des_in,status_in);
end &&
DELIMITER &&

DELIMITER &&
create procedure find_catalog_by_id(
    id_in int
)
begin
    select * from category where catalog_id = id_in;
end &&
create procedure update_category(
    id_in int,
    name_in varchar(100),
    des_in text,
    status_in bit
)
begin
    update category
        set catalog_name = name_in,
            catalog_description = des_in,
            catalog_status = status_in
    where catalog_id = id_in;
end &&
DELIMITER &&

DELIMITER &&
create procedure delete_category(id_in int)
begin
    delete from category
        where catalog_id = id_in;
end &&
DELIMITER &&