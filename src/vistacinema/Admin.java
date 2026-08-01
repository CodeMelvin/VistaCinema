package vistacinema;

import java.awt.Color;
import java.awt.Image;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
import java.sql.Connection;
import java.util.HashMap;

public class Admin extends javax.swing.JFrame {
    private DefaultTableModel model = null;

    public Admin() {
        initComponents();
        setTitle("Admin");
        setResizable(false);
        refreshTable();
        try {
            getManageMovies();
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void panelVisible(Boolean wp, Boolean mp, Boolean bp){
        workerPanel.setVisible(wp);
        moviePanel.setVisible(mp);
        bookingPanel.setVisible(bp);
    }
    
    public void refreshTable(){
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Role");
        table.setModel(model);
        try (PreparedStatement pst = Connectdb.getConnection().prepareStatement("SELECT id, name, email, role_id FROM users");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Object[] data = {
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("role_id")
                };
                model.addRow(data);
            }
        } catch (SQLException e) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        idField.setText("");
        passwordField.setText("");
        nameField.setText("");
        emailField.setText("");
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuPanel = new javax.swing.JPanel();
        manageMoviesBtn = new javax.swing.JButton();
        viewBookingsBtn = new javax.swing.JButton();
        manageDataBtn = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        workerPanel = new javax.swing.JPanel();
        idUser = new javax.swing.JLabel();
        idField = new javax.swing.JTextField();
        username = new javax.swing.JLabel();
        passwordField = new javax.swing.JTextField();
        password = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        fullname = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        idLevel = new javax.swing.JLabel();
        pilihId = new javax.swing.JComboBox<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        inputButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        removeButton = new javax.swing.JButton();
        moviePanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        moviesTable = new javax.swing.JTable();
        refreshBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        bookingPanel = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        viewBookingsTable = new javax.swing.JTable();
        sortByMYCombo = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        searchTextField = new javax.swing.JTextField();
        printBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        menuPanel.setBackground(new java.awt.Color(255, 0, 0));
        menuPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        manageMoviesBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/managemoviesBtn.png"))); // NOI18N
        manageMoviesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageMoviesBtnActionPerformed(evt);
            }
        });
        menuPanel.add(manageMoviesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 99, 170, 40));

        viewBookingsBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/viewBookingsBtn.png"))); // NOI18N
        viewBookingsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewBookingsBtnActionPerformed(evt);
            }
        });
        menuPanel.add(viewBookingsBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 153, 170, 41));

        manageDataBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        manageDataBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_menu_20px.png"))); // NOI18N
        manageDataBtn.setText("Users");
        manageDataBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageDataBtnActionPerformed(evt);
            }
        });
        menuPanel.add(manageDataBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 210, 180, 38));

        logoutButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/logoutBtnHover.png"))); // NOI18N
        logoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutButtonActionPerformed(evt);
            }
        });
        menuPanel.add(logoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 262, 170, 37));

        getContentPane().add(menuPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 170, 500));

        workerPanel.setBackground(new java.awt.Color(102, 102, 102));
        workerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        idUser.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        idUser.setText("ID");
        workerPanel.add(idUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        idField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        idField.setEnabled(false);
        idField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idFieldActionPerformed(evt);
            }
        });
        workerPanel.add(idField, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, 450, -1));

        username.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        username.setText("Name");
        workerPanel.add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        passwordField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        passwordField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordFieldActionPerformed(evt);
            }
        });
        workerPanel.add(passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 120, 450, -1));

        password.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        password.setText("Password");
        workerPanel.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, -1, -1));

        nameField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        workerPanel.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 70, 450, -1));

        fullname.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        fullname.setText("Email");
        workerPanel.add(fullname, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));

        emailField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        workerPanel.add(emailField, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 170, 450, -1));

        idLevel.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        idLevel.setText("Role");
        workerPanel.add(idLevel, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        pilihId.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        pilihId.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2" }));
        workerPanel.add(pilihId, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 220, 450, -1));

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        table.setFocusable(false);
        table.setGridColor(new java.awt.Color(0, 0, 0));
        table.setShowGrid(true);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(table);

        workerPanel.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 660, 140));

        inputButton.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        inputButton.setText("Input");
        inputButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                inputButtonMouseClicked(evt);
            }
        });
        inputButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputButtonActionPerformed(evt);
            }
        });
        workerPanel.add(inputButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 430, -1, -1));

        updateButton.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        updateButton.setText("Update");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        workerPanel.add(updateButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 430, -1, -1));

        removeButton.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        removeButton.setText("Remove");
        removeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeButtonActionPerformed(evt);
            }
        });
        workerPanel.add(removeButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 430, -1, -1));

        getContentPane().add(workerPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 730, 500));

        moviePanel.setBackground(new java.awt.Color(102, 102, 102));
        moviePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        moviesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "Movie Tit.", "Genre", "Rating", "Runtime", "Cont. Rat.", "Theater", "Tic. Price."
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        moviesTable.setShowGrid(true);
        jScrollPane1.setViewportView(moviesTable);

        moviePanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 640, 230));

        refreshBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/refreshBtn.png"))); // NOI18N
        refreshBtn.setToolTipText("");
        refreshBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        refreshBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                refreshBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                refreshBtnMouseExited(evt);
            }
        });
        refreshBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshBtnActionPerformed(evt);
            }
        });
        moviePanel.add(refreshBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 80, 40, 30));

        editBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/editBtn.png"))); // NOI18N
        editBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        editBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                editBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                editBtnMouseExited(evt);
            }
        });
        editBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editBtnActionPerformed(evt);
            }
        });
        moviePanel.add(editBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 80, 80, 30));

        getContentPane().add(moviePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 730, 500));

        bookingPanel.setBackground(new java.awt.Color(102, 102, 102));
        bookingPanel.setPreferredSize(new java.awt.Dimension(690, 466));
        bookingPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        viewBookingsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Cust. ID", "Bked M.ID", "Cust. Name", "Movie Title", "Purchased Date", "Booked Date", "No of Tickets", "Seats", "Tick. Price", "Total Amount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(viewBookingsTable);

        bookingPanel.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 650, 390));

        sortByMYCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort by Month/Year", "This Month", "This Year", "Last Year" }));
        sortByMYCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sortByMYComboActionPerformed(evt);
            }
        });
        bookingPanel.add(sortByMYCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 40, 140, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_search_20px.png"))); // NOI18N
        bookingPanel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 40, 20, 20));

        searchTextField.setForeground(new java.awt.Color(128, 128, 128));
        searchTextField.setText("Search");
        searchTextField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                searchTextFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                searchTextFieldFocusLost(evt);
            }
        });
        searchTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchTextFieldActionPerformed(evt);
            }
        });
        searchTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                searchTextFieldKeyPressed(evt);
            }
        });
        bookingPanel.add(searchTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 40, 180, -1));

        printBtn.setBackground(new java.awt.Color(255, 0, 0));
        printBtn.setFont(new java.awt.Font("Constantia", 1, 24)); // NOI18N
        printBtn.setForeground(new java.awt.Color(255, 255, 255));
        printBtn.setText("PRINT");
        printBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printBtnActionPerformed(evt);
            }
        });
        bookingPanel.add(printBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 43, 140, 30));

        getContentPane().add(bookingPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 730, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void manageMoviesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageMoviesBtnActionPerformed
        // TODO add your handling code here:
        panelVisible(false, true, false);
        try {
            getManageMovies();
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_manageMoviesBtnActionPerformed

    private void getManageMovies() throws SQLException{
        DefaultTableModel model = new DefaultTableModel(new String[]{"Id", "Movie Tit.", "Genre", "Rating", "Runtime", "Cont. Rat.", "Screen", "Ticket Price"}, 0);
        String getMoviesQuery="SELECT id, movie_title, genre, rating, hour, minute, content_rating, screen, ticket_price FROM movies";
        try{
            ResultSet rs;
            try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(getMoviesQuery)) {
                rs = pst.executeQuery();
                while(rs.next())
                {
                    int id = rs.getInt("id");
                    String movieTitle = rs.getString("movie_title");
                    String genre = rs.getString("genre");
                    Double rating = rs.getDouble("rating");
                    int hour = rs.getInt("hour");
                    int minute = rs.getInt("minute");
                    String contentRating = rs.getString("content_rating");
                    String screen = rs.getString("screen");
                    int ticketPrice = rs.getInt("ticket_price");
                    String runtime = hour+" h and "+minute+" m";
                    model.addRow(new Object[]{id, movieTitle, genre, rating, runtime, contentRating, screen, ticketPrice});
                }
                moviesTable.setModel(model);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Cust. ID", "Bked M.ID", "Cust. Name", "Movie Title", "Purchased Date", "Booked Date", "No of Tickets", "Seats", "Tick. Price", "Total Amount"}, 0);
    private void getBookingInfo(String chooseDate){
        tableModel.setRowCount(0);
        String query = null;
        //Select all
        if("null".equals(chooseDate)){
            query = "SELECT bookings.userid, bookings.booked_movie_id, users.name, bookings.seat, bookings.no_of_tickets, bookings.purchased_date, bookings.booked_date, bookings.total_amount, booked_movie.movie_title, booked_movie.ticket_price FROM `bookings` INNER JOIN `booked_movie` ON bookings.booked_movie_id=booked_movie.id INNER JOIN `users` ON users.id=bookings.userid";
        }
        //Select this month
        if("This Month".equals(chooseDate)){
            query = "SELECT bookings.userid, bookings.booked_movie_id, users.name, bookings.seat, bookings.no_of_tickets, bookings.purchased_date, bookings.booked_date, bookings.total_amount, booked_movie.movie_title, booked_movie.ticket_price FROM `bookings` INNER JOIN `booked_movie` ON bookings.booked_movie_id=booked_movie.id INNER JOIN `users` ON users.id=bookings.userid AND MONTH(booked_date) = MONTH(CURRENT_DATE()) AND YEAR(booked_date) = YEAR(CURRENT_DATE())";
        }
        //Select this year
        if("This Year".equals(chooseDate)){
            query = "SELECT bookings.userid, bookings.booked_movie_id, users.name, bookings.seat, bookings.no_of_tickets, bookings.purchased_date, bookings.booked_date, bookings.total_amount, booked_movie.movie_title, booked_movie.ticket_price FROM `bookings` INNER JOIN `booked_movie` ON bookings.booked_movie_id=booked_movie.id INNER JOIN `users` ON users.id=bookings.userid AND YEAR(booked_date) = YEAR(CURRENT_DATE())";
        }
        //Select last year
        if("Last Year".equals(chooseDate)){
            query = "SELECT bookings.userid, bookings.booked_movie_id, users.name, bookings.seat, bookings.no_of_tickets, bookings.purchased_date, bookings.booked_date, bookings.total_amount, booked_movie.movie_title, booked_movie.ticket_price FROM `bookings` INNER JOIN `booked_movie` ON bookings.booked_movie_id=booked_movie.id INNER JOIN `users` ON users.id=bookings.userid AND YEAR(booked_date) = YEAR(DATE_SUB(CURDATE(), INTERVAL 1 YEAR))";
        }
        
        try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                int customerId = rs.getInt("userid");
                int bookedMovieId = rs.getInt("booked_movie_id");
                String customerName = rs.getString("name");
                String movietitle = rs.getString("movie_title");
                String purchasedDate = String.valueOf(rs.getDate("purchased_date"));
                String bookedDate = String.valueOf(rs.getDate("booked_date"));
                int noOfTickets = rs.getInt("no_of_tickets");
                String seats = rs.getString("seat");
                int ticketPrice = rs.getInt("ticket_price");
                int totalAmount = rs.getInt("total_amount");

                tableModel.addRow(new Object[]{customerId, bookedMovieId, customerName, movietitle, purchasedDate, bookedDate, noOfTickets, seats, ticketPrice, totalAmount});
            }
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
        viewBookingsTable.setModel(tableModel);
    }
    
    private void viewBookingsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewBookingsBtnActionPerformed
        // TODO add your handling code here:
        panelVisible(false, false, true);
        getBookingInfo("null");
    }//GEN-LAST:event_viewBookingsBtnActionPerformed

    private void manageDataBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageDataBtnActionPerformed
        // TODO add your handling code here:
        panelVisible(true, false, false);
    }//GEN-LAST:event_manageDataBtnActionPerformed

    private void idFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idFieldActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        // TODO add your handling code here:
        idField.setText(model.getValueAt(table.getSelectedRow(), 0).toString());
        nameField.setText(model.getValueAt(table.getSelectedRow(), 1).toString());
        emailField.setText(model.getValueAt(table.getSelectedRow(), 2).toString());
        pilihId.setSelectedItem(model.getValueAt(table.getSelectedRow(), 3).toString());
    }//GEN-LAST:event_tableMouseClicked

    private void inputButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_inputButtonMouseClicked
        try {
            String query = "INSERT INTO users (email, password_hash, name, role_id) VALUES(?,?,?,?)";
            try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
                pst.setString(1, emailField.getText());
                pst.setString(2, PasswordUtil.hash(passwordField.getText()));
                pst.setString(3, nameField.getText());
                pst.setInt(4, Integer.parseInt(pilihId.getSelectedItem().toString()));
                pst.executeUpdate();
            }
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_inputButtonMouseClicked

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        try {
            String currentHash = null;
            String selectHash = "SELECT password_hash FROM users WHERE id=?";
            try (PreparedStatement ps = Connectdb.getConnection().prepareStatement(selectHash)) {
                ps.setInt(1, Integer.parseInt(idField.getText()));
                try (ResultSet r = ps.executeQuery()) {
                    if (r.next()) {
                        currentHash = r.getString("password_hash");
                    }
                }
            }
            String newHash = currentHash;
            String typedPassword = passwordField.getText();
            if (typedPassword != null && !typedPassword.trim().isEmpty()) {
                newHash = PasswordUtil.hash(typedPassword);
            }
            String query = "UPDATE users SET name=?, email=?, password_hash=?, role_id=? WHERE id=?";
            try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
                pst.setString(1, nameField.getText());
                pst.setString(2, emailField.getText());
                pst.setString(3, newHash);
                pst.setInt(4, Integer.parseInt(pilihId.getSelectedItem().toString()));
                pst.setInt(5, Integer.parseInt(idField.getText()));
                pst.executeUpdate();
            }
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_updateButtonActionPerformed

    private void removeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeButtonActionPerformed
        try {
            String query = "DELETE FROM users WHERE id=?";
            try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
                pst.setInt(1, Integer.parseInt(idField.getText()));
                pst.executeUpdate();
            }
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_removeButtonActionPerformed

    private void inputButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inputButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        // TODO add your handling code here:
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void editBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editBtnMouseEntered
        try {
            Image editBtnImgHover = ImageIO.read(getClass().getResource("/Icon/editBtnHover.png"));
            editBtn.setIcon(new ImageIcon(editBtnImgHover));
        } catch (IOException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_editBtnMouseEntered

    private void editBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editBtnMouseExited
        
    }//GEN-LAST:event_editBtnMouseExited

    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
        if(moviesTable.getSelectionModel().isSelectionEmpty()){
            JOptionPane.showMessageDialog(null, "Please select a record to edit", "Row not selected", 2);
        }
        else{
            int column = 0;
            int row = moviesTable.getSelectedRow();
            int idvalue = (int) moviesTable.getModel().getValueAt(row, column);
            UpdateMovie addUpdateMovieFrm = new UpdateMovie(idvalue);
            addUpdateMovieFrm.pack();
            addUpdateMovieFrm.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_editBtnActionPerformed

    private void refreshBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshBtnActionPerformed
        try {
            getManageMovies();
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_refreshBtnActionPerformed

    private void refreshBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_refreshBtnMouseExited
        try {
            Image refrshBtn = ImageIO.read(getClass().getResource("/Icon/refreshBtn.png"));
            refreshBtn.setIcon(new ImageIcon(refrshBtn));
        } catch (IOException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_refreshBtnMouseExited

    private void refreshBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_refreshBtnMouseEntered
        refreshBtn.setToolTipText("Refresh");
        try {
            Image refreshBtnHover = ImageIO.read(getClass().getResource("/Icon/refreshBtnHover.png"));
            refreshBtn.setIcon(new ImageIcon(refreshBtnHover));
        } catch (IOException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_refreshBtnMouseEntered

    private void sortByMYComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sortByMYComboActionPerformed
        //This Month
        if("This Month".equals(sortByMYCombo.getSelectedItem())){
            getBookingInfo("This Month");
        }
        //This Year
        if("This Year".equals(sortByMYCombo.getSelectedItem())){
            getBookingInfo("This Year");
        }
        //Last Year
        if("Last Year".equals(sortByMYCombo.getSelectedItem())){
            getBookingInfo("Last Year");
        }
    }//GEN-LAST:event_sortByMYComboActionPerformed

    private void searchTextFieldFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchTextFieldFocusGained
        if (searchTextField.getText().equals("Search")) {
            searchTextField.setText("");
            searchTextField.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_searchTextFieldFocusGained

    private void searchTextFieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchTextFieldFocusLost
        if (searchTextField.getText().isEmpty()) {
            searchTextField.setForeground(Color.GRAY);
            searchTextField.setText("Search");
        }
    }//GEN-LAST:event_searchTextFieldFocusLost
    
    DefaultTableModel searchTableModel = new DefaultTableModel(new String[]{"Cust. ID", "Bked M.ID", "Cust. Name", "Movie Title", "Purchased Date", "Booked Date", "No of Tickets", "Seats", "Tick. Price", "Total Amount"}, 0);
    private void searchTextFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchTextFieldKeyPressed
        tableModel.setRowCount(0);
        searchTableModel.setRowCount(0);
        String searchValue = searchTextField.getText();
        String query = "SELECT bookings.userid, bookings.booked_movie_id, users.name, bookings.seat, bookings.no_of_tickets, bookings.purchased_date, bookings.booked_date, bookings.total_amount, booked_movie.movie_title, booked_movie.ticket_price FROM `bookings` INNER JOIN `booked_movie` ON bookings.booked_movie_id=booked_movie.id INNER JOIN `users` ON users.id=bookings.userid";
        if(!searchValue.equals("")){
            query += " WHERE (booked_movie.movie_title LIKE ? OR bookings.purchased_date LIKE ? OR users.name LIKE ? OR bookings.seat LIKE ? OR CAST(booked_movie.ticket_price AS CHAR) = ? OR CAST(bookings.total_amount AS CHAR) = ?)";
        }

        try {
            ResultSet rs;
            try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
                if(!searchValue.equals("")){
                    String pattern = "%" + searchValue + "%";
                    pst.setString(1, pattern);
                    pst.setString(2, pattern);
                    pst.setString(3, pattern);
                    pst.setString(4, pattern);
                    pst.setString(5, searchValue);
                    pst.setString(6, searchValue);
                }
                rs = pst.executeQuery();
                while(rs.next()){
                    int customerId = rs.getInt("userid");
                    int bookedMovieId = rs.getInt("booked_movie_id");
                    String customerName = rs.getString("name");
                    String movietitle = rs.getString("movie_title");
                    String purchasedDate = String.valueOf(rs.getDate("purchased_date"));
                    String bookedDate = String.valueOf(rs.getDate("booked_date"));
                    int noOfTickets = rs.getInt("no_of_tickets");
                    String seats = rs.getString("seat");
                    int ticketPrice = rs.getInt("ticket_price");
                    int totalAmount = rs.getInt("total_amount");

                    searchTableModel.addRow(new Object[]{customerId, bookedMovieId, customerName, movietitle, purchasedDate, bookedDate, noOfTickets, seats, ticketPrice, totalAmount});
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(Admin.class.getName()).log(Level.SEVERE, null, ex);
        }
        viewBookingsTable.setModel(searchTableModel);
    }//GEN-LAST:event_searchTextFieldKeyPressed

    private void printBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printBtnActionPerformed
        try (Connection conn = Connectdb.getConnection();
             java.io.InputStream report = getClass().getResourceAsStream("/Report/Transaction.jasper")) {
            if (report == null) {
                throw new java.io.FileNotFoundException("Report resource /Report/Transaction.jasper not found on classpath");
            }
            HashMap<String, Object> parameters = new HashMap<>();
            JasperPrint jasperPrint = JasperFillManager.fillReport(report, parameters, conn);
            JasperViewer.viewReport(jasperPrint, false);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_printBtnActionPerformed

    private void searchTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchTextFieldActionPerformed

    private void passwordFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordFieldActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bookingPanel;
    private javax.swing.JButton editBtn;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel fullname;
    public javax.swing.JTextField idField;
    private javax.swing.JLabel idLevel;
    private javax.swing.JLabel idUser;
    private javax.swing.JButton inputButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton manageDataBtn;
    private javax.swing.JButton manageMoviesBtn;
    private javax.swing.JPanel menuPanel;
    private javax.swing.JPanel moviePanel;
    private javax.swing.JTable moviesTable;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel password;
    private javax.swing.JTextField passwordField;
    private javax.swing.JComboBox<String> pilihId;
    private javax.swing.JButton printBtn;
    private javax.swing.JButton refreshBtn;
    private javax.swing.JButton removeButton;
    private javax.swing.JTextField searchTextField;
    private javax.swing.JComboBox<String> sortByMYCombo;
    private javax.swing.JTable table;
    private javax.swing.JButton updateButton;
    private javax.swing.JLabel username;
    private javax.swing.JButton viewBookingsBtn;
    private javax.swing.JTable viewBookingsTable;
    private javax.swing.JPanel workerPanel;
    // End of variables declaration//GEN-END:variables
}
