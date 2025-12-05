create database BD_projeto;
use BD_projeto;


create table tbl_usuario(
id_usuario int auto_increment not null,
nomeUsuario varchar(70) not null,
loginUsuario varchar(70) not null,
senhaUsuario varchar(20) not null,
primary key (id_usuario),
unique (senhaUsuario)
);


create table tbl_compras(
idCompra int not null primary key auto_increment ,
numeroNotaFiscal int not null,
dataCompra varchar(50) not null,
dataEntrega varchar(50) not null,
totalNota varchar(50) not null,
formaPagamento varchar(50) not null
);


create table tbl_itensCompras (
idItemCompra int primary key auto_increment not null,
idCompra int not null,
idMedicamento int not null,
quantidade int not null,
valorUnitario double not null,
valorTotal double not null,
foreign key (idItemCompra) references tbl_compras(idCompra),
foreign key (idMedicamento) references tbl_medicamento(idMedicamento)
);


alter table tbl_compras add primary key(idCompra);
alter table tbl_itenscompras add primary key(iditemCompra);



create table tbl_fornecedor (
idfornecedor int primary key auto_increment,
nomefornecedor varchar(50) not null,
cnpj char(14) not null,
inscricaoestadual int not null,
rua varchar(50) not null,
numero int not null,
complemento varchar(50),
bairro varchar(50) not null,
cep char(8) not null,
cidade varchar(50) not null,
estado char(2) not null
);


create table tbl_drogaria (
idDrogaria int primary key auto_increment,
nomeDrogaria varchar(50) not null,
cnpj char(14) not null,
rua varchar(50) not null,
numero int not null,
complemento varchar(50),
bairro varchar(50) not null,
cep char(8) not null,
cidade varchar(50) not null,
estado char(2) not null
);



create table tbl_venda (
idVenda int primary key auto_increment,
dataVenda date not null,
dataEntrega date not null,
totalNota decimal(10,2) not null,
formaPagamento varchar(50) not null
);



create table itensVenda (
idItemVenda int primary key auto_increment,
idVenda int not null,
idMedicamento int not null,
quantidade int not null,
valorUnitario decimal(10,2) not null,
valorTotal decimal(10,2) not null,
foreign key (idVenda) references tbl_venda(idVenda),
foreign key (idMedicamento) references tbl_medicamento(idMedicamento)
);






create table tbl_medicamento (
idMedicamento int primary key auto_increment,
descricao varchar(100) not null,
dataUltimaCompra date,
quantidadeEstoque int not null,
valorCusto decimal(10,2) not null,
valorVenda decimal(10,2) not null
);

UPDATE tbl_medicamento
SET idFornecedor = (SELECT idfornecedor FROM tbl_fornecedor ORDER BY idfornecedor LIMIT 1);

SET SQL_SAFE_UPDATES = 1;


create table estoqueMedicamento (
idMedicamento int primary key,
descricao varchar(50) not null,
dataUltimaCompra date not null,
quantidadeEstoque int not null,
valorCusto decimal(10,2) not null,
valorVenda decimal(10,2) not null,
foreign key (idmedicamento) references tbl_medicamento(idmedicamento)
);

create table medicamentoEstoque (
idMedicamento int primary key not null,
nomeMedEstoque varchar(50) not null,
descricao varchar(50) not null,
dataUltimoCompra varchar(10) not null,
quantidadeEstoque int not null,
valorCusto double not null,
valorVenda double not null,
foreign key (idMedicamento) references tbl_medicamento(idMedicamento)
);

SHOW CREATE TABLE estoqueMedicamento;


ALTER TABLE estoqueMedicamento
ADD CONSTRAINT estoqueMedicamento
FOREIGN KEY (idMedicamento)
REFERENCES tbl_medicamento(idMedicamento)
ON DELETE CASCADE;

SHOW CREATE TABLE itensVenda;

ALTER TABLE itensVenda
DROP FOREIGN KEY itensvenda_ibfk_2;

ALTER TABLE itensVenda
ADD CONSTRAINT itensvenda_ibfk_2
FOREIGN KEY (idMedicamento)
REFERENCES tbl_medicamento(idMedicamento)
ON DELETE CASCADE;

ALTER TABLE itensVenda
DROP FOREIGN KEY itensvenda_ibfk_2;

ALTER TABLE itensVenda
ADD CONSTRAINT itensvenda_ibfk_2
FOREIGN KEY (idVenda)
REFERENCES tbl_venda(idVenda)
ON DELETE CASCADE;

