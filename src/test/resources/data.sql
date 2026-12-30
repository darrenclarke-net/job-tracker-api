INSERT INTO JOB_APPLICATION(
    ID,
    COMPANY,
    ROLE,
    URL,
    APPLICATION_DATE,
    SALARY_LOW,
    SALARY_HIGH,
    STATUS,
    NOTES,
    NEXT_ACTION_DATE
) VALUES (
    1,
    'Test Company',
    'Senior Programmer',
    'http://localhost:8080',
    TIMESTAMP '2026-12-12 10:00:00',
    '0',
    '10000',
    'Started',
    'No Notes',
    TIMESTAMP '2026-12-14 10:00:00'
);