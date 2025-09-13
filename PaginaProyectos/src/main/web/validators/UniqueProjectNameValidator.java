package com.aasencio.paginaproyectos.web.validators;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

import java.time.LocalDate;

@FacesValidator("dueDateValidator")
public class DueDateValidator implements Validator<Object> {

    @Override
    public void validate(FacesContext ctx, UIComponent comp, Object value) throws ValidatorException {
        if (value == null) return;
        LocalDate date = (LocalDate) value;
        if (date.isBefore(LocalDate.now())) {
            throw new ValidatorException(new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "La fecha debe ser hoy o futura", null));
        }
    }
}
