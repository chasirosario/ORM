package com.mrchasic.ormmrchasic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mrchasic.ormmrchasic.entity.UsuariosMrchasic;

public interface UsuariosRepository extends JpaRepository<UsuariosMrchasic, String> {

}