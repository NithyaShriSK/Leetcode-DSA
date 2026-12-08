# Write your MySQL query statement below
select * from users where regexp_like(mail,'^[A-Z a-z][A-Z a-z 0-9 _ . -]*@leetcode[.]com$','c');