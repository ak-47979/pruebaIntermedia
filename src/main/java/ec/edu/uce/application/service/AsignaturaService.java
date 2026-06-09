package ec.edu.uce.application.service;



import ec.edu.uce.domain.model.Asignatura;
import ec.edu.uce.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;


@ApplicationScoped
@Transactional
public class AsignaturaService {
    @Inject
    private AsignaturaRepository asignaturaRepository;

    public void insertar(Asignatura asignatura) {
        this.asignaturaRepository.insertar(asignatura);
    }
    public Asignatura buscarAsignaturaCodigo(Integer codAsignatura) {
        return this.asignaturaRepository.buscarAsignaturaCodigo(codAsignatura);
    }
    public void actualizar(Asignatura asignatura) {
        this.asignaturaRepository.actualizar(asignatura);
    }
    public void eliminar(Integer codAsignatura) {
        this.asignaturaRepository.eliminar(codAsignatura);
    }
    
    public void buscarPorTextoDeterminado(String texto) {
        this.asignaturaRepository.buscarPorTextoDeterminado(texto);
    }

}
