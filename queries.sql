SELECT u.*
FROM users u
JOIN accounts a ON u.user_id = a.user_id
GROUP BY u.user_id
HAVING SUM(a.balance) > 10000;

SELECT *
FROM users
WHERE email = 'example@gmail.com';

SELECT SUM(balance) AS total_balance
FROM Accounts;