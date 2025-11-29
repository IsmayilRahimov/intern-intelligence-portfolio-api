package org.example.internintelligenceportfolioapi.exceptions;

public class ResourceNotFoundException extends PortfolioException{

    public ResourceNotFoundException(String resource ,String field,Object value){
        super(String.format("%s not found with %s: '%s'",resource, field, value));

    }


}
