# Write your MySQL query statement below
select e.employee_id,e.name,count(a.reports_to) as reports_count,round(avg(a.age) )as average_age
from Employees e
join Employees a
on e.employee_id=a.reports_to
group by a.reports_to
order by e.employee_id asc