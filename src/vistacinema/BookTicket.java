package vistacinema;

import java.awt.Image;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;
import javax.swing.table.DefaultTableModel;

public class BookTicket extends javax.swing.JFrame {
    private int idval, userid = 0;
    
    public BookTicket(int id, int userid) {
        initComponents();
        setTitle("Book Ticket");
        setResizable(false);
        this.idval = id;
        this.userid = userid;
        loadMovieData();
        pickDate = new com.toedter.calendar.JDateChooser();
        pickDate.setDateFormatString("yyyy-MM-dd");
        pickDate.setMinSelectableDate(new Date());
        getContentPane().add(pickDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 145, -1, -1));
        confirmBtn.setEnabled(false);
        if (noOfReservedSeats == 40) {
            confirmBtn.setEnabled(false);
        }
        noOfTcksLabel.setText("0 Tickets");
        totalAmountLabel.setText("Rp. 0");
    }
    
    private String movietitle = "";

    private void loadMovieData() {
        String query = "SELECT movie_title, genre, rating, hour, minute, content_rating, description, screen, ticket_price, poster FROM `movies` WHERE id = ?";
        try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
            pst.setInt(1, idval);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    movietitle = rs.getString("movie_title");
                    movieTitle.setText("<html>" + rs.getString("movie_title") + "</html>");
                    genreLabel.setText(rs.getString("genre"));
                    ratingLabel.setText(String.valueOf(rs.getDouble("rating")) + "/10");
                    runtimeLabel.setText(rs.getInt("hour") + "h and " + rs.getInt("minute") + "m");
                    contentRatingLabel.setText(rs.getString("content_rating"));
                    descriptionTextArea.setText(rs.getString("description"));
                    screenLabel.setText(rs.getString("screen"));
                    tckPriceLabel.setText("Rp. " + String.valueOf(rs.getInt("ticket_price")));
                    ticketPrice = rs.getInt("ticket_price");
                    movieLabel.setIcon(parsePoster(rs.getBytes("poster")));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookTicket.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private ImageIcon parsePoster(byte[] dTM) {
        ImageIcon icon = new ImageIcon(dTM);
        return icon;
    }
    
    private int noOfReservedSeats = 0;

    private void resetSeats() {
        noOfReservedSeats = 0;
        a1TogBtn.setEnabled(true);
        a2TogBtn.setEnabled(true);
        a3TogBtn.setEnabled(true);
        a4TogBtn.setEnabled(true);
        a5TogBtn.setEnabled(true);
        a6TogBtn.setEnabled(true);
        a7TogBtn.setEnabled(true);
        a8TogBtn.setEnabled(true);
        a9TogBtn.setEnabled(true);
        a10TogBtn.setEnabled(true);

        b1TogBtn.setEnabled(true);
        b2TogBtn.setEnabled(true);
        b3TogBtn.setEnabled(true);
        b4TogBtn.setEnabled(true);
        b5TogBtn.setEnabled(true);
        b6TogBtn.setEnabled(true);
        b7TogBtn.setEnabled(true);
        b8TogBtn.setEnabled(true);
        b9TogBtn.setEnabled(true);
        b10TogBtn.setEnabled(true);

        c1TogBtn.setEnabled(true);
        c2TogBtn.setEnabled(true);
        c3TogBtn.setEnabled(true);
        c4TogBtn.setEnabled(true);
        c5TogBtn.setEnabled(true);
        c6TogBtn.setEnabled(true);
        c7TogBtn.setEnabled(true);
        c8TogBtn.setEnabled(true);
        c9TogBtn.setEnabled(true);
        c10TogBtn.setEnabled(true);

        d1TogBtn.setEnabled(true);
        d2TogBtn.setEnabled(true);
        d3TogBtn.setEnabled(true);
        d4TogBtn.setEnabled(true);
        d5TogBtn.setEnabled(true);
        d6TogBtn.setEnabled(true);
        d7TogBtn.setEnabled(true);
        d8TogBtn.setEnabled(true);
        d9TogBtn.setEnabled(true);
        d10TogBtn.setEnabled(true);
    }
    String hereSeats;
    
    private void getAlreadyReservedSeats(String date, String showtime) {
        //Retrieve data
        DefaultTableModel model = new DefaultTableModel(new String[]{"Seats"}, 0);
        String query = "SELECT seat FROM `bookings` WHERE booked_date = ? AND showtime = ?";
        boolean noseats = false;
        try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
            pst.setString(1, date);
            pst.setString(2, showtime);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("seat")});
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookTicket.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (noseats == false) {

            List<String> listSeats = null;
            for (int row = 0; row < model.getRowCount(); row++) {
                for (int col = 0; col < model.getColumnCount(); col++) {
                    listSeats = Arrays.asList(model.getValueAt(row, col).toString().split(","));
                    listSeats.forEach((String gen) -> {
                        switch (gen) {
                            case "A1":
                                a1TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A2":
                                a2TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A3":
                                a3TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A4":
                                a4TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A5":
                                a5TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A6":
                                a6TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A7":
                                a7TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A8":
                                a8TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A9":
                                a9TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "A10":
                                a10TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B1":
                                b1TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B2":
                                b2TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B3":
                                b3TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B4":
                                b4TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B5":
                                b5TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B6":
                                b6TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B7":
                                b7TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B8":
                                b8TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B9":
                                b9TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "B10":
                                b10TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C1":
                                c1TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C2":
                                c2TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C3":
                                c3TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C4":
                                c4TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C5":
                                c5TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C6":
                                c6TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C7":
                                c7TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C8":
                                c8TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C9":
                                c9TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "C10":
                                c10TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D1":
                                d1TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D2":
                                d2TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D3":
                                d3TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D4":
                                d4TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D5":
                                d5TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D6":
                                d6TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D7":
                                d7TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D8":
                                d8TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D9":
                                d9TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            case "D10":
                                d10TogBtn.setEnabled(false);
                                noOfReservedSeats++;
                                break;
                            default: {
                            }
                        }
                    });
                }
            }
        }
    }
    
    String generatedColumns[] = {"ID"};
    private int storeBookedMovie() {
        String query = "INSERT INTO `booked_movie`(`movie_title`, `screen`, `ticket_price`) VALUES (?, ?, ?)";
        int id = 0;
        try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query, generatedColumns)) {
            pst.setString(1, movietitle);
            pst.setString(2, screenLabel.getText());
            pst.setDouble(3, ticketPrice);
            pst.execute();
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    id = rs.getInt(1);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookTicket.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        moviePanel1 = new javax.swing.JPanel();
        movieLabel = new javax.swing.JLabel();
        movieTitle = new javax.swing.JLabel();
        ratingLabel = new javax.swing.JLabel();
        starLabel1 = new javax.swing.JLabel();
        runtimeLabel = new javax.swing.JLabel();
        genreLabel = new javax.swing.JLabel();
        contentRatingLabel = new javax.swing.JLabel();
        ticketLabel = new javax.swing.JLabel();
        tckPriceLabel = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        descriptionTextArea = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        noOfTcksLabel = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        totalAmountLabel = new javax.swing.JLabel();
        confirmBtn = new javax.swing.JButton();
        jLabel30 = new javax.swing.JLabel();
        seatsLabel = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        screenLabel = new javax.swing.JLabel();
        showtimeCombo = new javax.swing.JComboBox<>();
        a1TogBtn = new javax.swing.JToggleButton();
        a2TogBtn = new javax.swing.JToggleButton();
        a3TogBtn = new javax.swing.JToggleButton();
        a4TogBtn = new javax.swing.JToggleButton();
        a5TogBtn = new javax.swing.JToggleButton();
        a6TogBtn = new javax.swing.JToggleButton();
        a7TogBtn = new javax.swing.JToggleButton();
        a8TogBtn = new javax.swing.JToggleButton();
        a9TogBtn = new javax.swing.JToggleButton();
        a10TogBtn = new javax.swing.JToggleButton();
        b1TogBtn = new javax.swing.JToggleButton();
        b2TogBtn = new javax.swing.JToggleButton();
        b3TogBtn = new javax.swing.JToggleButton();
        b4TogBtn = new javax.swing.JToggleButton();
        b5TogBtn = new javax.swing.JToggleButton();
        b6TogBtn = new javax.swing.JToggleButton();
        b7TogBtn = new javax.swing.JToggleButton();
        b8TogBtn = new javax.swing.JToggleButton();
        b9TogBtn = new javax.swing.JToggleButton();
        b10TogBtn = new javax.swing.JToggleButton();
        c1TogBtn = new javax.swing.JToggleButton();
        c2TogBtn = new javax.swing.JToggleButton();
        c3TogBtn = new javax.swing.JToggleButton();
        c4TogBtn = new javax.swing.JToggleButton();
        c5TogBtn = new javax.swing.JToggleButton();
        c6TogBtn = new javax.swing.JToggleButton();
        c7TogBtn = new javax.swing.JToggleButton();
        c8TogBtn = new javax.swing.JToggleButton();
        c9TogBtn = new javax.swing.JToggleButton();
        c10TogBtn = new javax.swing.JToggleButton();
        d1TogBtn = new javax.swing.JToggleButton();
        d2TogBtn = new javax.swing.JToggleButton();
        d3TogBtn = new javax.swing.JToggleButton();
        d4TogBtn = new javax.swing.JToggleButton();
        d5TogBtn = new javax.swing.JToggleButton();
        d6TogBtn = new javax.swing.JToggleButton();
        d7TogBtn = new javax.swing.JToggleButton();
        d8TogBtn = new javax.swing.JToggleButton();
        d9TogBtn = new javax.swing.JToggleButton();
        d10TogBtn = new javax.swing.JToggleButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(102, 102, 102));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        moviePanel1.setBackground(new java.awt.Color(255, 255, 255));
        moviePanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        movieLabel.setBackground(new java.awt.Color(255, 255, 255));
        movieLabel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        movieLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        moviePanel1.add(movieLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 155));

        movieTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        movieTitle.setForeground(new java.awt.Color(235, 16, 42));
        moviePanel1.add(movieTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 240, -1));
        moviePanel1.add(ratingLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 173, -1, -1));

        starLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_star_20px.png"))); // NOI18N
        moviePanel1.add(starLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));
        moviePanel1.add(runtimeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, -1, -1));
        moviePanel1.add(genreLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, -1, -1));
        moviePanel1.add(contentRatingLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 173, -1, -1));

        ticketLabel.setText("Ticket Price :");
        moviePanel1.add(ticketLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 460, -1, -1));
        moviePanel1.add(tckPriceLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 460, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_clock_20px.png"))); // NOI18N
        moviePanel1.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, -1, -1));

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_menu_20px.png"))); // NOI18N
        moviePanel1.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, -1, -1));

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_movie_ticket_20px.png"))); // NOI18N
        moviePanel1.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 460, -1, -1));

        descriptionTextArea.setEditable(false);
        descriptionTextArea.setColumns(20);
        descriptionTextArea.setLineWrap(true);
        descriptionTextArea.setRows(5);
        descriptionTextArea.setWrapStyleWord(true);
        descriptionTextArea.setBorder(null);
        jScrollPane1.setViewportView(descriptionTextArea);

        moviePanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 230, 120));

        getContentPane().add(moviePanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 21, 250, 540));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(235, 16, 42));
        jLabel7.setText("Total Amount");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 10, -1, -1));
        jPanel2.add(noOfTcksLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 40, -1, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(235, 16, 42));
        jLabel9.setText("Tickets");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, -1, -1));
        jPanel2.add(totalAmountLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, -1, -1));

        confirmBtn.setText("Confirm");
        confirmBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmBtnActionPerformed(evt);
            }
        });
        jPanel2.add(confirmBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 30, -1, -1));

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(235, 16, 42));
        jLabel30.setText("Seats");
        jPanel2.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));
        jPanel2.add(seatsLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 480, 590, 70));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        screenLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        screenLabel.setForeground(new java.awt.Color(235, 16, 42));
        jPanel1.add(screenLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 15, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, 570, 50));

        showtimeCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select showtime", "10:30 AM", "1:30 PM", "4:30 PM", "7:30 PM" }));
        showtimeCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showtimeComboActionPerformed(evt);
            }
        });
        getContentPane().add(showtimeCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 50, -1, -1));

        a1TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a1TogBtn.setAlignmentY(0.0F);
        a1TogBtn.setBorder(null);
        a1TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a1TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a1TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 190, -1, -1));

        a2TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a2TogBtn.setAlignmentY(0.0F);
        a2TogBtn.setBorder(null);
        a2TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a2TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a2TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 190, -1, -1));

        a3TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a3TogBtn.setAlignmentY(0.0F);
        a3TogBtn.setBorder(null);
        a3TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a3TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a3TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 190, -1, -1));

        a4TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a4TogBtn.setAlignmentY(0.0F);
        a4TogBtn.setBorder(null);
        a4TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a4TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a4TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 190, -1, -1));

        a5TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a5TogBtn.setAlignmentY(0.0F);
        a5TogBtn.setBorder(null);
        a5TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a5TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a5TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 190, -1, -1));

        a6TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a6TogBtn.setAlignmentY(0.0F);
        a6TogBtn.setBorder(null);
        a6TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a6TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a6TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 190, -1, -1));

        a7TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a7TogBtn.setAlignmentY(0.0F);
        a7TogBtn.setBorder(null);
        a7TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a7TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a7TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 190, -1, -1));

        a8TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a8TogBtn.setAlignmentY(0.0F);
        a8TogBtn.setBorder(null);
        a8TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a8TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a8TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 190, -1, -1));

        a9TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a9TogBtn.setAlignmentY(0.0F);
        a9TogBtn.setBorder(null);
        a9TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a9TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a9TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 190, -1, -1));

        a10TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        a10TogBtn.setAlignmentY(0.0F);
        a10TogBtn.setBorder(null);
        a10TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a10TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(a10TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 190, -1, -1));

        b1TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b1TogBtn.setAlignmentY(0.0F);
        b1TogBtn.setBorder(null);
        b1TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b1TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b1TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 240, -1, -1));

        b2TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b2TogBtn.setAlignmentY(0.0F);
        b2TogBtn.setBorder(null);
        b2TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b2TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b2TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 240, -1, -1));

        b3TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b3TogBtn.setAlignmentY(0.0F);
        b3TogBtn.setBorder(null);
        b3TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b3TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b3TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 240, -1, -1));

        b4TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b4TogBtn.setAlignmentY(0.0F);
        b4TogBtn.setBorder(null);
        b4TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b4TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b4TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 240, -1, -1));

        b5TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b5TogBtn.setAlignmentY(0.0F);
        b5TogBtn.setBorder(null);
        b5TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b5TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b5TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 240, -1, -1));

        b6TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b6TogBtn.setAlignmentY(0.0F);
        b6TogBtn.setBorder(null);
        b6TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b6TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b6TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 240, -1, -1));

        b7TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b7TogBtn.setAlignmentY(0.0F);
        b7TogBtn.setBorder(null);
        b7TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b7TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b7TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 240, -1, -1));

        b8TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b8TogBtn.setAlignmentY(0.0F);
        b8TogBtn.setBorder(null);
        b8TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b8TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b8TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 240, -1, -1));

        b9TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b9TogBtn.setAlignmentY(0.0F);
        b9TogBtn.setBorder(null);
        b9TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b9TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b9TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 240, -1, -1));

        b10TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        b10TogBtn.setAlignmentY(0.0F);
        b10TogBtn.setBorder(null);
        b10TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b10TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(b10TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 240, -1, -1));

        c1TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c1TogBtn.setAlignmentY(0.0F);
        c1TogBtn.setBorder(null);
        c1TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c1TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c1TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, -1, -1));

        c2TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c2TogBtn.setAlignmentY(0.0F);
        c2TogBtn.setBorder(null);
        c2TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c2TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c2TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 290, -1, -1));

        c3TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c3TogBtn.setAlignmentY(0.0F);
        c3TogBtn.setBorder(null);
        c3TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c3TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c3TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 290, -1, -1));

        c4TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c4TogBtn.setAlignmentY(0.0F);
        c4TogBtn.setBorder(null);
        c4TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c4TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c4TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 290, -1, -1));

        c5TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c5TogBtn.setAlignmentY(0.0F);
        c5TogBtn.setBorder(null);
        c5TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c5TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c5TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 290, -1, -1));

        c6TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c6TogBtn.setAlignmentY(0.0F);
        c6TogBtn.setBorder(null);
        c6TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c6TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c6TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 290, -1, -1));

        c7TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c7TogBtn.setAlignmentY(0.0F);
        c7TogBtn.setBorder(null);
        c7TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c7TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c7TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 290, -1, -1));

        c8TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c8TogBtn.setAlignmentY(0.0F);
        c8TogBtn.setBorder(null);
        c8TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c8TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c8TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 290, -1, -1));

        c9TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c9TogBtn.setAlignmentY(0.0F);
        c9TogBtn.setBorder(null);
        c9TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c9TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c9TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 290, -1, -1));

        c10TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        c10TogBtn.setAlignmentY(0.0F);
        c10TogBtn.setBorder(null);
        c10TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                c10TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(c10TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 290, -1, -1));

        d1TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d1TogBtn.setAlignmentY(0.0F);
        d1TogBtn.setBorder(null);
        d1TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d1TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d1TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 340, -1, -1));

        d2TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d2TogBtn.setAlignmentY(0.0F);
        d2TogBtn.setBorder(null);
        d2TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d2TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d2TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 340, -1, -1));

        d3TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d3TogBtn.setAlignmentY(0.0F);
        d3TogBtn.setBorder(null);
        d3TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d3TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d3TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 340, -1, -1));

        d4TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d4TogBtn.setAlignmentY(0.0F);
        d4TogBtn.setBorder(null);
        d4TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d4TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d4TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 340, -1, -1));

        d5TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d5TogBtn.setAlignmentY(0.0F);
        d5TogBtn.setBorder(null);
        d5TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d5TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d5TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 340, -1, -1));

        d6TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d6TogBtn.setAlignmentY(0.0F);
        d6TogBtn.setBorder(null);
        d6TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d6TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d6TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 340, -1, -1));

        d7TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d7TogBtn.setAlignmentY(0.0F);
        d7TogBtn.setBorder(null);
        d7TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d7TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d7TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 340, -1, -1));

        d8TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d8TogBtn.setAlignmentY(0.0F);
        d8TogBtn.setBorder(null);
        d8TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d8TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d8TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 340, -1, -1));

        d9TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d9TogBtn.setAlignmentY(0.0F);
        d9TogBtn.setBorder(null);
        d9TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d9TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d9TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 340, -1, -1));

        d10TogBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/seatAvailableBtn.png"))); // NOI18N
        d10TogBtn.setAlignmentY(0.0F);
        d10TogBtn.setBorder(null);
        d10TogBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                d10TogBtnActionPerformed(evt);
            }
        });
        getContentPane().add(d10TogBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 340, -1, -1));

        jLabel4.setText("A");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 200, 10, -1));

        jLabel3.setText("B");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 240, 10, -1));

        jLabel6.setText("C");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 290, 10, -1));

        jLabel5.setText("D");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 350, 10, -1));

        jLabel14.setText("1");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 390, 10, -1));

        jLabel15.setText("2");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 390, 10, -1));

        jLabel13.setText("3");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 390, 10, -1));

        jLabel18.setText("4");
        getContentPane().add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 390, 10, -1));

        jLabel17.setText("5");
        getContentPane().add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 390, 10, -1));

        jLabel11.setText("6");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 390, 10, -1));

        jLabel12.setText("7");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 390, 10, -1));

        jLabel20.setText("8");
        getContentPane().add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 390, 10, -1));

        jLabel21.setText("9");
        getContentPane().add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 390, 10, -1));

        jLabel10.setText("10");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 390, 20, -1));

        jPanel4.setBackground(new java.awt.Color(235, 16, 42));
        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 430, 20, 20));

        jLabel22.setText("Seat Available");
        getContentPane().add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 430, 80, 20));

        jPanel5.setBackground(new java.awt.Color(168, 168, 168));
        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 430, 20, 20));

        jLabel25.setText("Seat Reserved");
        getContentPane().add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 430, 90, 20));

        jPanel6.setBackground(new java.awt.Color(30, 145, 64));
        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 430, 20, 20));

        jLabel24.setText("Your Seat");
        getContentPane().add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 430, 70, 20));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void confirmBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmBtnActionPerformed
        if (showtimeCombo.getSelectedItem().equals("Select showtime")) {
            JOptionPane.showMessageDialog(null, "You cannot proceed until a showtime is picked", "Showtime", 2);
            return;
        }
        int bookedMovieID = storeBookedMovie();
        String query = "INSERT INTO `bookings`(`userid`, `booked_movie_id`, `seat`, `no_of_tickets`, `purchased_date`, `booked_date`, `showtime`, `total_amount`) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = Connectdb.getConnection().prepareStatement(query)) {
            pst.setInt(1, userid);
            pst.setInt(2, bookedMovieID);
            pst.setString(3, str);
            pst.setInt(4, noOfChecked);

            String nowdate = String.format("%1$tY-%1$tm-%1$td", LocalDate.now());
            java.sql.Date formatdate = java.sql.Date.valueOf(nowdate);
            pst.setDate(5, formatdate);

            String dateStr = String.format("%1$tY-%1$tm-%1$td", pickDate.getDate());
            java.sql.Date date = java.sql.Date.valueOf(dateStr);
            pst.setDate(6, date);

            pst.setString(7, showtimeCombo.getSelectedItem().toString());
            pst.setInt(8, totalAmount);
            pst.execute();
        } catch (SQLException ex) {
            Logger.getLogger(BookTicket.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error while reserving seats: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(null, "Your seats have been reserved.");
        Invoice invoice = new Invoice(userid, bookedMovieID);
        invoice.pack();
        invoice.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_confirmBtnActionPerformed

    private void showtimeComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showtimeComboActionPerformed
        if (pickDate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Please pick a date", "Date", 2);
        } else {
            if (!showtimeCombo.getSelectedItem().equals("Select showtime")) {
                resetSeats();
                getAlreadyReservedSeats(String.format("%1$tY-%1$tm-%1$td", pickDate.getDate()), showtimeCombo.getSelectedItem().toString());
            } else {
                JOptionPane.showMessageDialog(null, "Please pick a show time", "Showtime", 2);
            }
        }
    }//GEN-LAST:event_showtimeComboActionPerformed

    private void setTogBtnIcon(JToggleButton btn, String iconName) {
        try {
            Image seat = ImageIO.read(getClass().getResource("/Icon/" + iconName + ".png"));
            btn.setIcon(new ImageIcon(seat));
        } catch (IOException ex) {
            Logger.getLogger(BookTicket.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    ArrayList<String> seatList = new ArrayList<>();
    String str;
    private int noOfChecked = 0;
    private int ticketPrice = 0;
    private int totalAmount = 0;

    private void checkSeat(JToggleButton btn, String seat) {
        if (showtimeCombo.getSelectedItem().equals("Select showtime")) {
            JOptionPane.showMessageDialog(null, "Please pick a show time", "Showtime", JOptionPane.WARNING_MESSAGE);
        } else {
            if (btn.isSelected()) {
                setTogBtnIcon(btn, "seatYourBtn");
                seatList.add(seat);
                str = String.join(",", seatList);
                noOfChecked++;
                totalAmount += ticketPrice;
            } else {
                setTogBtnIcon(btn, "seatAvailableBtn");
                seatList.remove(seat);
                str = String.join(",", seatList);
                noOfChecked = Math.max(0, noOfChecked - 1); // Pastikan noOfChecked tidak negatif
                totalAmount = Math.max(0, totalAmount - ticketPrice); // Pastikan totalAmount tidak negatif
            }
            seatsLabel.setText(str);
            noOfTcksLabel.setText(noOfChecked + " Tickets");
            totalAmountLabel.setText("Rp: " + totalAmount);

            confirmBtn.setEnabled(noOfChecked != 0);
        }
    }
    
    private void a4TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a4TogBtnActionPerformed
        checkSeat(a4TogBtn, "A4");
    }//GEN-LAST:event_a4TogBtnActionPerformed

    private void a5TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a5TogBtnActionPerformed
        checkSeat(a5TogBtn, "A5");
    }//GEN-LAST:event_a5TogBtnActionPerformed

    private void a6TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a6TogBtnActionPerformed
        checkSeat(a6TogBtn, "A6");
    }//GEN-LAST:event_a6TogBtnActionPerformed

    private void a7TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a7TogBtnActionPerformed
        checkSeat(a7TogBtn, "A7");
    }//GEN-LAST:event_a7TogBtnActionPerformed

    private void a8TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a8TogBtnActionPerformed
        checkSeat(a8TogBtn, "A8");
    }//GEN-LAST:event_a8TogBtnActionPerformed

    private void a9TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a9TogBtnActionPerformed
        checkSeat(a9TogBtn, "A9");
    }//GEN-LAST:event_a9TogBtnActionPerformed

    private void a10TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a10TogBtnActionPerformed
        checkSeat(a10TogBtn, "A10");
    }//GEN-LAST:event_a10TogBtnActionPerformed

    private void b1TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b1TogBtnActionPerformed
        checkSeat(b1TogBtn, "B1");
    }//GEN-LAST:event_b1TogBtnActionPerformed

    private void b2TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b2TogBtnActionPerformed
        checkSeat(b2TogBtn, "B2");
    }//GEN-LAST:event_b2TogBtnActionPerformed

    private void b3TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b3TogBtnActionPerformed
        checkSeat(b3TogBtn, "B3");
    }//GEN-LAST:event_b3TogBtnActionPerformed

    private void b4TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b4TogBtnActionPerformed
        checkSeat(b4TogBtn, "B4");
    }//GEN-LAST:event_b4TogBtnActionPerformed

    private void b5TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b5TogBtnActionPerformed
        checkSeat(b5TogBtn, "B5");
    }//GEN-LAST:event_b5TogBtnActionPerformed

    private void b6TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b6TogBtnActionPerformed
        checkSeat(b6TogBtn, "B6");
    }//GEN-LAST:event_b6TogBtnActionPerformed

    private void b7TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b7TogBtnActionPerformed
        checkSeat(b7TogBtn, "B7");
    }//GEN-LAST:event_b7TogBtnActionPerformed

    private void b8TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b8TogBtnActionPerformed
        checkSeat(b8TogBtn, "B8");
    }//GEN-LAST:event_b8TogBtnActionPerformed

    private void b9TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b9TogBtnActionPerformed
        checkSeat(b9TogBtn, "B9");
    }//GEN-LAST:event_b9TogBtnActionPerformed

    private void b10TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b10TogBtnActionPerformed
        checkSeat(b10TogBtn, "B10");
    }//GEN-LAST:event_b10TogBtnActionPerformed

    private void c1TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c1TogBtnActionPerformed
        checkSeat(c1TogBtn, "C1");
    }//GEN-LAST:event_c1TogBtnActionPerformed

    private void c2TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c2TogBtnActionPerformed
        checkSeat(c2TogBtn, "C2");
    }//GEN-LAST:event_c2TogBtnActionPerformed

    private void c3TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c3TogBtnActionPerformed
        checkSeat(c3TogBtn, "C3");
    }//GEN-LAST:event_c3TogBtnActionPerformed

    private void c4TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c4TogBtnActionPerformed
        checkSeat(c4TogBtn, "C4");
    }//GEN-LAST:event_c4TogBtnActionPerformed

    private void c5TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c5TogBtnActionPerformed
        checkSeat(c5TogBtn, "C5");
    }//GEN-LAST:event_c5TogBtnActionPerformed

    private void c6TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c6TogBtnActionPerformed
        checkSeat(c6TogBtn, "C6");
    }//GEN-LAST:event_c6TogBtnActionPerformed

    private void c7TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c7TogBtnActionPerformed
        checkSeat(c7TogBtn, "C7");
    }//GEN-LAST:event_c7TogBtnActionPerformed

    private void c8TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c8TogBtnActionPerformed
        checkSeat(c8TogBtn, "C8");
    }//GEN-LAST:event_c8TogBtnActionPerformed

    private void c9TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c9TogBtnActionPerformed
        checkSeat(c9TogBtn, "C9");
    }//GEN-LAST:event_c9TogBtnActionPerformed

    private void c10TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_c10TogBtnActionPerformed
        checkSeat(c10TogBtn, "C10");
    }//GEN-LAST:event_c10TogBtnActionPerformed

    private void d1TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d1TogBtnActionPerformed
        checkSeat(d1TogBtn, "D1");
    }//GEN-LAST:event_d1TogBtnActionPerformed

    private void d2TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d2TogBtnActionPerformed
        checkSeat(d2TogBtn, "D2");
    }//GEN-LAST:event_d2TogBtnActionPerformed

    private void d3TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d3TogBtnActionPerformed
        checkSeat(d3TogBtn, "D3");
    }//GEN-LAST:event_d3TogBtnActionPerformed

    private void d4TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d4TogBtnActionPerformed
        checkSeat(d4TogBtn, "D4");
    }//GEN-LAST:event_d4TogBtnActionPerformed

    private void d5TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d5TogBtnActionPerformed
        checkSeat(d5TogBtn, "D5");
    }//GEN-LAST:event_d5TogBtnActionPerformed

    private void d6TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d6TogBtnActionPerformed
        checkSeat(d6TogBtn, "D6");
    }//GEN-LAST:event_d6TogBtnActionPerformed

    private void d7TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d7TogBtnActionPerformed
        checkSeat(d7TogBtn, "D7");
    }//GEN-LAST:event_d7TogBtnActionPerformed

    private void d8TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d8TogBtnActionPerformed
        checkSeat(d8TogBtn, "D8");
    }//GEN-LAST:event_d8TogBtnActionPerformed

    private void d9TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d9TogBtnActionPerformed
        checkSeat(d9TogBtn, "D9");
    }//GEN-LAST:event_d9TogBtnActionPerformed

    private void d10TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_d10TogBtnActionPerformed
        checkSeat(d10TogBtn, "D10");
    }//GEN-LAST:event_d10TogBtnActionPerformed

    private void a1TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a1TogBtnActionPerformed
        // TODO add your handling code here:
        checkSeat(a1TogBtn, "A1");

    }//GEN-LAST:event_a1TogBtnActionPerformed

    private void a2TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a2TogBtnActionPerformed
        // TODO add your handling code here:
        checkSeat(a2TogBtn, "A2");

    }//GEN-LAST:event_a2TogBtnActionPerformed

    private void a3TogBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a3TogBtnActionPerformed
        // TODO add your handling code here:
        checkSeat(a3TogBtn, "A3");

    }//GEN-LAST:event_a3TogBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton a10TogBtn;
    private javax.swing.JToggleButton a1TogBtn;
    private javax.swing.JToggleButton a2TogBtn;
    private javax.swing.JToggleButton a3TogBtn;
    private javax.swing.JToggleButton a4TogBtn;
    private javax.swing.JToggleButton a5TogBtn;
    private javax.swing.JToggleButton a6TogBtn;
    private javax.swing.JToggleButton a7TogBtn;
    private javax.swing.JToggleButton a8TogBtn;
    private javax.swing.JToggleButton a9TogBtn;
    private javax.swing.JToggleButton b10TogBtn;
    private javax.swing.JToggleButton b1TogBtn;
    private javax.swing.JToggleButton b2TogBtn;
    private javax.swing.JToggleButton b3TogBtn;
    private javax.swing.JToggleButton b4TogBtn;
    private javax.swing.JToggleButton b5TogBtn;
    private javax.swing.JToggleButton b6TogBtn;
    private javax.swing.JToggleButton b7TogBtn;
    private javax.swing.JToggleButton b8TogBtn;
    private javax.swing.JToggleButton b9TogBtn;
    private javax.swing.JToggleButton c10TogBtn;
    private javax.swing.JToggleButton c1TogBtn;
    private javax.swing.JToggleButton c2TogBtn;
    private javax.swing.JToggleButton c3TogBtn;
    private javax.swing.JToggleButton c4TogBtn;
    private javax.swing.JToggleButton c5TogBtn;
    private javax.swing.JToggleButton c6TogBtn;
    private javax.swing.JToggleButton c7TogBtn;
    private javax.swing.JToggleButton c8TogBtn;
    private javax.swing.JToggleButton c9TogBtn;
    private javax.swing.JButton confirmBtn;
    private javax.swing.JLabel contentRatingLabel;
    private javax.swing.JToggleButton d10TogBtn;
    private javax.swing.JToggleButton d1TogBtn;
    private javax.swing.JToggleButton d2TogBtn;
    private javax.swing.JToggleButton d3TogBtn;
    private javax.swing.JToggleButton d4TogBtn;
    private javax.swing.JToggleButton d5TogBtn;
    private javax.swing.JToggleButton d6TogBtn;
    private javax.swing.JToggleButton d7TogBtn;
    private javax.swing.JToggleButton d8TogBtn;
    private javax.swing.JToggleButton d9TogBtn;
    private javax.swing.JTextArea descriptionTextArea;
    private javax.swing.JLabel genreLabel;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel movieLabel;
    private javax.swing.JPanel moviePanel1;
    private javax.swing.JLabel movieTitle;
    private javax.swing.JLabel noOfTcksLabel;
    private javax.swing.JLabel ratingLabel;
    private javax.swing.JLabel runtimeLabel;
    private javax.swing.JLabel screenLabel;
    private javax.swing.JLabel seatsLabel;
    private javax.swing.JComboBox<String> showtimeCombo;
    private javax.swing.JLabel starLabel1;
    private javax.swing.JLabel tckPriceLabel;
    private javax.swing.JLabel ticketLabel;
    private javax.swing.JLabel totalAmountLabel;
    // End of variables declaration//GEN-END:variables

    private com.toedter.calendar.JDateChooser pickDate;
}
