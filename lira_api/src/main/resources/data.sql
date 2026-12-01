
-- ==========================================
-- ENDEREÇOS
-- ==========================================

INSERT INTO endereco (
    id_endereco,
    endereco_cep,
    endereco_logradouro,
    endereco_numero,
    endereco_complemento
) VALUES
      (1, '04105061', 'Rua Topázio', '258', '2 andar'),
      (2, '08410000', 'Rua das Flores', '120', 'Casa'),
      (3, '01001000', 'Praça da Sé', '100', NULL),
      (4, '04538000', 'Avenida Brigadeiro Faria Lima', '1500', 'Conjunto 12'),
      (5, '03310000', 'Rua Itapura', '850', 'Apartamento 34');


-- ==========================================
-- AJUSTE DOS IDs AUTO INCREMENTÁVEIS
-- ==========================================

ALTER TABLE endereco ALTER COLUMN id_endereco RESTART WITH 6;

