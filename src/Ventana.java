import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Principal;
    private JTabbedPane tabbedPane1;
    private JList lstTaller;
    private JButton btnOrdenarID;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarPorCilindraje;
    private JButton btnEliminar;
    private JButton btnEliminarPorIndice;
    private Taller miTaller = new Taller();


    public void llenarJList(){
        DefaultListModel dlm  =new DefaultListModel<>();
        for (Motocicleta motocicleta : miTaller.getMotocicletas()){
            dlm.addElement(motocicleta);
        }
        lstTaller.setModel(dlm);
    }


    public Ventana() {
        llenarJList();
        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarID();
                llenarJList();
            }
        });


        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPrecio();
                llenarJList();
            }
        });
        btnOrdenarPorCilindraje.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarCilindraje();
                llenarJList();
            }
        });

        //Eliminar por Valor. La referencia que cumple con el valor
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (lstTaller.getSelectedIndex() != -1){
                    Motocicleta aux = (Motocicleta) lstTaller.getSelectedValue();

                    /*for(Motocicleta m : miTaller.getMotocicletas()){
                        if(m.getCodigo() == aux.getCodigo()){
                            aux = m;
                        }
                    }*/ //Se lo utiliza cuando se tiene un txtField / Ingresar algo para borrar una cosa en especifica
                    miTaller.getMotocicletas().remove(aux);
                    llenarJList();
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccione un elemento de la lista");
                }

            }
        });

        //Eliminar por indice
        btnEliminarPorIndice.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (lstTaller.getSelectedIndex() != -1){

                    int indice = lstTaller.getSelectedIndex();

                    miTaller.getMotocicletas().remove(indice);

                    llenarJList();

                } else {
                    JOptionPane.showMessageDialog(null, "Seleccione un elemento de la lista");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
