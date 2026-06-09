package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepository {
public void insertar(Estudiante estudiante);
public Estudiante buscEstudiante(Integer codInteger);
public void actualizar(Estudiante estudiante);
public void eliminar(Integer codEstudiante);

}
