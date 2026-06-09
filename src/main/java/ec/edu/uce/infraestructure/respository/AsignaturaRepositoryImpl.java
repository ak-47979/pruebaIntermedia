package ec.edu.uce.infraestructure.respository;

import ec.edu.uce.domain.model.Asignatura;
import ec.edu.uce.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AsignaturaRepositoryImpl implements AsignaturaRepository {
    @Inject
    private EntityManager em;

    @Override
    public void insertar(Asignatura asignatura) {
        
        this.em.persist(asignatura);
    }

    @Override
    public Asignatura buscarAsignaturaCodigo(Integer codAsignatura) {
      
        return this.em.find(Asignatura.class, codAsignatura);
    }

    @Override
    public void actualizar(Asignatura asignatura) {
        this.em.merge(asignatura);
        
    }

    @Override
    public void eliminar(Integer codAsignatura) {
       this.em.remove(this.buscarAsignaturaCodigo(codAsignatura));
        
    }

    @Override
    //Metodo que empiece por M
    public void buscarPorTextoDeterminado(String texto) {
        TypedQuery<Asignatura> query = this.em.createQuery("SELECT a FROM Asignatura a WHERE a.nombre LIKE :texto", Asignatura.class);
        query.setParameter("texto", texto);
        query.getResultList().forEach(System.out::println);
    }

    @Override
    //metodo que cuente asignaturas
    public void contar(Asignatura asignatura) {
        TypedQuery<Asignatura> query = this.em.createQuery("SELECT COUNT(A) FROM Asignatura ", Asignatura.class);
        query.getSingleResult();
    }

}
