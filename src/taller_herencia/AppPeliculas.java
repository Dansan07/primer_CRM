/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package taller_herencia;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;

/**
 *
 * @author Usuario
 */
public class AppPeliculas extends javax.swing.JFrame {
    
    private DefaultTableModel modeloActual;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AppPeliculas.class.getName());

    /**
     * Creates new form AppPeliculas
     */
    public AppPeliculas() {
        initComponents();
        crearMenu(); 
        inicializarTablas();
    }
    public void inicializarTablas() {
    String[] queries = {
        "CREATE TABLE IF NOT EXISTS actores (cedula TEXT PRIMARY KEY, nombre TEXT, sexo TEXT, nacimiento TEXT, sueldo REAL)",
        "CREATE TABLE IF NOT EXISTS clientes (cedula TEXT PRIMARY KEY, nombre TEXT, sexo TEXT, correo TEXT, telefono TEXT, direccion TEXT)",
        "CREATE TABLE IF NOT EXISTS directores (cedula TEXT PRIMARY KEY, nombre TEXT, sexo TEXT, experiencia INTEGER, origen TEXT)",
        "CREATE TABLE IF NOT EXISTS peliculas (codigo TEXT PRIMARY KEY, genero TEXT, nombre TEXT, duracion REAL, director TEXT)",
        "CREATE TABLE IF NOT EXISTS salas (nombre TEXT PRIMARY KEY, direccion TEXT, telefono TEXT)"
    };

    try (Connection conn = ConexionSQLite.getConexion();
         java.sql.Statement stmt = conn.createStatement()) {
        
        for (String sql : queries) {
            stmt.execute(sql);
        }
        System.out.println("Tablas verificadas/creadas correctamente.");
        
    } catch (java.sql.SQLException e) {
        System.err.println("Error al inicializar tablas: " + e.getMessage());
    }
}
    
    public void crearMenu(){        
        menuBar.removeAll();        
        JMenu menuOpciones = new JMenu("Gestionar");
        
        JMenuItem itemActor = new JMenuItem("Gestionar Actor");
        JMenuItem itemCliente = new JMenuItem("Gestionar Cliente");
        JMenuItem itemDirectores = new JMenuItem("Gestionar Directores");
        JMenuItem itemPeliculas = new JMenuItem("Gestionar Peliculas");
        JMenuItem itemSalas = new JMenuItem("Gestionar Salas");
        
        menuBar.add(menuOpciones);
        
        menuOpciones.add(itemActor);
        menuOpciones.add(itemCliente);
        menuOpciones.add(itemDirectores);
        menuOpciones.add(itemPeliculas);
        menuOpciones.add(itemSalas);
        
        itemActor.addActionListener(e -> {
            String[] datos = new String[5];
            datos[0]= "Cédula";
            datos[1]= "Nombre";
            datos[2]= "Sexo";
            datos[3]= "Año de Nacimiento";
            datos[4]= "Sueldo";
            CrearFormulario(datos, itemActor);
            crearTabla(datos);
            cargarDatosTabla(datos, itemActor);
        });
        
        itemCliente.addActionListener(e -> {
            String[] datos = new String[6];
            datos[0]= "Cédula";
            datos[1]= "Nombre";
            datos[2]= "Sexo";
            datos[3]= "correo";
            datos[4]= "telefono";
            datos[5]= "dirección";
            CrearFormulario(datos, itemCliente);
            crearTabla(datos);
            cargarDatosTabla(datos, itemCliente);
        });
        
        itemDirectores.addActionListener(e -> {
            String[] datos = new String[5];
            datos[0]= "Cédula";
            datos[1]= "Nombre";
            datos[2]= "Sexo";
            datos[3]= "años de Experiencia";
            datos[4]= "Lugar de Nacimiento";
            CrearFormulario(datos, itemDirectores);
            crearTabla(datos);
            cargarDatosTabla(datos, itemDirectores);
        });
        
        itemPeliculas.addActionListener(e -> {
            String[] datos = new String[5];
            datos[0]= "Código";
            datos[1]= "Género";
            datos[2]= "Nombre";
            datos[3]= "Duración(horas)";
            datos[4]= "Director";
            CrearFormulario(datos, itemPeliculas);
            crearTabla(datos);
            cargarDatosTabla(datos, itemPeliculas);
        });
        
        itemSalas.addActionListener(e -> {
            String[] datos = new String[3];
            datos[0]= "Nombre";
            datos[1]= "Dirección";
            datos[2]= "Telefono";
            CrearFormulario(datos, itemSalas);
            crearTabla(datos);
            cargarDatosTabla(datos, itemSalas);
        });
    }
    
    public void CrearFormulario(String[] array, JMenuItem itemMenu) {
        panelPrincipal.removeAll();
        panelPrincipal.setLayout(new GridLayout(0, 2, 10, 10));
        ArrayList<JTextField> listaCampos = new ArrayList<>();

        for (String labelText : array) {
            panelPrincipal.add(new JLabel(labelText + ":"));
            JTextField campo = new JTextField();
            panelPrincipal.add(campo);
            listaCampos.add(campo);
        }        
        
        JButton btnGuardar = new JButton("Registrar Datos"); 
        panelPrincipal.add(btnGuardar);
        
        // El botón ahora dispara la cadena de guardado
        btnGuardar.addActionListener(e -> obtenerDatos(listaCampos, itemMenu));

        panelPrincipal.revalidate();
        panelPrincipal.repaint();
}

    public void crearTabla(String[] array){
        PanelRegistros.removeAll();
        PanelRegistros.setLayout(new BorderLayout());
        JTable registros = new JTable();
        
        // Inicializamos el modelo GLOBAL
        modeloActual = new DefaultTableModel(null, array);
        registros.setModel(modeloActual);
        
        JScrollPane scrollPane = new JScrollPane(registros);
        PanelRegistros.add(scrollPane, BorderLayout.CENTER);
        PanelRegistros.revalidate();
        PanelRegistros.repaint();
    }
    
    public void cargarDatosTabla(String[] columnas, JMenuItem itemMenu) {
    // 1. Limpiar el modelo visual actual
    if (modeloActual == null) return;
    modeloActual.setRowCount(0);

    // 2. Determinar qué tabla consultar según el menú
    String nombreTabla = "";
    String opcion = itemMenu.getText();

    if (opcion.equals("Gestionar Actor")) nombreTabla = "actores";
    else if (opcion.equals("Gestionar Cliente")) nombreTabla = "clientes";
    else if (opcion.equals("Gestionar Directores")) nombreTabla = "directores";
    else if (opcion.equals("Gestionar Peliculas")) nombreTabla = "peliculas";
    else if (opcion.equals("Gestionar Salas")) nombreTabla = "salas";

    String sql = "SELECT * FROM " + nombreTabla;

    // 3. Ejecutar consulta
    try (Connection conn = ConexionSQLite.getConexion();
         java.sql.Statement stmt = conn.createStatement();
         java.sql.ResultSet rs = stmt.executeQuery(sql)) {

        // 4. Obtener el número de columnas para recorrer el ResultSet
        int numColumnas = columnas.length;

        while (rs.next()) {
            String[] fila = new String[numColumnas];
            for (int i = 0; i < numColumnas; i++) {
                // Los índices de ResultSet empiezan en 1
                fila[i] = rs.getString(i + 1);
            }
            // Agregar la fila de la DB al modelo de la tabla
            modeloActual.addRow(fila);
        }

    } catch (java.sql.SQLException e) {
        System.err.println("Error al cargar datos: " + e.getMessage());
    }
}
    
    public void obtenerDatos(ArrayList<JTextField> listaCampos, JMenuItem itemMenu){
        String[] info = new String[listaCampos.size()];
        for (int i=0;i<listaCampos.size();i++){
            info[i] = listaCampos.get(i).getText().trim();
        }
        guardarInformacion(info, itemMenu);        
    }
    
    public void guardarInformacion(String[] informacion, JMenuItem itemMenu) {
    String opcion = itemMenu.getText();
    String sql = "";
    Object[] filaParaTabla = informacion; // Los datos que irán a la JTable

    try {
        // 1. Identificar qué entidad estamos guardando y preparar el SQL
        if (opcion.equals("Gestionar Actor")) {
            // Validamos que el sueldo sea un número antes de intentar guardar
            Double.parseDouble(informacion[4]); 
            sql = "INSERT INTO actores (cedula, nombre, sexo, nacimiento, sueldo) VALUES (?, ?, ?, ?, ?)";
        } 
        else if (opcion.equals("Gestionar Cliente")) {
            sql = "INSERT INTO clientes (cedula, nombre, sexo, correo, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        } 
        else if (opcion.equals("Gestionar Directores")) {
            Integer.parseInt(informacion[3]); // Validar años de experiencia
            sql = "INSERT INTO directores (cedula, nombre, sexo, experiencia, origen) VALUES (?, ?, ?, ?, ?)";
        } 
        else if (opcion.equals("Gestionar Peliculas")) {
            Double.parseDouble(informacion[3]); // Validar duración
            sql = "INSERT INTO peliculas (codigo, genero, nombre, duracion, director) VALUES (?, ?, ?, ?, ?)";
        } 
        else if (opcion.equals("Gestionar Salas")) {
            sql = "INSERT INTO salas (nombre, direccion, telefono) VALUES (?, ?, ?)";
        }

        // 2. Ejecutar la inserción en la base de datos
        if (!sql.isEmpty()) {
            try (Connection conn = ConexionSQLite.getConexion();
                 java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                // Llenamos los parámetros del PreparedStatement dinámicamente
                for (int i = 0; i < informacion.length; i++) {
                    pstmt.setString(i + 1, informacion[i]);
                }
                
                pstmt.executeUpdate();
                
                // 3. Si se guardó en DB, lo mostramos en la tabla de la interfaz
                if (modeloActual != null) {
                    modeloActual.addRow(filaParaTabla);
                }
                
                javax.swing.JOptionPane.showMessageDialog(this, "Registro guardado exitosamente en " + opcion);
            }
        }

    } catch (NumberFormatException nfe) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error: Verifique que los campos numéricos (sueldo, años, duración) sean correctos.");
    } catch (java.sql.SQLException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error de Base de Datos: " + ex.getMessage());
    }
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelPrincipal = new javax.swing.JPanel();
        PanelRegistros = new javax.swing.JPanel();
        menuBar = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelPrincipal.setBorder(javax.swing.BorderFactory.createTitledBorder("Formulario"));

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 440, Short.MAX_VALUE)
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 277, Short.MAX_VALUE)
        );

        getContentPane().add(panelPrincipal, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 300));

        PanelRegistros.setBorder(javax.swing.BorderFactory.createTitledBorder("Registros"));

        javax.swing.GroupLayout PanelRegistrosLayout = new javax.swing.GroupLayout(PanelRegistros);
        PanelRegistros.setLayout(PanelRegistrosLayout);
        PanelRegistrosLayout.setHorizontalGroup(
            PanelRegistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 440, Short.MAX_VALUE)
        );
        PanelRegistrosLayout.setVerticalGroup(
            PanelRegistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 137, Short.MAX_VALUE)
        );

        getContentPane().add(PanelRegistros, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 450, 160));

        jMenu1.setText("File");
        menuBar.add(jMenu1);

        jMenu2.setText("Edit");
        menuBar.add(jMenu2);

        setJMenuBar(menuBar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AppPeliculas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelRegistros;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JPanel panelPrincipal;
    // End of variables declaration//GEN-END:variables
}
