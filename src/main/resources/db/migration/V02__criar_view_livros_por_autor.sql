CREATE OR REPLACE VIEW vw_livros_por_autor AS
SELECT 
    a.id_autor,
    a.nome AS nome_autor,
    l.id_livro,
    l.titulo,
    l.edicao,
    l.ano_publicacao,
    STRING_AGG(DISTINCT ass.descricao, ', ' ORDER BY ass.descricao) AS assuntos
FROM 
    autor a
    INNER JOIN livro_autor la ON a.id_autor = la.id_autor
    INNER JOIN livro l ON la.id_livro = l.id_livro
    LEFT JOIN livro_assunto las ON l.id_livro = las.id_livro
    LEFT JOIN assunto ass ON las.id_assunto = ass.id_assunto
GROUP BY 
    a.id_autor,
    a.nome,
    l.id_livro,
    l.titulo,
    l.edicao,
    l.ano_publicacao
ORDER BY 
    a.nome,
    l.titulo;
