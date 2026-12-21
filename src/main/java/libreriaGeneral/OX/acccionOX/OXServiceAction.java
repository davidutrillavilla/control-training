package libreriaGeneral.OX.acccionOX;

import libreriaGeneral.util.Respuesta;
import libreriaGeneral.util.exception.ValidationErrorException;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public abstract class OXServiceAction<J> extends OXViewBaseAction<J> {

    private static final Logger log = Logger.getLogger(OXServiceAction.class.getName());

    private static final String ERROR_SERVIDOR = "Ha ocurrido un error desconocido. Consulte al administrador";

    public OXServiceAction() {

    }

    protected void executeAction() throws Exception {

        try {

            Respuesta respuesta = this.invokeService(this.json);

            this.validateResponse(respuesta);

            this.handleResponse(respuesta);

        }catch(ValidationErrorException var2) {

            throw var2;

        }catch (Exception var3){

            log.log(Level.SEVERE, "Error en la acción " + getClass().getName(), var3);
            throw new ValidationErrorException("Error real: " + var3.getMessage());

        }
    }

    protected abstract Respuesta invokeService(J var1) throws SQLException, IllegalAccessException;

    protected abstract void handleResponse(Respuesta var1);
}
