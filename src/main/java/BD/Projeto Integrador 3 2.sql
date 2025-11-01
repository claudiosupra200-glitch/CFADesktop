create database BD_projeto;
use BD_projeto;


create table tbl_usuario(
id_usuario int auto_increment not null,
nomeUsuario varchar(70) not null,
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
idItemCompra int not null,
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



create table drogaria (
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

alter table venda rename to tbl_venda;

create table Venda (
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
foreign key (idvenda) references tbl_venda(idvenda),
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


create table estoqueMedicamento (
idMedicamento int primary key,
descricao varchar(50) not null,
dataUltimaCompra date not null,
quantidadeEstoque int not null,
valorCusto decimal(10,2) not null,
valorVenda decimal(10,2) not null,
foreign key (idmedicamento) references tbl_medicamento(idmedicamento)
);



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


insert into itensvenda (idvenda, idmedicamento, quantidade, valorunitario, valortotal) values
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
