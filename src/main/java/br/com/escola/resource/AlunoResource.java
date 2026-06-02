package br.com.escola.resource;

import br.com.escola.dao.AlunoDAO;
import br.com.escola.model.Aluno;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Recurso REST responsável pelas operações CRUD da entidade {@link Aluno}.
 * Mapeamento dos endpoints:
 * <pre>
 *   GET    /api/alunos              -> {@link #listar()}
 *   GET    /api/alunos/{matricula}  -> {@link #buscar(int)}
 *   POST   /api/alunos              -> {@link #inserir(Aluno)}
 *   PUT    /api/alunos/{matricula}  -> {@link #atualizar(int, Aluno)}
 *   DELETE /api/alunos/{matricula}  -> {@link #remover(int)}
 * </pre>
 *
 * Todos os métodos consomem e produzem JSON ({@code application/json}).
 *
 * @author Equipe Escola
 */
@Path("/alunos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlunoResource {

    private static final Logger LOG = Logger.getLogger(AlunoResource.class.getName());
    private final AlunoDAO dao = new AlunoDAO();

    @GET
    public Response listar() {
        try {
            List<Aluno> alunos = dao.listar();
            return Response.ok(alunos).build();

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Erro ao listar alunos", e);
            return erroInterno("Erro ao listar alunos: " + e.getMessage());
        }
    }

    @GET
    @Path("/{matricula}")
    public Response buscar(@PathParam("matricula") int matricula) {
        try {
            Aluno aluno = dao.buscarPorMatricula(matricula);

            if (aluno == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(mensagem("Aluno com matrícula " + matricula + " não encontrado."))
                        .build();
            }
            return Response.ok(aluno).build();

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Erro ao buscar aluno", e);
            return erroInterno("Erro ao buscar aluno: " + e.getMessage());
        }
    }

    @POST
    public Response inserir(Aluno aluno) {

        if (aluno == null
                || aluno.getMatricula() <= 0
                || aluno.getNome()  == null || aluno.getNome().trim().isEmpty()
                || aluno.getEmail() == null || aluno.getEmail().trim().isEmpty()) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(mensagem("Dados inválidos. Informe matrícula, nome, idade e e-mail."))
                    .build();
        }

        try {
            if (dao.buscarPorMatricula(aluno.getMatricula()) != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity(mensagem("Já existe um aluno com a matrícula " + aluno.getMatricula()))
                        .build();
            }

            boolean ok = dao.inserir(aluno);
            if (ok) {
                return Response.status(Response.Status.CREATED)
                        .entity(aluno)
                        .build();
            }
            return erroInterno("Não foi possível inserir o aluno.");

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Erro ao inserir aluno", e);
            return erroInterno("Erro ao inserir aluno: " + e.getMessage());
        }
    }

    @PUT
    @Path("/{matricula}")
    public Response atualizar(@PathParam("matricula") int matricula, Aluno aluno) {

        if (aluno == null
                || aluno.getNome()  == null || aluno.getNome().trim().isEmpty()
                || aluno.getEmail() == null || aluno.getEmail().trim().isEmpty()) {

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(mensagem("Dados inválidos. Informe nome, idade e e-mail."))
                    .build();
        }

        aluno.setMatricula(matricula);

        try {
            boolean atualizado = dao.atualizar(aluno);

            if (!atualizado) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(mensagem("Aluno com matrícula " + matricula + " não encontrado."))
                        .build();
            }
            return Response.ok(aluno).build();

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Erro ao atualizar aluno", e);
            return erroInterno("Erro ao atualizar aluno: " + e.getMessage());
        }
    }

    @DELETE
    @Path("/{matricula}")
    public Response remover(@PathParam("matricula") int matricula) {
        try {
            boolean removido = dao.remover(matricula);

            if (!removido) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(mensagem("Aluno com matrícula " + matricula + " não encontrado."))
                        .build();
            }
            return Response.ok(mensagem("Aluno " + matricula + " removido com sucesso.")).build();

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Erro ao remover aluno", e);
            return erroInterno("Erro ao remover aluno: " + e.getMessage());
        }
    }

    private Object mensagem(String texto) {
        return new java.util.HashMap<String, String>() {{
            put("mensagem", texto);
        }};
    }

    private Response erroInterno(String texto) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(mensagem(texto))
                .build();
    }
}
