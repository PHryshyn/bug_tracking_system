
INSERT INTO bug_severities(id, name)
VALUES (1,'blocker'),
       (2, 'critical'),
       (3,'major'),
       (4,'medium'),
       (5,'minor')
ON DUPLICATE KEY UPDATE id=id;


INSERT INTO bug_statuses(id, name)
VALUES (1,'New'),
       (2, 'Assigned'),
       (3,'Open'),
       (4,'Fixed'),
       (5,'Retest'),
       (6,'Verified'),
       (7,'Closed'),
       (8,'Rejected'),
       (9,'Duplicate'),
       (10,'Deffered'),
       (11,'Not a bug')
ON DUPLICATE KEY UPDATE id=id;


INSERT INTO bugs(title, description, bug_severity_id, bug_status_id, created_at, updated_at, deleted_at)
VALUES ('Test Title','Test description', 5, 11, '2024-09-13 10:00:00', '2024-09-13 10:00:00', null),
       ('NPE exception in Rest Controller','NPE exception throws in Rest Controller', 3, 6, '2025-09-13 10:00:00', '2025-10-13 10:00:00', null),
       ('NPE exception','NPE exception throws in Rest Controller', 5, 8, '2025-10-14 10:00:00', '2024-10-15 10:00:00', null),
       ('Test Bug1','Test bug description', 5, 11, '2024-09-13 10:00:00', '2024-09-13 10:00:00', '2024-10-15 10:00:00'),
       ('DB failed','DB failed on staging', 1, 2, '2025-11-18 10:00:00', '2025-11-13 10:21:00', null);
