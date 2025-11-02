CREATE TABLE bid_list (
                          BidListId INT(4) NOT NULL AUTO_INCREMENT,
                          account VARCHAR(30) NOT NULL,
                          type VARCHAR(30) NOT NULL,
                          bidQuantity DECIMAL(10, 2),
                          askQuantity DECIMAL(10, 2),
                          bid DOUBLE,
                          ask DOUBLE,
                          benchmark VARCHAR(125),
                          bidListDate TIMESTAMP NULL,
                          commentary VARCHAR(125),
                          security VARCHAR(125),
                          status VARCHAR(10),
                          trader VARCHAR(125),
                          book VARCHAR(125),
                          creationName VARCHAR(125),
                          creationDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          revisionName VARCHAR(125),
                          revisionDate TIMESTAMP NULL,
                          dealName VARCHAR(125),
                          dealType VARCHAR(125),
                          sourceListId VARCHAR(125),
                          side VARCHAR(125),
                          PRIMARY KEY (BidListId)
);

CREATE TABLE trade (
                       TradeId INT(4) NOT NULL AUTO_INCREMENT,
                       account VARCHAR(50) NOT NULL,
                       type VARCHAR(30) NOT NULL,
                       buyQuantity DOUBLE,
                       sellQuantity DOUBLE,
                       buyPrice DOUBLE ,
                       sellPrice DOUBLE,
                       tradeDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       security VARCHAR(125),
                       status VARCHAR(10),
                       trader VARCHAR(125),
                       benchmark VARCHAR(125),
                       book VARCHAR(125),
                       creationName VARCHAR(125),
                       creationDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       revisionName VARCHAR(125),
                       revisionDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       dealName VARCHAR(125),
                       dealType VARCHAR(125),
                       sourceListId VARCHAR(125),
                       side VARCHAR(125),

                       PRIMARY KEY (TradeId)
);

CREATE TABLE rating (
                        Id INT(4) NOT NULL AUTO_INCREMENT,
                        moodysRating VARCHAR(125),
                        sandPRating VARCHAR(125),
                        fitchRating VARCHAR(125),
                        orderNumber INT,
                        PRIMARY KEY (Id)
);

CREATE TABLE curve_point (
                             Id INT(4) NOT NULL AUTO_INCREMENT,
                             CurveId INT NOT NULL, -- Added NOT NULL constraint and changed type to INT
                             asOfDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                             term DOUBLE ,
                             value DOUBLE ,
                             creationDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                             PRIMARY KEY (Id)
);

CREATE TABLE rule ( -- Renamed table from rule_name to rule
                      Id INT(4) NOT NULL AUTO_INCREMENT,
                      name VARCHAR(125),
                      description VARCHAR(125),
                      json VARCHAR(125),
                      template VARCHAR(512),
                      sqlStr VARCHAR(125),
                      sqlPart VARCHAR(125),

                      PRIMARY KEY (Id)
);

CREATE TABLE users (
                       Id INT(4) NOT NULL AUTO_INCREMENT,
                       username VARCHAR(125) NOT NULL, -- Ensure username is always provided
                       password VARCHAR(255) NOT NULL, -- Ensure password is always provided
                       fullname VARCHAR(255),
                       role VARCHAR(20) CHECK (role IN ('ADMIN', 'USER')), -- Restrict role to specific values

                       PRIMARY KEY (Id)
);

-- Updated passwords to meet the validation criteria
insert into users(fullname, username, password, role)
values("Administrator", "admin", "$2y$10$AbC12345!@#EfGhIjKlMnOpQrStUvWxYz", "ADMIN");

insert into users(fullname, username, password, role)
values("User", "user", "$2y$10$XyZ98765!@#AbCdEfGhIjKlMnOpQrStUv", "USER");

insert into users(fullname, username, password, role)
values("Administrator", "useryan", "$2y$10$AbC12345!@#EfGhIjKlMnOpQrStUvWxYz", "ADMIN");

insert into users(fullname, username, password, role)
values("User", "adminryan", "$2y$10$XyZ98765!@#AbCdEfGhIjKlMnOpQrStUv", "USER");