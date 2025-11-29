package org.example.internintelligenceportfolioapi.exceptions;

import org.aspectj.bridge.IMessage;

public class ResourceAlreadyExistsException extends PortfolioException{

    public ResourceAlreadyExistsException(String resource, String field, Object value) {

        super(String.format("%s already exists with %s: '%s'",resource, field, field));
    }
}
