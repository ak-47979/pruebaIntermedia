package ec.edu.uce.infraestructure.respository;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import java.lang.annotation.ElementType;
import jakarta.interceptor.InterceptorBinding;
import jakarta.persistence.GenerationType;


@InterceptorBinding
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditoria {
    
}
