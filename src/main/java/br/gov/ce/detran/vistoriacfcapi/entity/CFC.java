package br.gov.ce.detran.vistoriacfcapi.entity;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cfc")
@SQLDelete(sql = "UPDATE cfc SET ativo = false WHERE id = ?")
@Where(clause = "ativo = true")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
public class CFC extends Entidade implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_fk", nullable = false)
    private Usuario usuario;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_endereco_fk", nullable = false)
    private Endereco endereco;

    @Column(name = "cnpj", nullable = false, unique = true, length = 14)
    private String cnpj;

    @Column(name = "centro_de_formacao", nullable = false, length = 100)
    private String centroDeFormacao;

    @Column(name = "nome_fantasia", nullable = false, length = 100)
    private String fantasia;

    @Column(name = "tipo", nullable = false, length = 50)
    private String tipo;

    @Column(name = "telefone", nullable = false, length = 100)
    private String telefone;

    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Column(nullable = false)
    private boolean ativo = true;

    public void setCnpj(String cnpj) {
        this.cnpj = (cnpj == null) ? null : cnpj.replaceAll("\\D", "");
    }

    @ElementCollection
    @CollectionTable(
    name = "cfc_telefones",
    joinColumns = @JoinColumn(name = "cfc_id")
)
    @Column(name = "telefone", nullable = false)
    private List<String> telefones = new ArrayList<>();

}

