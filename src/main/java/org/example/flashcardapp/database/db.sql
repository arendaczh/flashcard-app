DROP TABLE IF EXISTS datasets CASCADE;
DROP TABLE IF EXISTS flashcard_sets CASCADE;

CREATE TABLE datasets
(
    id   SERIAL PRIMARY KEY,
    name TEXT NOT NULL UNIQUE
);

CREATE TABLE flashcard_sets
(
    id         SERIAL PRIMARY KEY,
    dataset_id INT REFERENCES datasets (id) ON DELETE CASCADE,
    question   TEXT NOT NULL,
    answer     TEXT NOT NULL
);


INSERT INTO datasets (name)
VALUES ('Champions League Winners');
INSERT INTO flashcard_sets (dataset_id, question, answer)
VALUES (1, '2024', 'Real Madrid'),
       (1, '2023', 'Manchester City'),
       (1, '2021', 'Chelsea FC'),
       (1, '2020', 'Bayern Munich'),
       (1, '2019', 'Liverpool FC'),
       (1, '2018', 'Real Madrid'),
       (1, '2015', 'FC Barcelona'),
       (1, '2014', 'Real');


INSERT INTO datasets (name)
VALUES ('Barcelona players');
INSERT INTO flashcard_sets (dataset_id, question, answer)
VALUES (2, '9', 'Lewandowski'),
       (2, '25', 'Szczęsny'),
       (2, '8', 'Pedri'),
       (2, '6', 'Gavi'),
       (2, '11', 'Raphinha'),
       (2, '19', 'Yamal'),
       (2, '20', 'Olmo'),
       (2, '1', 'Ter Stegen');


INSERT INTO datasets (name)
VALUES ('Analiza Matematyczna - pochodne');
INSERT INTO flashcard_sets (dataset_id, question, answer)
VALUES (3, 'sinx', 'cosx'),
       (3, 'cosx', '-sinx'),
       (3, 'lnx', '1/x'),
       (3, 'e^x', 'e^x'),
       (3, 'x^2', '2x'),
       (3, 'tanx', '1/cos^2x'),
       (3, 'arctanx', '1/(1+x^2)');


INSERT INTO datasets (name)
VALUES ('Właściwe hiperpowierzchnie stopnia drugiego w R^3');
INSERT INTO flashcard_sets (dataset_id, question, answer)
VALUES (4, '-x^2 + 1 = 0', 'para płaszczyzn równoległych'),
       (4, '-x^2 - y^2 + 1 = 0', 'walec eliptyczny'),
       (4, 'x^2 - y^2 - z^2 + 1 = 0', 'hiperboloida jednopowłokowa'),
       (4, 'x^2 + y^2 + z = 0', 'paraboloida eliptyczna');