ALTER TABLE tbl_itensCompras
DROP FOREIGN KEY tbl_itenscompras_ibfk_2;

ALTER TABLE tbl_itensCompras
ADD CONSTRAINT tbl_itenscompras_ibfk_2
FOREIGN KEY (idMedicamento)
REFERENCES tbl_medicamento(idMedicamento)
ON DELETE CASCADE;

ALTER TABLE itensVenda
DROP FOREIGN KEY itensvenda_ibfk_2;


SHOW CREATE TABLE itensVenda;



ALTER TABLE itensVenda
DROP FOREIGN KEY itensvenda_ibfk_1;


ALTER TABLE itensVenda
ADD CONSTRAINT itensvenda_ibfk_1
FOREIGN KEY (idVenda)
REFERENCES tbl_venda(idVenda)
ON DELETE CASCADE
ON UPDATE CASCADE;

ALTER TABLE tbl_itensCompras
DROP FOREIGN KEY tbl_itenscompras_ibfk_1;

alter table tbl_itenscompras
ADD CONSTRAINT tbl_itenscompras_ibfk_1
FOREIGN KEY (idMedicamento)
REFERENCES tbl_medicamento(idMedicamento)
ON DELETE CASCADE
ON UPDATE CASCADE;

SHOW CREATE TABLE itensVenda;







DELETE FROM tbl_fornecedor where idfornecedor = 6;

alter table drogaria rename tbl_drogaria;
SHOW TABLES;
SELECT * FROM tbl_usuario;
SELECT * FROM tbl_compras;
SELECT * FROM tbl_itensCompras;
SELECT * FROM tbl_fornecedor;
SELECT * FROM tbl_medicamento;
SELECT * FROM tbl_drogaria;
SELECT * FROM tbl_venda;
SELECT * FROM itensVenda;
SELECT * FROM estoqueMedicamento;

CREATE INDEX idx_idcompra ON tbl_compras(idCompra);
CREATE INDEX idx_notafiscal ON tbl_compras(numeroNotaFiscal);

CREATE INDEX idx_iditemcompra ON tbl_itenscompras(iditemCompra);

CREATE INDEX idx_idfornecedor ON tbl_fornecedor(idFornecedor);
CREATE INDEX idx_nome ON tbl_fornecedor(nomeFornecedor);
CREATE INDEX idx_cnpj ON tbl_fornecedor(cnpj);
CREATE INDEX idx_cep ON tbl_fornecedor(cep);

CREATE INDEX idx_iddrogaria ON tbl_drogaria(idDrogaria);
CREATE INDEX idx_nome ON tbl_drogaria(nomeDrogaria);
CREATE INDEX idx_cnpj ON tbl_drogaria(cnpj);
CREATE INDEX idx_cep ON tbl_drogaria(cep);

CREATE INDEX idx_idvenda ON tbl_venda(idVenda);

CREATE INDEX idx_iditemvenda ON itensVenda(iditemVenda);

CREATE INDEX idx_idmedic ON tbl_medicamento(idMedicamento);

CREATE INDEX idx_idmedicEstoque ON estoqueMedicamento(idMedicamento);




insert into tbl_fornecedor (nomefornecedor, cnpj, inscricaoestadual, rua, numero, complemento, bairro, cep, cidade, estado) values
('farmacia vida', '12345678000199', 123456789, 'rua das flores', 100, 'loja 1', 'centro', '12345678', 'sao paulo', 'SP'),
('medsul', '98765432000188', 987654321, 'av. brasil', 250, null, 'jardim america', '87654321', 'rio de janeiro', 'RJ'),
('saude total', '11223344000177', 112233445, 'rua sao joao', 50, 'bloco A', 'vila nova', '11223344', 'curitiba', 'PR'),
('bem estar', '22334455000166', 223344556, 'av. independencia', 500, null, 'centro', '22334455', 'porto alegre', 'RS'),
('saude+','33445566000155', 334455667, 'rua das acacias', 75, 'ap 2', 'bairro alto', '33445566', 'belo horizonte', 'MG');

insert into tbl_drogaria 
(nomeDrogaria, cnpj, rua, numero, complemento, bairro, cep, cidade, estado) 
values
('drogaria brilho da saude', '12345678000191', 'rua das flores', 120, 'loja 2', 'centro', '01001000', 'sao paulo', 'SP'),
('drogaria vida plena', '98765432000155', 'av. brasil', 340, null, 'jardim america', '22041001', 'rio de janeiro', 'RJ'),
('drogaria bem viver', '11223344000122', 'rua sao jose', 88, 'bloco B', 'vila nova', '80010020', 'curitiba', 'PR'),
('drogaria esperança', '22334455000133', 'av. independencia', 510, null, 'centro', '90010030', 'porto alegre', 'RS'),
('drogaria cuidamais','33445566000144', 'rua das acacias', 70, 'sala 1', 'bairro alto', '30120010', 'belo horizonte', 'MG');


