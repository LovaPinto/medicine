CREATE DATABASE IF NOT EXISTS medicine;


CREATE TABLE role(
    id int AUTO_INCREMENT PRIMARY KEY,
    type_role varchar(30) not null 
);

INSERT INTO role (type_role) VALUES
('ADMIN'),
('USER');




CREATE TABLE personne(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    date_naissance DATE NOT NULL,
    sexe ENUM('M', 'F') NOT NULL,
    mdp VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telephone VARCHAR(15) NOT NULL,
    id_role INT NOT NULL,
    FOREIGN KEY (id_role) REFERENCES role(id)
        ON DELETE CASCADE
);


INSERT INTO personne (nom, prenom, date_naissance, sexe, mdp, email, telephone, id_role) VALUES
('Doe', 'John', '1990-01-01', 'M', 'password123', 'john.doe@example.com', '1234567890', 2);
