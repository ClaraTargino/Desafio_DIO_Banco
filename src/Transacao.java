import java.time.LocalDateTime;
public class Transacao {
    public String tipo;
    public double valor;
    public LocalDateTime dataHora;

    public Transacao (String tipo, double valor){
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
    }
    public String getResumo() {
        return String.format(
            "[%s] %s - R$ %.2f",
            dataHora,
            tipo,
            valor
        );
    }
}
