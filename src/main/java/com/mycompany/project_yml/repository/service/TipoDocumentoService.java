package com.mycompany.project_yml.repository.service;

import com.mycompany.project_yml.domain.TipoDocumento;

import java.util.Optional;

public interface TipoDocumentoService {

    TipoDocumento save(TipoDocumento tipoDocumento);

    TipoDocumento update(TipoDocumento tipoDocumento);

    Optional<TipoDocumento> findOne(String id);
}
