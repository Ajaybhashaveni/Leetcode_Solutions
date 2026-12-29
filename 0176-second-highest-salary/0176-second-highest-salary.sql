# Write your MySQL query statement below
SELECT(
   SELECT Distinct salary
   from Employee
   ORDER BY salary DESC
   limit 1 OFFSET 1
) As SecondHighestSalary;