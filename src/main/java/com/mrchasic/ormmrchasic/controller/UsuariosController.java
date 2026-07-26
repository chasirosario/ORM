package com.mrchasic.ormmrchasic.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mrchasic.ormmrchasic.entity.UsuariosMrchasic;
import com.mrchasic.ormmrchasic.service.UsuariosService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {

    private final UsuariosService usuariosService;

    public UsuariosController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @GetMapping
    public List<UsuariosMrchasic> listarUsuarios() {
        return usuariosService.listarUsuarios();
    }
}