insert into tbl_medicamento (descricao, dataultimacompra, quantidadeestoque, valorcusto, valorvenda) values
('paracetamol 500mg', '2025-10-01', 100, 1.50, 2.50),
('ibuprofeno 200mg', '2025-09-28', 80, 2.00, 3.50),
('dipirona 500mg', '2025-10-05', 150, 1.00, 2.00),
('amoxicilina 500mg', '2025-10-03', 60, 3.00, 5.50),
('losartana 50mg', '2025-10-06', 40, 4.00, 7.00);

insert into tbl_compras (numeronotafiscal, datacompra, dataentrega, totalnota, formapagamento) values
(101, '2025-10-01', '2025-10-02', '500.00', 'cartao'),
(102, '2025-10-03', '2025-10-05', '300.00', 'boleto'),
(103, '2025-10-05', '2025-10-06', '450.00', 'dinheiro'),
(104, '2025-10-07', '2025-10-08', '600.00', 'cartao'),
(105, '2025-10-09', '2025-10-10', '350.00', 'boleto');

insert into tbl_itensCompras (idItemcompra, idMedicamento, quantidade, valorUnitario, valorTotal) values
(1, 1, 50, 1.50, 75.00),
(1, 2, 50, 2.00, 100.00),
(2, 3, 100, 1.00, 100.00),
(3, 4, 30, 3.00, 90.00),
(4, 5, 40, 4.00, 160.00);


insert into tbl_venda (datavenda, dataentrega, totalnota, formapagamento) values
('2025-10-10', '2025-10-10', '120.00', 'dinheiro'),
('2025-10-11', '2025-10-11', '200.00', 'cartao'),
('2025-10-12', '2025-10-12', '150.00', 'boleto'),
('2025-10-13', '2025-10-13', '300.00', 'cartao'),
('2025-10-14', '2025-10-14', '250.00', 'dinheiro');


insert into itensVenda (idvenda, idmedicamento, quantidade, valorunitario, valortotal) values
(1, 1, 10, 2.50, 25.00),
(1, 2, 20, 3.50, 70.00),
(2, 3, 30, 2.00, 60.00),
(3, 4, 10, 5.50, 55.00),
(4, 5, 20, 7.00, 140.00);


insert into estoqueMedicamento (idmedicamento, descricao, dataultimacompra, quantidadeestoque, valorcusto, valorvenda) values
(1, 'paracetamol 500mg', '2025-10-01', 90, 1.50, 2.50),
(2, 'ibuprofeno 200mg', '2025-09-28', 60, 2.00, 3.50),
(3, 'dipirona 500mg', '2025-10-05', 120, 1.00, 2.00),
(4, 'amoxicilina 500mg', '2025-10-03', 50, 3.00, 5.50),
(5, 'losartana 50mg', '2025-10-06', 20, 4.00, 7.00);

-- view

 create view vw_medicEstoque_preco as 
 select idMedicamento as ID, nomeMedEstoque, descricao, valorVenda as Valor_Unitario from medicamentoEstoque;
 
 create view vw_medicEstoque_quant as
 select idMedicamento as ID, nomeMedEstoque, descricao, quantidadeEstoque as quantidade from medicamentoEstoque;
 
 -- Procedure
 
 DELIMITER $$
 CREATE PROCEDURE sp_venda (cod int)
 BEGIN
	INSERT INTO venda
    SELECT idVenda, dataVenda, dataEntrega, totalNota, formaPagamento FROM itensVenda
    WHERE idVenda = cod;
    DELETE FROM medicamentoEstoque WHERE idVenda = cod;
END$$
DELIMITER ;

CREATE PROCEDURE proc_addDrog (nomeDrog varchar(50), cnpjDrog char(14), rDrog varchar(30), nDrog int, comDrog varchar(50),
 baiDrog varchar(50), cepDrog int, cidDrog varchar(50), estDrog varchar(50))
	INSERT INTO drogaria (nomeDrogaria, cnpj, rua, numero, complemento, bairro, cep, cidade, estado)
		VALUES (nomeDrog, cnpjDrog, rDrog, nDrog, comDrog, baiDrog, cepDrog, cidDrog, estDrog);
        
