package com.practica.postman.services;

import com.practica.postman.Mappers.estudianteMapper;
import com.practica.postman.Request.EstudianteRequest;
import com.practica.postman.models.EstudianteEntity;
import com.practica.postman.repositories.estudianteRepositories;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@AllArgsConstructor
@Service




public class estudianteSesrviceImpl implements estudianteServiceInterface{

    @Autowired
    private final estudianteRepositories repository;

    @Autowired
    private final estudianteMapper mapper;

    @Override
    public List<EstudianteEntity> getEstudiante() {
        var estudiantes = repository.findAll();
        return estudiantes;
    }

    @Override
    public EstudianteEntity getEstudiantePorId(long Id){
        return repository.findById(Id).orElse(null);
    }

    @Override
    public EstudianteEntity guardarEstudiante(EstudianteRequest request){
        EstudianteEntity estudiante=mapper.toEntity(request);
        return repository.save(estudiante);
    }

    @Override
    public EstudianteEntity actualizarEstudiante(long id, EstudianteEntity estudianteActualizado) {
        // 1. Buscar el estudiante existente por el ID (que viene de la URL)
        EstudianteEntity estudianteExistente = getEstudiantePorId(id); // O usar el repositorio: estudianteRepository.findById(id).orElse(null);

        // 2. Verificar si el estudiante fue encontrado
        if (estudianteExistente == null) {
            // En un código robusto, deberías lanzar una excepción o manejar este caso.
            // Por ahora, retornamos null o el objeto vacío que uses para errores.
            return null;
        }

        // 3. Aplicar los nuevos datos del objeto 'estudianteActualizado' al objeto 'existente'

        // **NOTA IMPORTANTE:**
        // Normalmente, el ID de un registro NO cambia. Pero si necesitas actualizarlo:

        // Aplicamos los demás campos nuevos:
        estudianteExistente.setNombre(estudianteActualizado.getNombre());
        estudianteExistente.setApellido(estudianteActualizado.getApellido());
        estudianteExistente.setCorreo(estudianteActualizado.getCorreo());

        // Corregimos el error: se usa el documento del objeto nuevo, no el 'id'
        estudianteExistente.setDocumento(estudianteActualizado.getDocumento());

        // 4. PERSISTIR (GUARDAR) el objeto modificado en la base de datos
        return repository.save(estudianteExistente);
    }


    @Override
    public boolean eliminarEstudiante(long id){
        EstudianteEntity estudiante= getEstudiantePorId(id);
        if (estudiante==null){
            return false;
        }else {
            repository.delete(estudiante);
            return true;
        }
    }


}
