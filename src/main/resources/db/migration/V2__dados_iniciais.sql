
INSERT INTO categoria (nome, descricao) VALUES
    ('Programação', 'Desenvolvimento e engenharia de software'),
    ('Literatura Brasileira', 'Romances e contos de autores brasileiros'),
    ('Banco de Dados', 'Modelagem, SQL e administração de dados');

INSERT INTO autor (nome_autor, nacionalidade, biografia_autor) VALUES
    ('Robert C. Martin', 'Estadunidense', 'Engenheiro de software, um dos autores do Manifesto Ágil'),
    ('Eric Evans', 'Estadunidense', NULL),
    ('Machado de Assis', 'Brasileira', 'Fundador da Academia Brasileira de Letras'),
    ('Aluísio Azevedo', 'Brasileira', NULL),
    ('Ramez Elmasri', NULL, NULL),
    ('Shamkant Navathe', NULL, NULL);

INSERT INTO livros (titulo, categoria_id, isbn, ano_publicacao, quantidade_total, quantidade_disponivel, versao, criado_em) VALUES
    ('Código Limpo',              (SELECT id FROM categoria WHERE nome = 'Programação'),           '9788576082675', 2009, 3, 2, 0, CURRENT_TIMESTAMP),
    ('Domain-Driven Design',      (SELECT id FROM categoria WHERE nome = 'Programação'),           '9788550800653', 2016, 2, 2, 0, CURRENT_TIMESTAMP),
    ('Dom Casmurro',              (SELECT id FROM categoria WHERE nome = 'Literatura Brasileira'), '9788535910663', 1899, 4, 3, 0, CURRENT_TIMESTAMP),
    ('Memórias Póstumas de Brás Cubas', (SELECT id FROM categoria WHERE nome = 'Literatura Brasileira'), '9788535910670', 1881, 2, 2, 0, CURRENT_TIMESTAMP),
    ('O Cortiço',                 (SELECT id FROM categoria WHERE nome = 'Literatura Brasileira'), '9788508133556', 1890, 1, 0, 0, CURRENT_TIMESTAMP),
    ('Sistemas de Banco de Dados', (SELECT id FROM categoria WHERE nome = 'Banco de Dados'),       '9788543025001', 2018, 2, 2, 0, CURRENT_TIMESTAMP);

INSERT INTO livro_autor (livro_id, autor_id) VALUES
    ((SELECT id FROM livros WHERE isbn = '9788576082675'), (SELECT autor_id FROM autor WHERE nome_autor = 'Robert C. Martin')),
    ((SELECT id FROM livros WHERE isbn = '9788550800653'), (SELECT autor_id FROM autor WHERE nome_autor = 'Eric Evans')),
    ((SELECT id FROM livros WHERE isbn = '9788535910663'), (SELECT autor_id FROM autor WHERE nome_autor = 'Machado de Assis')),
    ((SELECT id FROM livros WHERE isbn = '9788535910670'), (SELECT autor_id FROM autor WHERE nome_autor = 'Machado de Assis')),
    ((SELECT id FROM livros WHERE isbn = '9788508133556'), (SELECT autor_id FROM autor WHERE nome_autor = 'Aluísio Azevedo')),
    ((SELECT id FROM livros WHERE isbn = '9788543025001'), (SELECT autor_id FROM autor WHERE nome_autor = 'Ramez Elmasri')),
    ((SELECT id FROM livros WHERE isbn = '9788543025001'), (SELECT autor_id FROM autor WHERE nome_autor = 'Shamkant Navathe'));

INSERT INTO leitor (nome, email, tipo_pessoa, logradouro, cidade, uf, cep, criado_em) VALUES
    ('Ana Souza',    'ana.souza@example.com',    'ALUNO',     'Rua das Flores, 100',     'Serra',      'ES', '29160-000', CURRENT_TIMESTAMP),
    ('Bruno Lima',   'bruno.lima@example.com',   'ALUNO',     'Avenida Central, 250',    'Vitória',    'ES', '29010-000', CURRENT_TIMESTAMP),
    ('Carla Mendes', 'carla.mendes@example.com', 'PROFESSOR', 'Rua do Porto, 32',        'Vila Velha', 'ES', '29100-000', CURRENT_TIMESTAMP),
    ('Diego Rocha',  'diego.rocha@example.com',  'PROFESSOR', 'Rua Sete de Setembro, 8', 'Cariacica',  'ES', '29140-000', CURRENT_TIMESTAMP);

INSERT INTO emprestimo (livro_id, leitor_id, data_emprestimo, data_prevista_devolucao, data_devolucao, status) VALUES
    ((SELECT id FROM livros WHERE isbn = '9788576082675'), (SELECT id FROM leitor WHERE email = 'ana.souza@example.com'),
     DATEADD('DAY', -2, CURRENT_DATE), DATEADD('DAY', 5, CURRENT_DATE), NULL, 'ATIVO'),
    ((SELECT id FROM livros WHERE isbn = '9788508133556'), (SELECT id FROM leitor WHERE email = 'bruno.lima@example.com'),
     DATEADD('DAY', -20, CURRENT_DATE), DATEADD('DAY', -13, CURRENT_DATE), NULL, 'ATIVO'),
    ((SELECT id FROM livros WHERE isbn = '9788535910663'), (SELECT id FROM leitor WHERE email = 'carla.mendes@example.com'),
     DATEADD('DAY', -5, CURRENT_DATE), DATEADD('DAY', 9, CURRENT_DATE), NULL, 'ATIVO'),
    ((SELECT id FROM livros WHERE isbn = '9788550800653'), (SELECT id FROM leitor WHERE email = 'diego.rocha@example.com'),
     DATEADD('DAY', -30, CURRENT_DATE), DATEADD('DAY', -16, CURRENT_DATE), DATEADD('DAY', -12, CURRENT_DATE), 'DEVOLVIDO');

INSERT INTO multas (tipo_multa, emprestimo_id, leitor_id, data_multa, data_pagamento_multa, valor_multa, dias_atraso)
SELECT 'ATRASO', e.id, e.leitor_id, e.data_devolucao, NULL, 2.00, 4
FROM emprestimo e
JOIN leitor l ON l.id = e.leitor_id
WHERE l.email = 'diego.rocha@example.com';
