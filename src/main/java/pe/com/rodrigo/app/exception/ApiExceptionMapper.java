package pe.com.rodrigo.app.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;

@Provider
public class ApiExceptionMapper implements ExceptionMapper<RuntimeException> {
    @Override
    public Response toResponse(RuntimeException ex) {
        int status = (ex instanceof NotFoundException) ? 404 : 400;
        return Response.status(status).entity(Map.of("error", ex.getMessage())).build();
    }
}

