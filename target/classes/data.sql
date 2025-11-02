CREATE TABLE bid_list (
                          bid_list_id INT(4) NOT NULL AUTO_INCREMENT,
                          account VARCHAR(30) NOT NULL,
                          type VARCHAR(30) NOT NULL,
                          bid_quantity DECIMAL(10, 2),
                          ask_quantity DECIMAL(10, 2),
                          bid DOUBLE,
                          ask DOUBLE,
                          benchmark VARCHAR(125),
                          bid_list_date TIMESTAMP NULL,
                          commentary VARCHAR(125),
                          security VARCHAR(125),
                          status VARCHAR(10),
                          trader VARCHAR(125),
                          book VARCHAR(125),
                          creation_name VARCHAR(125),
                          creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          revision_name VARCHAR(125),
                          revision_date TIMESTAMP NULL,
                          deal_name VARCHAR(125),
                          deal_type VARCHAR(125),
                          source_list_id VARCHAR(125),
                          side VARCHAR(125),
                          PRIMARY KEY (bid_list_id)
);

CREATE TABLE trade (
                       trade_id INT(4) NOT NULL AUTO_INCREMENT,
                       account VARCHAR(50) NOT NULL,
                       type VARCHAR(30) NOT NULL,
                       buy_quantity DOUBLE,
                       sell_quantity DOUBLE,
                       buy_price DOUBLE,
                       sell_price DOUBLE,
                       trade_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       security VARCHAR(125),
                       status VARCHAR(10),
                       trader VARCHAR(125),
                       benchmark VARCHAR(125),
                       book VARCHAR(125),
                       creation_name VARCHAR(125),
                       creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       revision_name VARCHAR(125),
                       revision_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       deal_name VARCHAR(125),
                       deal_type VARCHAR(125),
                       source_list_id VARCHAR(125),
                       side VARCHAR(125),
                       PRIMARY KEY (trade_id)
);

CREATE TABLE rating (
                        id INT(4) NOT NULL AUTO_INCREMENT,
                        moodys_rating VARCHAR(125),
                        sandp_rating VARCHAR(125),
                        fitch_rating VARCHAR(125),
                        order_number INT,
                        PRIMARY KEY (id)
);

CREATE TABLE curve_point (
                             id INT(4) NOT NULL AUTO_INCREMENT,
                             curve_id INT NOT NULL,
                             as_of_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                             term DOUBLE,
                             value DOUBLE,
                             creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                             PRIMARY KEY (id)
);

CREATE TABLE rule (
                      id INT(4) NOT NULL AUTO_INCREMENT,
                      name VARCHAR(125),
                      description VARCHAR(125),
                      json VARCHAR(125),
                      template VARCHAR(512),
                      sql_str VARCHAR(125),
                      sql_part VARCHAR(125),
                      PRIMARY KEY (id)
);

CREATE TABLE users (
                       id INT(4) NOT NULL AUTO_INCREMENT,
                       username VARCHAR(125) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       fullname VARCHAR(255),
                       role VARCHAR(20) CHECK (role IN ('ADMIN', 'USER')),
                       PRIMARY KEY (id)
);

insert into users(fullname, username, password, role)
values("Administrator", "admin", "$2y$10$AbC12345!@#EfGhIjKlMnOpQrStUvWxYz", "ADMIN");

insert into users(fullname, username, password, role)
values("User", "user", "$2y$10$XyZ98765!@#AbCdEfGhIjKlMnOpQrStUv", "USER");

insert into users(fullname, username, password, role)
values("Administrator", "useryan", "$2y$10$AbC12345!@#EfGhIjKlMnOpQrStUvWxYz", "ADMIN");

insert into users(fullname, username, password, role)
values("User", "adminryan", "$2y$10$XyZ98765!@#AbCdEfGhIjKlMnOpQrStUv", "USER");