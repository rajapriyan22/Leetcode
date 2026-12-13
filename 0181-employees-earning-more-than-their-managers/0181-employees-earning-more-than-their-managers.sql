# Write your MySQL query statement below
select e.name as Employee
from Employee e
join Employee w
on e.managerId=w.id
where e.salary>w.salary;