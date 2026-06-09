package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.AsignaturaService;
import ec.edu.uce.domain.model.Asignatura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;


@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }
    public static class App implements QuarkusApplication {
        @Inject
        AsignaturaService asignaturaService;
        @Override
        public int run(String... args) throws Exception {
           
           
            System.out.println("Conexion exitosa a la base de datos");
            Asignatura asig = new Asignatura();
            asig.setNombre("Quimica");
            asig.setNivel("Avanzado");
            asig.setNumeroCreditos("5");
            asig.setFechaCreacion(LocalDate.now());
            System.out.println(asig);
         
            //crear
            System.out.println("Insertar");
            asignaturaService.insertar(asig);
            //Buscar
            System.out.println("Buscar");
            asignaturaService.buscarAsignaturaCodigo(1);

            //Actualizar
            System.out.println("Actualizar");
            asignaturaService.actualizar(asig);
            //Buscarpor Texto
            System.out.println("Buscarpor texto");
            asignaturaService.buscarPorTextoDeterminado("M");
            //eliminar
          //  asignaturaService.eliminar(1);

         
            return 0;
        }
    }
}
