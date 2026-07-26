package com.mrchasic.ormmrchasic.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mrchasic.ormmrchasic.entity.UsuariosMrchasic;
import com.mrchasic.ormmrchasic.repository.UsuariosRepository;

@Service
public class UsuariosServiceImpl implements UsuariosService {

    private final UsuariosRepository usuariosRepository;

    public UsuariosServiceImpl(UsuariosRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
    }

    @Override
    public List<UsuariosMrchasic> listarUsuarios() {
        return usuariosRepository.findAll();
    }
}