CREATE PROCEDURE proc_addForn (nomeForn varchar(50), cnpjForn char(14), inscEstForn int(9), rForn varchar(30), nForn int,
 compForn varchar(50), baiForn varchar(50), cepForn int, cidForn varchar(50), estForn varchar(50))
	INSERT INTO tbl_fornecedor (nomeFormecedor, cnpj, inscricaoEstadual, rua, numero, complemento, bairro, cep, cidade, estado)
		VALUES (nomeForn, cnpjForn, inscEstForn, rForn, nForn, compForn, baiForn, cepForn, cidForn, estForn);

CREATE PROCEDURE proc_addMedic (nomeMedic varchar(50), descricaoMedic varchar(50), dataultcompMedic varchar(10), quantEstoqueMedic int,
 vCustoMedic decimal(10,2), vVendaMedic decimal(10,2))
	INSERT INTO tbl_medicamento ( nomeMed, descricao, dataUltimaCompra, quantidadeEstoque, valorCusto, valorVenda)
		VALUES (nomeMedic, descricaoMedic, dataultcompMedic, quantEstoqueMedic, vCustoMedic, vVendaMedic);
        
DELIMITER $$

CREATE PROCEDURE proc_inserir_compra (p_idCompra int, p_numeroNotaFiscal int, p_dataCompra varchar(50), p_dataEntrega varchar(50), p_totalNota varchar(50), p_formaPagamento varchar(50))
BEGIN
    INSERT INTO tbl_compras (idCompra, numeroNotaFiscal, dataCompra, dataEntrega, totalNota, formaPagamento
    ) VALUES (p_idCompra, p_numeroNotaFiscal, p_dataCompra, p_dataEntrega, p_totalNota, p_formaPagamento);
END $$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE proc_inserir_itemVenda (p_idItemVenda int, p_quantidade int, p_valorUnitario double, p_valorTotal double)
BEGIN
    INSERT INTO itensVenda (idItemVenda, quantidade, valorUnitario, valorTotal) 
    VALUES (p_idItemVenda, p_quantidade, p_valorUnitario, p_valorTotal);
END $$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE proc_inserir_medicamentoEstoque (p_idMedicamento int, p_nomeMed varchar(50), p_descricao varchar(50), p_dataUltimoCompra varchar(10), p_quantidadeEstoque int, p_valorCusto double, p_valorVenda double)
BEGIN
    INSERT INTO medicamentoEstoque (idMedicamento, nomeMedEstoque, descricao, dataUltimoCompra, quantidadeEstoque, valorCusto, valorVenda) 
    VALUES (p_idMedicamento, p_nomeMed, p_descricao, p_dataUltimoCompra, p_quantidadeEstoque, p_valorCusto, p_valorVenda);
END $$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE InserirVenda (p_idVenda int, p_dataVenda varchar(10), p_dataEntrega varchar(10), p_totalNota varchar(50), p_formaPagamento varchar(50))
BEGIN
INSERT INTO venda (idVenda, dataVenda, dataEntrega, totalNota, formaPagamento)
   VALUES (p_idVenda, p_dataVenda, p_dataEntrega, p_totalNota, p_formaPagamento);
END $$

DELIMITER ;

-- Exemplo de sintaxe para MySQL/MariaDB.
-- Pode variar ligeiramente para SQL Server, PostgreSQL, Oracle, etc.

DELIMITER $$

CREATE PROCEDURE proc_InserirItemCompra (p_idItemCompra int, p_quantidade int, p_valorUnitario decimal(10,2))
BEGIN
    DECLARE v_valorTotal decimal(10,2);
    SET v_valorTotal = p_quantidade * p_valorUnitario;
    INSERT INTO tbl_itensCompras (idItemCompra, quantidade, valorUnitario, valorTotal)
    VALUES (p_idItemCompra, p_quantidade, p_valorUnitario, v_valorTotal);
END $$

DELIMITER ;

-- Triggers

DELIMITER $$

CREATE TRIGGER trg_atualiza_total_compra
AFTER INSERT ON tbl_itensCompras
FOR EACH ROW
BEGIN
    -- Atualiza o campo 'totalNota' na tabela tbl_compras
    -- O valor total do item inserido (NEW.valorTotal) é somado ao total existente.
    UPDATE tbl_compras
    SET totalNota = CAST(totalNota AS DECIMAL(10, 2)) + NEW.valorTotal
    WHERE idCompra = NEW.idCompra;
END$$

DELIMITER ;
