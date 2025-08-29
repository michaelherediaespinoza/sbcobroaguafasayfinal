package coac.fasay.cobroagua.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Entity
@Table(name="TBL_COBRO")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cobro {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "cob_codigo")
    private int cob_codigo;

    @Column(name = "cob_fecha")
    private Date cob_fecha;

    @Column(name = "cob_valorActual")
    private double cob_valorActual;

    @Column(name = "cob_mul_trabajo")
    private double cob_mul_trabajo;

    @Column(name = "cob_mul_reunion")
    private double cob_mul_reunion;

    @Column(name = "cob_mul_desfile")
    private double cob_mul_desfile;

    @Column(name = "cob_cambioMedidor")
    private double cob_cambioMedidor;

    @Column(name = "cob_newSocio")
    private double cob_nuevoSocio;

    @Column(name = "cob_insumo")
    private double cob_insumo;

    @Column(name = "cob_otros")
    private double cob_otros;

    @Column(name = "cob_total")
    private double cob_total;

    @Column(name = "cob_estado")
    private char cob_estado;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "med_codigo", nullable = false)
    private Medidor medidor;

    public int getCob_codigo() {
        return cob_codigo;
    }

    public void setCob_codigo(int cob_codigo) {
        this.cob_codigo = cob_codigo;
    }

    public Date getCob_fecha() {
        return cob_fecha;
    }

    public void setCob_fecha(Date cob_fecha) {
        this.cob_fecha = cob_fecha;
    }

    public double getCob_valorActual() {
        return cob_valorActual;
    }

    public void setCob_valorActual(double cob_valorActual) {
        this.cob_valorActual = cob_valorActual;
    }

    public double getCob_mul_trabajo() {
        return cob_mul_trabajo;
    }

    public void setCob_mul_trabajo(double cob_mul_trabajo) {
        this.cob_mul_trabajo = cob_mul_trabajo;
    }

    public double getCob_mul_reunion() {
        return cob_mul_reunion;
    }

    public void setCob_mul_reunion(double cob_mul_reunion) {
        this.cob_mul_reunion = cob_mul_reunion;
    }

    public double getCob_mul_desfile() {
        return cob_mul_desfile;
    }

    public void setCob_mul_desfile(double cob_mul_desfile) {
        this.cob_mul_desfile = cob_mul_desfile;
    }

    public double getCob_cambioMedidor() {
        return cob_cambioMedidor;
    }

    public void setCob_cambioMedidor(double cob_cambioMedidor) {
        this.cob_cambioMedidor = cob_cambioMedidor;
    }

    public double getCob_nuevoSocio() {
        return cob_nuevoSocio;
    }

    public void setCob_nuevoSocio(double cob_nuevoSocio) {
        this.cob_nuevoSocio = cob_nuevoSocio;
    }

    public double getCob_insumo() {
        return cob_insumo;
    }

    public void setCob_insumo(double cob_insumo) {
        this.cob_insumo = cob_insumo;
    }

    public double getCob_otros() {
        return cob_otros;
    }

    public void setCob_otros(double cob_otros) {
        this.cob_otros = cob_otros;
    }

    public double getCob_total() {
        return cob_total;
    }

    public void setCob_total(double cob_total) {
        this.cob_total = cob_total;
    }

    public char getCob_estado() {
        return cob_estado;
    }

    public void setCob_estado(char cob_estado) {
        this.cob_estado = cob_estado;
    }

    public Medidor getMedidor() {
        return medidor;
    }

    public void setMedidor(Medidor medidor) {
        this.medidor = medidor;
    }
}
