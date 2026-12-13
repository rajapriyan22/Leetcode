# Write your MySQL query statement below
delete p
from Person p
join Person u
on u.email=p.email and p.id>u.id
