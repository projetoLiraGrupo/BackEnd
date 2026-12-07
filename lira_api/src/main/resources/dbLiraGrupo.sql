-- Banco MySQL local da API Lira.
--
-- As TABELAS não são criadas aqui: o Hibernate cria e atualiza todas a partir das entidades
-- (spring.jpa.hibernate.ddl-auto=update) na primeira vez que o backend sobe. Este script só
-- prepara o banco. Rode uma vez:
--
--   mysql -u root -p < src/main/resources/dbLiraGrupo.sql
--
-- Usando o root, o passo é opcional: a URL do perfil mysql tem createDatabaseIfNotExist=true.
--
-- O modelo conceitual antigo (colunas idAluno, fkEndereco...) não corresponde às entidades atuais
-- (id_aluno, fk_endereco...) e foi retirado daqui: rodá-lo no banco da aplicação quebraria o
-- Hibernate. Ele continua no repositório do front, em DataBase/dbLiraGrupo.sql (banco dbLiraGrupo).

CREATE DATABASE IF NOT EXISTS lira_paulistana
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Opcional: usuário próprio da aplicação em vez do root. Troque a senha e rode o backend com
-- DB_USERNAME=lira_app e DB_PASSWORD=<a senha escolhida>.
-- CREATE USER IF NOT EXISTS 'lira_app'@'localhost' IDENTIFIED BY 'troque-esta-senha';
-- GRANT ALL PRIVILEGES ON lira_paulistana.* TO 'lira_app'@'localhost';
-- FLUSH PRIVILEGES;

-- Para recomeçar do zero (apaga todos os dados):
-- DROP DATABASE lira_paulistana;
