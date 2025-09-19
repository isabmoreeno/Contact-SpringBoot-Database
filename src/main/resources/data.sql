CREATE TABLE IF NOT EXISTS contacts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    address VARCHAR(255),
    birthdate DATE,
    notes VARCHAR(255)
);

INSERT INTO contacts (name, email, phone, address, birthdate, notes) VALUES
('Ana Souza', 'ana.souza@email.com', '11987654321', 'Rua das Flores, 123 - São Paulo', '1995-04-15', 'Amiga da faculdade'),
('Carlos Pereira', 'carlos.pereira@email.com', '11912345678', 'Av. Paulista, 500 - São Paulo', '1988-09-22', 'Colega de trabalho'),
('Mariana Oliveira', 'mariana.oliveira@email.com', '21987654321', 'Rua do Sol, 45 - Rio de Janeiro', '1992-12-05', 'Vizinha'),
('Pedro Lima', 'pedro.lima@email.com', '31999887766', 'Rua Central, 88 - Belo Horizonte', '1990-07-30', 'Contato da academia'),
('Fernanda Costa', 'fernanda.costa@email.com', '41911223344', 'Rua da Praia, 321 - Curitiba', '2000-01-10', 'Amiga de infância');
