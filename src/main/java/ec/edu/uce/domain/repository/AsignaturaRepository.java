package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Asignatura;

public interface AsignaturaRepository {

    public void insertar(Asignatura asignatura);
    public Asignatura buscarAsignaturaCodigo(Integer codAsignatura);
    public void actualizar(Asignatura asignatura);
    public void eliminar(Integer codAsignatura);
    public void buscarPorTextoDeterminado(String texto);
    public void contar(Asignatura asignatura);
} 