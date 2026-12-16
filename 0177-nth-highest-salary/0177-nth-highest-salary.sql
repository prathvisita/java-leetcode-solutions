CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.

    with ranked as(
        select id,
        salary,
        Dense_Rank() over (order by salary desc) as `rank`
        from employee
    )
    select salary as getNthHighestSalary from ranked 
    where  `rank`=N
    limit 1
  );
END