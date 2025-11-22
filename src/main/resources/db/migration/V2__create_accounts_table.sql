CREATE TABLE accounts (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                          account_num VARCHAR(255) NOT NULL UNIQUE,
                          balance DOUBLE NOT NULL,
                          user_id BIGINT,
                          FOREIGN KEY (user_id) REFERENCES users(user_id)
);