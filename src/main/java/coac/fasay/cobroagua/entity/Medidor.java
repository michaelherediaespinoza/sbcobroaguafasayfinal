package coac.fasay.cobroagua.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.io.Serializable;
import java.sql.Date;

@Entity
@Table(name="TBL_MEDIDOR")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Medidor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "med_codigo")
    private int codigo;

    @Column(name = "med_numero")
    private String numero;

    @Column(name = "med_tipo")
    private String tipo;

    @Column(name = "med_estatus")
    private String estatus;

    @Column(name = "med_fechaIngreso")
    private Date fechaIngreso;

    //@ManyToOne
    //@PrimaryKeyJoinColumn
    // @OnDelete(action = OnDeleteAction.CASCADE)
    // cascade=CascadeType.ALL
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "cli_codigo", nullable = false)
    private Cliente cliente;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
