package context;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        int opcion = 0;

        while (opcion != 3) {

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "MENU\n\n"
                            + "1. Suma\n"
                            + "2. Promedio\n"
                            + "3. Salir\n\n"
                            + "Elija una opción:"
                    )
            );

            //Ciclo
            if (opcion == 1) {

                int adicion = 0;
                int num = 1;

                while (num != 0) {
                    num = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Ingrese un número entero\n"
                                    + "(0 para salir):"
                            )
                    );
                    
                    adicion += num;
                }
                JOptionPane.showMessageDialog(
                        null,
                        "Resultado: " + adicion
                );

            } else if (opcion == 2) {
                int n = 10;
                int adicion = 0;

                for (int i = 1; i <= n; i++) {
                    int num = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Ingrese el número " + i
                            )
                    );
                    adicion += num;
                }

                double prom = (double) adicion / n;
                JOptionPane.showMessageDialog(
                        null,
                        "Promedio: " + prom
                );

            } else if (opcion == 3) {
                JOptionPane.showMessageDialog(
                        null,
                        "Salir"
                );

            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "¡ERROR!\nNo existe dicha opción"
                );
            }
        }
    }
}