package com.mycompany.project_yml.domain;

import com.mycompany.project_yml.domain.enumeration.Estado;
import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

// @Document: indica que es un documento en mongo
@Document(collection = "tipo_documento")

public class TipoDocumento implements Serializable {

    @Serial
    private  static  final long serialVersionUID = 1L;

    @Id // Indica que este campo es el identificador unico del documento mongo
    private String id;

    @Nonnull
    @Field("sigla")
    @Indexed(unique = true, name = "idx_unique_silga")
    @Size(max = 10)
    private String sigla;

    @Nonnull
    @Field("nombre_documento")
    @Indexed(unique = true, name = "idx_unique_nombre_documento")
    @Size(max = 100)
    private String nombreDocumento;

    @Nonnull
    @Field("estado")
    private Estado estado;

    @DBRef// indica que este campo es una referencia a otro documento en mongo
    @Field("clientes")
    private Set<Cliente> clientes = new HashSet<>();

    public TipoDocumento(String id, @Nonnull String sigla, @Nonnull String nombreDocumento, @Nonnull Estado estado) {
        this.sigla = sigla;
        this.id = id;
        this.nombreDocumento = nombreDocumento;
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Nonnull
    public String getSigla() {
        return sigla;
    }

    public void setSigla(@Nonnull String sigla) {
        this.sigla = sigla;
    }

    @Nonnull
    public String getNombreDocumento() {
        return nombreDocumento;
    }

    public void setNombreDocumento(@Nonnull String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    @Nonnull
    public Estado getEstado(){
        return estado;
    }

    public void setEstado(@Nonnull Estado estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TipoDocumento that = (TipoDocumento) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "TipoDocumento{" +
                "id='" + id + '\'' +
                ", sigla='" + sigla + '\'' +
                ", nombreDocumento='" + nombreDocumento + '\'' +
                ", estado=" + estado +
                '}';
    }
}
