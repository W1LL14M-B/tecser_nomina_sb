package com.william.spring.tecser.nomina.tecser_nomina.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.william.spring.tecser.nomina.tecser_nomina.model.Empleado;



public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}
