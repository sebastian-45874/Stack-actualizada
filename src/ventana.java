import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ventana {
    private JPanel principal;
    private JTextField txtTitulo;
    private JTextField txtCodigo;
    private JTextArea txtMensaje;
    private JButton btnRegistrar;
    private JTextArea txtListar;
    private JLabel lblCantidad;
    private JButton btnPeek;
    private JButton btnPop;

    Pila pila = new Pila();

    public ventana() {
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigoTexto = txtCodigo.getText();
                if (!codigoTexto.matches("\\d+")) {
                    JOptionPane.showMessageDialog(
                            principal,
                            "Código, solo acepta números enteros. Intente de nuevo, por favor.", "Error de entrada", JOptionPane.ERROR_MESSAGE
                    );
                    txtCodigo.requestFocus();
                    return;
                }

                int codigo = Integer.parseInt(txtCodigo.getText());
                String titulo = txtTitulo.getText();
                String mensaje = txtMensaje.getText();

                Publicacion p = new Publicacion(codigo, titulo, mensaje);
                pila.push(p);

                txtListar.setText(pila.toString());
                lblCantidad.setText("Elementos: " + pila.size());

                txtCodigo.setText("");
                txtTitulo.setText("");
                txtMensaje.setText("");
                txtCodigo.requestFocus();
            }
        });

        btnPeek.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (pila.esVacia()) {
                    JOptionPane.showMessageDialog(principal, "La pila está vacía", "Peek", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try {
                    Publicacion top = pila.peek();
                    JOptionPane.showMessageDialog(
                            principal,
                            "Cima:\nCódigo: " + top.getCodigo() + "\nTítulo: " + top.getTitulo() + "\nMensaje: " + top.getMensaje(), "Peek", JOptionPane.INFORMATION_MESSAGE
                    );
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(principal, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnPop.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (pila.esVacia()) {
                    JOptionPane.showMessageDialog(principal, "La pila está vacía", "Pop", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try {
                    Publicacion eliminado = pila.pop();
                    JOptionPane.showMessageDialog(
                            principal,
                            "Se eliminó la cima:\nCódigo: " + eliminado.getCodigo() + "\nTítulo: " + eliminado.getTitulo(), "Pop", JOptionPane.INFORMATION_MESSAGE
                    );
                    txtListar.setText(pila.toString());
                    lblCantidad.setText("Elementos: " + pila.size());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(principal, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        txtListar.setText(pila.toString());
        lblCantidad.setText("Elementos: " + pila.size());
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("ventana");
        frame.setContentPane(new ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
