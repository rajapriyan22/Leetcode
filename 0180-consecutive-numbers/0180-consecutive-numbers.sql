# Write your MySQL query statement below
select distinct l.num as ConsecutiveNums
from Logs l
join Logs o
on l.id=o.id-1
join Logs p
on o.id=p.id-1
where l.num=o.num and o.num=p.num;