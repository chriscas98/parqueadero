
package logica;

/**
 *
 * @author ASUS
 */
public class Ingreso {
   private String placa;
   private String documento;
   private String horaEntrada;
   private String horaSalida;
   private String celda;
   private String encargadoIngreso;
   private String encargadoSalida;
   private boolean estado;

    public Ingreso(String placa, String documento, String horaEntrada, String celda, String encargadoIngreso, boolean estado) {
        this.placa = placa;
        this.documento = documento;
        this.horaEntrada = horaEntrada;
        this.celda = celda;
        this.encargadoIngreso = encargadoIngreso;
        this.estado = estado;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getCelda() {
        return celda;
    }

    public void setCelda(String celda) {
        this.celda = celda;
    }

    public String getEncargadoIngreso() {
        return encargadoIngreso;
    }

    public void setEncargadoIngreso(String encargadoIngreso) {
        this.encargadoIngreso = encargadoIngreso;
    }

    public String getEncargadoSalida() {
        return encargadoSalida;
    }

    public void setEncargadoSalida(String encargadoSalida) {
        this.encargadoSalida = encargadoSalida;
    }
   
   
   
   
}
