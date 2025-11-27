package org.uv.TCSWPractica05;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 *
 * @author pedro
 */
@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {

    @Autowired
    private RepositoryEmpleados repositoryEmpleados;

    @GetMapping()
    public List<Empleados> list() {
        return repositoryEmpleados.findAll();
    }

    @GetMapping("/{id}")
    public Empleados get(@PathVariable Long id) {
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        if (!optionalEmpleado.isEmpty()) {
            return optionalEmpleado.get();
        } else {
            return null;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleados> put(@PathVariable Long id, @RequestBody Empleados emp) {
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        Empleados empUpdate = optionalEmpleado.get();
        
        empUpdate.setNombre(emp.getNombre());
        empUpdate.setDireccion(emp.getDireccion());
        empUpdate.setTelefono(emp.getTelefono());
        
        repositoryEmpleados.save(empUpdate);
        return ResponseEntity.ok(empUpdate);
    }

    @PostMapping
    public ResponseEntity<Empleados> post(@RequestBody Empleados emp) {
        Empleados empNew = repositoryEmpleados.save(emp);
        return ResponseEntity.ok(empNew);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Empleados> delete(@PathVariable Long id) {
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        Empleados empleadoEliminado = optionalEmpleado.get();
        repositoryEmpleados.deleteById(id);
        return ResponseEntity.ok(empleadoEliminado);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Error message")
    public void handleError() {
    }

}
