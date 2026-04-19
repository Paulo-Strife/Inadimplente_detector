import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class inadimplente_detector_main {

    public static long calculaDiasEmAtras(LocalDate vencimento, boolean pago, LocalDate hoje) {
        if (pago) {
            return 0;
        }
        if (vencimento.isAfter(hoje)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(vencimento, hoje);
    }

    public static String ClassificarStatus(long maiorAtraso) {
        if (maiorAtraso == 0) {
            return "Em dia";
        } else if (maiorAtraso <= 30) {
            return "Atraso Leve";
        } else if (maiorAtraso <= 90) {
            return "Atraso Moderado, notificar Cliente";
        }

        return "Inadimplente";
    }
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/americo_bank";
        String user = "root";
        String password = "sua_senha";

        String sqlClient = "SELECT id, nome, cpf FROM cliente";
        String sqlParcelas = "SELECT vencimento, valor, pago FROM divida WHERE cliente_id = ?";

        LocalDate hoje = LocalDate.now();

        try  (
            Connection conexao = DriverManager.getConnection(url, user, password);
            PreparedStatement commandClient = conexao.prepareStatement(sqlClient);
            PreparedStatement commandParcela = conexao.prepareStatement(sqlParcelas);
            ResultSet rsClients = commandClient.executeQuery()
        ) {
            while (rsClients.next()) {
                int clientId = rsClients.getInt("id");
                String name = rsClients.getString("nome");
                String cpf = rsClients.getString("cpf");

                commandParcela.setInt(1, clientId);
                ResultSet rsParcelas = commandParcela.executeQuery();

                long maiorAtraso = 0;
                double totalEmAberto = 0.0;
                int parcelasEmAtraso = 0;

                while (rsParcelas.next()) {
                    LocalDate vencimento = rsParcelas.getDate("Vencimento").toLocalDate();
                    double valor = rsParcelas.getDouble("Valor");
                    boolean pago = rsParcelas.getBoolean("Pago");

                    long diasAtraso = calculaDiasEmAtras(vencimento, pago, hoje);

                    if (diasAtraso > 0) {
                        parcelasEmAtraso++;
                        totalEmAberto += valor;
                        if (diasAtraso > maiorAtraso) {
                            maiorAtraso = diasAtraso;
                        }
                    }
                }

                String status = ClassificarStatus(maiorAtraso);

                System.out.println("Cliente: " + name);
                System.out.println("CPF: " + cpf);
                System.out.println("Parcelas em Atraso: " + parcelasEmAtraso);
                System.out.println("Maior Atraso: " + maiorAtraso + " dias");
                System.out.println("Total em Aberto R$: " + String.format("%.2f", totalEmAberto));
                System.out.println("Status: " + status);
                System.out.println("--------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
        }
    }
}
