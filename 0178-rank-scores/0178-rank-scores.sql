# Write your MySQL query statement below
with rankscore as(
    select
    id,score,
    Dense_Rank() over(order by score desc) as `rank`
    from scores
)
select score,`rank` from rankscore