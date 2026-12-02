-- Script DDL para Microsoft SQL Server
-- Execute este script ANTES de subir a aplicação (ddl-auto=validate).

IF DB_ID('EscolaDB') IS NULL
    CREATE DATABASE EscolaDB;
GO

USE EscolaDB;
GO

IF OBJECT_ID('dbo.justificativa_ausencia', 'U') IS NOT NULL
    DROP TABLE dbo.justificativa_ausencia;
GO

CREATE TABLE dbo.justificativa_ausencia (
    id               BIGINT IDENTITY(1,1) NOT NULL,
    matricula_aluno  VARCHAR(20)          NOT NULL,
    motivo           VARCHAR(20)          NOT NULL,
    data_inicio      DATE                 NOT NULL,
    dias_afastamento INT                  NOT NULL,
    data_fim         DATE                 NOT NULL,
    status           VARCHAR(20)          NOT NULL,
    CONSTRAINT pk_justificativa_ausencia PRIMARY KEY (id),
    CONSTRAINT ck_justificativa_motivo
        CHECK (motivo IN ('SAUDE', 'TRABALHO', 'LUTO', 'OUTRO')),
    CONSTRAINT ck_justificativa_status
        CHECK (status IN ('EM_ANALISE', 'ACEITO', 'RECUSADO')),
    CONSTRAINT ck_justificativa_dias CHECK (dias_afastamento >= 1)
);
GO
