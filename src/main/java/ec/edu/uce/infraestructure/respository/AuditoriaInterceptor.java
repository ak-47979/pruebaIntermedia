package ec.edu.uce.infraestructure.respository;

import io.quarkus.logging.Log;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditoria
@Interceptor

public class AuditoriaInterceptor {
    @AroundInvoke
    public Object verificaConsulta(InvocationContext context) throws Exception{
        System.out.println("Auditando consultas");
        Long inicio = System.currentTimeMillis();
        Thread.sleep(10000);
        Long fin = System.currentTimeMillis();

        Long tiempoTotal = fin-inicio;
        System.out.println("Tiempo transcurrido por consulta" + tiempoTotal);

        Object []args = context.getParameters();
        




        return context.proceed();

    }
}
