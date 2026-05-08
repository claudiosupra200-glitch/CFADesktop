CREATE DATABASE IF NOT EXISTS cfa_database;
USE cfa_database;

CREATE TABLE Fornecedor(
codigoFornecedor INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
nomeFornecedor VARCHAR(30) NOT NULL,
ieFornecedor VARCHAR(14) UNIQUE NOT NULL,
estadoFornecedor VARCHAR(2) NOT NULL,
cidadeFornecedor VARCHAR(50) NOT NULL,
cepFornecedor VARCHAR(9) NOT NULL,
numeroFornecedor VARCHAR(8) NOT NULL,
complementoFornecedor VARCHAR(30),
ruaFornecedor VARCHAR(30),
bairroFornecedor VARCHAR(30),
cnpjFornecedor VARCHAR(18) UNIQUE NOT NULL,
dataCadastroFornecedor DATE DEFAULT (CURRENT_DATE()) NOT NULL,
statusFornecedor VARCHAR(7) DEFAULT "ATIVO" NOT NULL,
imagemFornecedor VARCHAR(255),
dataExclusaoFornecedor DATETIME DEFAULT NULL,
usuarioExclusaoFornecedor VARCHAR(100) DEFAULT NULL,
justificativaExclusaoFornecedor TEXT DEFAULT NULL
);

CREATE TABLE Drogaria(
codigoDrogaria INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
nomeDrogaria VARCHAR(30) NOT NULL,
ieDrogaria VARCHAR(14) UNIQUE NOT NULL,
estadoDrogaria VARCHAR(2) NOT NULL,
cidadeDrogaria VARCHAR(50) NOT NULL,
cepDrogaria VARCHAR(9) NOT NULL,
numeroDrogaria VARCHAR(8) NOT NULL,
complementoDrogaria VARCHAR(30),
ruaDrogaria VARCHAR(30),
bairroDrogaria VARCHAR(30),
cnpjDrogaria VARCHAR(18) UNIQUE NOT NULL,
dataCadastroDrogaria DATE DEFAULT (CURRENT_DATE()) NOT NULL,
statusDrogaria VARCHAR(7) DEFAULT "ATIVO" NOT NULL,
imagemDrogaria VARCHAR(255),
dataExclusaoDrogaria DATETIME DEFAULT NULL,
usuarioExclusaoDrogaria VARCHAR(100) DEFAULT NULL,
justificativaExclusaoDrogaria TEXT DEFAULT NULL
);

CREATE TABLE CatalogoMedicamento(
codigoCatalogoMedicamento INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
codigoFornecedor INT NOT NULL,
FOREIGN KEY (codigoFornecedor) REFERENCES Fornecedor(codigoFornecedor)
);

CREATE TABLE Medicamento(
codigoMedicamento INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
descricaoMedicamento VARCHAR(50) NOT NULL,
nomeMedicamento VARCHAR(30) NOT NULL,
codigoCatalogoMedicamento INT NOT NULL,
dataUltimaCompra DATE DEFAULT NULL,
dataUltimaVenda DATE DEFAULT NULL,
qtdEstoque INT DEFAULT 0 NOT NULL,
valorCompra DOUBLE NOT NULL,
valorVenda DOUBLE NOT NULL,
dataCadastroMedicamento DATE DEFAULT (CURRENT_DATE()) NOT NULL,
statusMedicamento VARCHAR(7) DEFAULT "ATIVO" NOT NULL,
imagemMedicamento VARCHAR(255),
dataExclusaoMedicamento DATETIME DEFAULT NULL,
usuarioExclusaoMedicamento VARCHAR(100) DEFAULT NULL,
justificativaExclusaoMedicamento TEXT DEFAULT NULL,
FOREIGN KEY (codigoCatalogoMedicamento) REFERENCES CatalogoMedicamento(codigoCatalogoMedicamento)
);

