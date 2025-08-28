import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CajaRegistradora extends JFrame {
    int[] INTdenominaciones= new int[]{100000,50000,20000,10000,5000,2000,1000,500,100,50};
    int[] existencias = new int[INTdenominaciones.length];
    String [] presentacion = new String[]{"cantidad","presentacion","denominacion"};
    JComboBox CMBdenominaciones;
    JTextField txtcantidad,txtDenominaciones;
    JTable TblPresentacion;
    

        public CajaRegistradora(){

            setSize(500,500);
            setTitle("Caja Registradora");
            setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            getContentPane().setLayout(null);


            JLabel txtDenominacion = new JLabel("Denominacion");
            txtDenominacion.setBounds(100, 10, 100, 20);
            getContentPane().add(txtDenominacion);


            String[] strdenominaciones = new String[INTdenominaciones.length];
            for (int i =0; i< INTdenominaciones.length; i++){
                strdenominaciones[i] = String.valueOf(INTdenominaciones[i]);
            }

            CMBdenominaciones = new  JComboBox();
            CMBdenominaciones.setBounds(200, 10, 100, 20);
            DefaultComboBoxModel mdldenominaciones = new DefaultComboBoxModel(strdenominaciones);
            CMBdenominaciones.setModel(mdldenominaciones);
            getContentPane().add(CMBdenominaciones);




            JButton btnActualizar = new JButton("Actualizar existencia");
            btnActualizar.setBounds(100,30,200,20);
            getContentPane().add(btnActualizar);

            txtcantidad = new JTextField();
            txtcantidad.setBounds(300,30,100,20);
            getContentPane().add(txtcantidad);

            JLabel txtValor = new JLabel("Valor a Devolver");
            txtValor.setBounds(50, 70, 100, 20);
            getContentPane().add(txtValor);

            txtDenominaciones = new JTextField();
            txtDenominaciones.setBounds(200,70,100,20);
            getContentPane().add(txtDenominaciones);



            JButton btnDevolver = new JButton("Devolver");
            btnDevolver.setBounds(310,70,150,20);
            getContentPane().add(btnDevolver);

            TblPresentacion = new JTable();
            JScrollPane SpPresentacion = new JScrollPane(TblPresentacion);
            SpPresentacion.setBounds(120,100,300,150);
            getContentPane().add(SpPresentacion);

            DefaultTableModel DtmPresentacion = new DefaultTableModel(null,presentacion);
            TblPresentacion.setModel(DtmPresentacion);


            










//EVENTOS                //EVENTOS



                btnActualizar.addActionListener(new ActionListener(){

                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e){
                        int canti = CMBdenominaciones.getSelectedIndex();
                        if (canti >=0) {
                            existencias[canti]++;
                            mostrarExistencia();
                        }

                    }

                });



                CMBdenominaciones.addActionListener(new ActionListener(){

                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e){
                        mostrarExistencia();

                    }

                });



                btnDevolver.addActionListener(new ActionListener(){

                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e){
                        devuelta();

                    }

                });
    
            }
// privado
            private void mostrarExistencia(){

                int cant = CMBdenominaciones.getSelectedIndex();
                if (cant >= 0) {
                txtcantidad.setText(String.valueOf(existencias[cant])); // mostrar el numero
                }       
    
            }

            private void devuelta(){
                int valor = Integer.parseInt(txtDenominaciones.getText());

                for (int i = 0; i < INTdenominaciones.length; i++) {
                    int contador = 0;
                    while (valor >= INTdenominaciones[i] && existencias[i] > 0) {
                        valor = valor - INTdenominaciones[i];
                        existencias[i] = existencias[i] - 1;
                        contador ++;
                    }

                    if(contador>0){
                        String tipo;
                        if(INTdenominaciones[i] > 1000){
                            tipo = "billete";
                        }
                        else{
                            tipo = "moneda";
                        }
                    

                DefaultTableModel model = (DefaultTableModel) TblPresentacion.getModel();
                model.addRow(new Object[]{

                    
                    contador,tipo, INTdenominaciones[i]

                });
            
                }
            }

            if (valor > 0){

                JOptionPane.showMessageDialog(null,"No se pudo devolver toda la plata");

            }

        }
    }