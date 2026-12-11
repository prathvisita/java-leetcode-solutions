CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.
    --  select salary as getNthHighestSalary from employee
    --  Dense_Rank() over(order by salary Desc) as rnk
    --  where rnk=N
    with rankedsalaries as(
        select id,
        salary,
        Dense_Rank() over(order by salary desc) as rnk
        from Employee
    )
    select salary as getNthHighestSalary
    from rankedsalaries
    where rnk=n
    limit 1

  );
END