with t1 as (select user_id from course_completions group by user_id having count(course_id)>=5 and avg(course_rating)>=4),
t2 as (
select  course_name c1,lead(course_name)  
over(partition by t.user_id order by completion_date) as c2,
concat(course_name,lead(course_name) over(partition by t.user_id order by completion_date)) as trans
from course_completions t join t1 on t1.user_id=t.user_id)

select c1 as first_course,c2 as second_course,count(trans) as transition_count
from t2 where c2 is not null
group by trans order by transition_count desc,first_course asc ,second_course asc;