CREATE TABLE Usuario(
codigoUsuario INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
statusUsuario VARCHAR(7) DEFAULT "ATIVO" NOT NULL,
nomeUsuario VARCHAR(100) NOT NULL,
loginUsuario VARCHAR(50) NOT NULL,
senhaUsuario VARCHAR(255) NOT NULL,
emailUsuario VARCHAR(100) NOT NULL,
tipoUsuario VARCHAR(15) NOT NULL,
imagemUsuario VARCHAR(255)
);

CREATE TABLE NotaCompra(
codigoNotaCompra INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
dataCompra DATE DEFAULT (CURRENT_DATE()) NOT NULL,
totalCompra DOUBLE NULL,
statusCompra VARCHAR(15) DEFAULT "PENDENTE" NULL,
codigoFornecedor INT NULL,
formaPagamento VARCHAR(20) NULL,
dataExclusaoNotaCompra DATETIME DEFAULT NULL,
usuarioExclusaoNotaCompra VARCHAR(100) DEFAULT NULL,
justificativaExclusaoNotaCompra TEXT DEFAULT NULL,
FOREIGN KEY (codigoFornecedor) REFERENCES Fornecedor(codigoFornecedor)
);

CREATE TABLE ItemCompra(
codigoItemCompra INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
codigoNotaCompra INT NOT NULL,
codigoMedicamento INT NOT NULL,
qtdMedicamento INT NOT NULL,
valorUnitMedicamento DOUBLE NOT NULL,
valorTotMedicamento DOUBLE DEFAULT (qtdMedicamento * valorUnitMedicamento) NOT NULL,
FOREIGN KEY (codigoNotaCompra) REFERENCES NotaCompra(codigoNotaCompra),
FOREIGN KEY (codigoMedicamento) REFERENCES Medicamento(codigoMedicamento)
);

CREATE TABLE NotaVenda(
codigoNotaVenda INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
dataVenda DATE DEFAULT (CURRENT_DATE()) NOT NULL,
totalVenda DOUBLE NULL,
statusVenda VARCHAR(15) DEFAULT "PENDENTE" NULL,
codigoDrogaria INT NULL,
formaPagamento VARCHAR(20) NULL,
dataExclusaoNotaVenda DATETIME DEFAULT NULL,
usuarioExclusaoNotaVenda VARCHAR(100) DEFAULT NULL,
justificativaExclusaoNotaVenda TEXT DEFAULT NULL,
FOREIGN KEY (codigoDrogaria) REFERENCES Drogaria(codigoDrogaria)
);

CREATE TABLE ItemVenda(
codigoItemVenda INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
codigoNotaVenda INT NOT NULL,
codigoMedicamento INT NOT NULL,
qtdMedicamento INT NOT NULL,
valorUnitMedicamento DOUBLE NOT NULL,
valorTotMedicamento DOUBLE DEFAULT (qtdMedicamento * valorUnitMedicamento) NOT NULL,
FOREIGN KEY (codigoNotaVenda) REFERENCES NotaVenda(codigoNotaVenda),
FOREIGN KEY (codigoMedicamento) REFERENCES Medicamento(codigoMedicamento)
);

-- Trigger para calcular valor total do item na compra
DELIMITER $$
CREATE TRIGGER trg_calcula_total_item_compra
    BEFORE INSERT ON ItemCompra
    FOR EACH ROW
BEGIN
    SET NEW.valorTotMedicamento = NEW.qtdMedicamento * NEW.valorUnitMedicamento;
END$$
    DELIMITER ;

-- Trigger para atualizar total da compra
DELIMITER $$
    CREATE TRIGGER trg_totaliza_compra
        AFTER INSERT ON ItemCompra
        FOR EACH ROW
    BEGIN
        UPDATE NotaCompra
        SET totalCompra = (
            SELECT SUM(valorTotMedicamento)
            FROM ItemCompra
            WHERE codigoNotaCompra = NEW.codigoNotaCompra
        )
        WHERE codigoNotaCompra = NEW.codigoNotaCompra;
        END$$
        DELIMITER ;

