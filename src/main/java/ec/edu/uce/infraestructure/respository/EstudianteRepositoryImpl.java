package ec.edu.uce.infraestructure.respository;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

public class EstudianteRepositoryImpl implements EstudianteRepository{
    @Inject
    private EntityManager em;
   
    @Override
    public void insertar(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante buscEstudiante(Integer codInteger) {
        return this.em.find( Estudiante.class, codInteger);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
         this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer codEstudiante) {
       
    }

}
