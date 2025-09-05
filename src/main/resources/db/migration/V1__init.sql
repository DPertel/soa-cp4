create extension if not exists "uuid-ossp";

create table if not exists instrutor (
    id uuid primary key default uuid_generate_v4(),
    created_at timestamp with time zone,
    updated_at timestamp with time zone,
    ativo boolean default true,
    nome varchar(255) not null,
    email varchar(255) not null,
    telefone varchar(50),
    cnh varchar(100) not null,
    especialidade varchar(30) not null,
    logradouro varchar(255) not null,
    numero varchar(50),
    complemento varchar(255),
    bairro varchar(255) not null,
    cidade varchar(255) not null,
    uf varchar(10) not null,
    cep varchar(30) not null,
    constraint uk_instrutor_email unique(email),
    constraint uk_instrutor_cnh unique(cnh)
);

create table if not exists aluno (
    id uuid primary key default uuid_generate_v4(),
    created_at timestamp with time zone,
    updated_at timestamp with time zone,
    ativo boolean default true,
    nome varchar(255) not null,
    email varchar(255) not null,
    telefone varchar(50) not null,
    cpf varchar(50) not null,
    logradouro varchar(255) not null,
    numero varchar(50),
    complemento varchar(255),
    bairro varchar(255) not null,
    cidade varchar(255) not null,
    uf varchar(10) not null,
    cep varchar(30) not null,
    constraint uk_aluno_email unique(email),
    constraint uk_aluno_cpf unique(cpf)
);

create table if not exists instrucao (
    id uuid primary key default uuid_generate_v4(),
    created_at timestamp with time zone,
    updated_at timestamp with time zone,
    ativo boolean default true,
    aluno_id uuid not null references aluno(id),
    instrutor_id uuid not null references instrutor(id),
    data_hora timestamp not null,
    status varchar(30) not null,
    motivo_cancelamento varchar(30)
);
