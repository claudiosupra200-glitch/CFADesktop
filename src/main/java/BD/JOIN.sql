use cfa_database;

SELECT
    nc.codigoNotaCompra,
    nc.dataCompra,
    nc.totalCompra,
    nc.statusCompra,
    nc.formaPagamento,
    f.codigoFornecedor,
    f.nomeFornecedor
FROM NotaCompra AS nc
         INNER JOIN Fornecedor AS f
                    ON nc.codigoFornecedor = f.codigoFornecedor;

SELECT
    ic.codigoItemCompra,
    ic.codigoNotaCompra,
    m.codigoMedicamento,
    m.nomeMedicamento,
    ic.qtdMedicamento,
    ic.valorUnitMedicamento,
    ic.valorTotMedicamento
FROM ItemCompra AS ic
         INNER JOIN Medicamento AS m
                    ON ic.codigoMedicamento = m.codigoMedicamento;

SELECT
    iv.codigoItemVenda,
    iv.codigoNotaVenda,
    m.codigoMedicamento,
    m.nomeMedicamento,
    iv.qtdMedicamento,
    iv.valorUnitMedicamento,
    iv.valorTotMedicamento
FROM ItemVenda AS iv
         INNER JOIN Medicamento AS m
                    ON iv.codigoMedicamento = m.codigoMedicamento;