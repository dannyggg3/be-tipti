package com.digitalsystemfroup.tipti.utils;

import java.util.Locale;

import org.springframework.context.support.ResourceBundleMessageSource;
public class EcMessage {
    
    final ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
    
    public EcMessage() {
       
        messageSource.setBasename("static/lang/messages");
        messageSource.setDefaultEncoding("UTF-8");
    }

    public String getMessage(final String ae_key, final Locale ae_language){
        try {
            return  messageSource.getMessage(ae_key, null, ae_language);
        } catch (Exception e) {
            return e.getMessage();
        }
    }

}
