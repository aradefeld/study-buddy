ALTER TABLE cards RENAME TO terms;

ALTER TABLE terms RENAME COLUMN front TO question;
ALTER TABLE terms RENAME COLUMN back TO answer;
