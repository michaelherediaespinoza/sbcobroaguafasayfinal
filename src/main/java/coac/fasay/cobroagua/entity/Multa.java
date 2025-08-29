package coac.fasay.cobroagua.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@Entity
@Table(name="TBL_MULTA")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Multa implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "mul_codigo")
    private int codigo;

    @Column(name = "mul_trabajo")
    private String trabajo;

    @Column(name = "mul_reunion")
    private String reunion;

    @Column(name = "mul_desfile")
    private String desfile;

    @Column(name = "mul_fecha")
    private Date fecha;

    private Cliente cliente;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public void setTrabajo(String trabajo) {
        this.trabajo = trabajo;
    }

    public String getReunion() {
        return reunion;
    }

    public void setReunion(String reunion) {
        this.reunion = reunion;
    }

    public String getDesfile() {
        return desfile;
    }

    public void setDesfile(String desfile) {
        this.desfile = desfile;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
