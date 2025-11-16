USE enter_your_db;


CREATE TABLE IF NOT EXISTS bug_statuses(
    id int NOT NULL,
    name varchar(50) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS bug_severities(
    id int NOT NULL,
    name varchar(50) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS bugs(
    id int NOT NULL AUTO_INCREMENT,
    title varchar(100) NOT NULL,
    description varchar(1000) NOT NULL,
    bug_severity_id int NOT NULL,
    bug_status_id int NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    deleted_at TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (bug_severity_id) REFERENCES bug_severities(id),
    FOREIGN KEY (bug_status_id) REFERENCES bug_statuses(id)
);
