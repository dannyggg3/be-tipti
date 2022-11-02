package com.digitalsystemfroup.tipti.exception;

import javax.servlet.http.HttpServletRequest;

import com.digitalsystemfroup.tipti.utils.EcReturn;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class ExceptionHandling {

    //private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    /**
     * Interceptar excepciones comerciales y devolver información de excepciones comerciales
     * @param ex
     * @return
     */

    public ExceptionHandling() {

    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler
    @ResponseBody
    public static EcReturn notFoundRequest(HttpServletRequest request,Exception ae_exception)
    {
        EcReturn vl_return = new EcReturn();
        if(ae_exception != null)
        {
            vl_return.setCorrectProcess(false);

            String ls_message = "EC: "+ae_exception.getMessage();

            vl_return.setMessage(ls_message);
            vl_return.setData(ls_message);
        }
        else
        {
            vl_return.setCorrectProcess(false);
            vl_return.setMessage("S/D");
            vl_return.setData(ae_exception);
        }
        return vl_return;
    }

    /**
     * Description: Exception Handling
	 * Author: Victor Espinoza de los Monteros
	 * Date: 21/04/2022
     * @param ae_exception
     * @return
     */
 
    public static EcReturn get(Exception ae_exception)
    {
        EcReturn vl_return = new EcReturn();
        if(ae_exception != null)
        {
            vl_return.setCorrectProcess(false);

            String ls_message = "EC: "+ae_exception.getMessage();

            vl_return.setMessage(ls_message);
            vl_return.setData(ls_message);
        }
        else
        {
            vl_return.setCorrectProcess(false);
            vl_return.setMessage("S/D");
            vl_return.setData(ae_exception);
        }
        return vl_return;
    }
    
}