-- Trigger de estoque na compra
DELIMITER $$
        CREATE TRIGGER trg_compra_finalizada_estoque
            AFTER UPDATE ON NotaCompra
            FOR EACH ROW
        BEGIN
            IF OLD.statusCompra = 'PENDENTE' AND NEW.statusCompra = 'FINALIZADO' THEN
            UPDATE Medicamento m
                INNER JOIN ItemCompra ic ON m.codigoMedicamento = ic.codigoMedicamento
                SET m.qtdEstoque = m.qtdEstoque + ic.qtdMedicamento,
                    m.dataUltimaCompra = CURRENT_DATE()
            WHERE ic.codigoNotaCompra = NEW.codigoNotaCompra;
        END IF;
        END$$
        DELIMITER ;

-- Trigger para calcular valor total do item na venda
DELIMITER $$
        CREATE TRIGGER trg_calcula_total_item_venda
            BEFORE INSERT ON ItemVenda
            FOR EACH ROW
        BEGIN
            SET NEW.valorTotMedicamento = NEW.qtdMedicamento * NEW.valorUnitMedicamento;
END$$
            DELIMITER ;

-- Trigger para atualizar total da venda
DELIMITER $$
            CREATE TRIGGER trg_totaliza_venda
                AFTER INSERT ON ItemVenda
                FOR EACH ROW
            BEGIN
                UPDATE NotaVenda
                SET totalVenda = (
                    SELECT SUM(valorTotMedicamento)
                    FROM ItemVenda
                    WHERE codigoNotaVenda = NEW.codigoNotaVenda
                )
                WHERE codigoNotaVenda = NEW.codigoNotaVenda;
                END$$
                DELIMITER ;

-- Trigger de estoque na venda
DELIMITER $$
                CREATE TRIGGER trg_venda_finalizada_estoque
                    AFTER UPDATE ON NotaVenda
                    FOR EACH ROW
                BEGIN
                    IF OLD.statusVenda = 'PENDENTE' AND NEW.statusVenda = 'FINALIZADO' THEN
                    UPDATE Medicamento m
                        INNER JOIN ItemVenda iv ON m.codigoMedicamento = iv.codigoMedicamento
                        SET m.qtdEstoque = m.qtdEstoque - iv.qtdMedicamento,
                            m.dataUltimaVenda = CURRENT_DATE()
                    WHERE iv.codigoNotaVenda = NEW.codigoNotaVenda;
                END IF;
                END$$
                DELIMITER ;

-- trigger para validar estoque antes da venda
DELIMITER $$
                CREATE TRIGGER trg_verifica_estoque_venda
                    BEFORE INSERT ON ItemVenda
                    FOR EACH ROW
                BEGIN
                    DECLARE estoque_atual INT;

                    SELECT qtdEstoque INTO estoque_atual
                    FROM Medicamento
                    WHERE codigoMedicamento = NEW.codigoMedicamento;

                    IF estoque_atual < NEW.qtdMedicamento THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Estoque insuficiente para esta venda!';
                END IF;
                END$$
                DELIMITER ;

-- Insere um catálogo de medicamentos vinculado ao fornecedor recém-cadastrado
DELIMITER $$
        CREATE TRIGGER trg_after_insert_fornecedor
        AFTER INSERT ON Fornecedor
        FOR EACH ROW
        BEGIN
            INSERT INTO CatalogoMedicamento (codigoFornecedor)
            VALUES (NEW.codigoFornecedor);
        END$$
DELIMITER ;

DELIMITER $$
CREATE TRIGGER trg_after_insert_medicamento
BEFORE INSERT ON Medicamento
FOR EACH ROW
BEGIN
    DECLARE v_codigoCatalogo INT;

    -- Localiza o catálogo do fornecedor informado
    SELECT codigoCatalogoMedicamento
    INTO v_codigoCatalogo
    FROM CatalogoMedicamento
    WHERE codigoFornecedor = NEW.codigoCatalogoMedicamento
    LIMIT 1;

    -- Atualiza o campo de catálogo do medicamento para o catálogo encontrado
    SET NEW.codigoCatalogoMedicamento = v_codigoCatalogo;
END$$
DELIMITER ;
