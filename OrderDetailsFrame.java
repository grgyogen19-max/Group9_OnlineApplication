/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author rosha
 */
public class OrderDetailsFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OrderDetailsFrame.class.getName());

    /**
     * Creates new form OrderDetailsFrame
     */
        public OrderDetailsFrame() {
        initComponents();
        setTitle("NexaCart - Order Details");
        fitWindow();
        loadDetails();
        connectButtons();
    }

    // Opens at the full design size, with scrollbars if the screen is smaller
    private void fitWindow() {
        java.awt.Container page = getContentPane();
        page.setPreferredSize(page.getPreferredSize());
        setContentPane(new javax.swing.JScrollPane(page));
        pack();
        java.awt.Rectangle screen = java.awt.GraphicsEnvironment
                .getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setSize(Math.min(getWidth(), screen.width), Math.min(getHeight(), screen.height));
        setLocationRelativeTo(null);
    }

    // Shows the saved profile details on this screen
    private void loadDetails() {
        java.util.prefs.Preferences store = java.util.prefs.Preferences
                .userNodeForPackage(OrderDetailsFrame.class).node("NexaCartProfileDemo");
        orderdatelabel1.setText("Order #NC-2026-1048");
        name.setText(store.get("name", "Demo Customer"));
        email.setText(store.get("email", "customer@example.com"));
        number.setText(store.get("phone", "+977 9840000000"));
        kathmandunepal.setText(store.get("address", "Kathmandu, Nepal"));
        searchtextfield.setText("");
        searchtextfield.setToolTipText("Search order items and press Enter");
    }

    private void connectButtons() {
        downloadinvoicebutton.addActionListener(e -> saveInvoice());
        searchtextfield.addActionListener(e -> searchItems());
        backtoorderhistorybutton.addActionListener(e -> say("Order history: NC-2026-1048 (Delivered)"));
        notificationbutton.addActionListener(e -> say("Order NC-2026-1048 has been delivered."));
        Dashboardbutton.addActionListener(e -> say("Dashboard page is not connected yet."));
        productbutton.addActionListener(e -> say("Product page is not connected yet."));
        Mycartbutton.addActionListener(e -> say("My Cart page is not connected yet."));
        jButton1.addActionListener(e -> say("My Cart page is not connected yet."));
        Couponsbutton.addActionListener(e -> say("Coupons page is not connected yet."));
        Ordersbutton.addActionListener(e -> say("You are viewing your order."));
        Wishlistbutton.addActionListener(e -> say("Wishlist page is not connected yet."));
        Settingsbutton.addActionListener(e -> say("Settings page is not connected yet."));
        Profilebutton.addActionListener(e -> openProfile());
        profileiconbutton.addActionListener(e -> openProfile());
        Logoutbutton.addActionListener(e -> {
            int answer = javax.swing.JOptionPane.showConfirmDialog(this, "Do you want to logout?",
                    "Logout", javax.swing.JOptionPane.YES_NO_OPTION);
            if (answer == javax.swing.JOptionPane.YES_OPTION) dispose();
        });
    }

    private void say(String message) {
        javax.swing.JOptionPane.showMessageDialog(this, message);
    }

    private void openProfile() {
        try {
            Object page = Class.forName("view.UserprofileFrame").getDeclaredConstructor().newInstance();
            ((javax.swing.JFrame) page).setVisible(true);
        } catch (ReflectiveOperationException ex) {
            say("Profile page is not available in this project.");
        }
    }

    private void searchItems() {
        String query = searchtextfield.getText().trim().toLowerCase();
        boolean first = productname1.getText().toLowerCase().contains(query);
        boolean second = productname2.getText().toLowerCase().contains(query);
        boolean third = productname3.getText().toLowerCase().contains(query);
        productdetail1.setVisible(first);
        product1.setVisible(first);
        productdetail2.setVisible(second);
        jPanel10.setVisible(second);
        productdetail3.setVisible(third);
        product3.setVisible(third);
        if (!first && !second && !third) say("No matching items.");
    }

    private void saveInvoice() {
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setSelectedFile(new java.io.File("NC-2026-1048-invoice.txt"));
        if (chooser.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.util.List<String> lines = java.util.Arrays.asList(
                "NexaCart Demo Invoice", orderdatelabel1.getText(), orderdatelabel2.getText(),
                "Customer: " + name.getText(), "Email: " + email.getText(),
                "Phone: " + number.getText(), "Address: " + kathmandunepal.getText(), "",
                "Apple iPhone 15   $799", "Wireless Earbuds  $129", "Smart Watch       $249",
                "Total: $1177");
        try {
            java.nio.file.Files.write(chooser.getSelectedFile().toPath(), lines);
            say("Invoice saved.");
        } catch (java.io.IOException ex) {
            say("Could not save the invoice.");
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

        topsearchpanel = new javax.swing.JPanel();
        logolabel = new javax.swing.JLabel();
        notificationbutton = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        searchtextfield = new javax.swing.JTextField();
        profileiconbutton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();
        sidepanel = new javax.swing.JPanel();
        profilepanel = new javax.swing.JPanel();
        Profilebutton = new javax.swing.JButton();
        profileicon = new javax.swing.JLabel();
        orderspanel = new javax.swing.JPanel();
        Ordersbutton = new javax.swing.JButton();
        ordersicon = new javax.swing.JLabel();
        couponspanel = new javax.swing.JPanel();
        Couponsbutton = new javax.swing.JButton();
        couponsicon = new javax.swing.JLabel();
        mycartpanel = new javax.swing.JPanel();
        Mycartbutton = new javax.swing.JButton();
        mycarticon = new javax.swing.JLabel();
        productpanel = new javax.swing.JPanel();
        productbutton = new javax.swing.JButton();
        producticon = new javax.swing.JLabel();
        dashboardpanel = new javax.swing.JPanel();
        Dashboardbutton = new javax.swing.JButton();
        dashboardicon = new javax.swing.JLabel();
        settingspanel = new javax.swing.JPanel();
        Settingsbutton = new javax.swing.JButton();
        settingsicon = new javax.swing.JLabel();
        wishlistpanel = new javax.swing.JPanel();
        Wishlistbutton = new javax.swing.JButton();
        wishlisticon = new javax.swing.JLabel();
        logoutpanel = new javax.swing.JPanel();
        Logoutbutton = new javax.swing.JButton();
        logouticon = new javax.swing.JLabel();
        centerpanel = new javax.swing.JPanel();
        progresspanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        customerinfopanel = new javax.swing.JPanel();
        customerinformation = new javax.swing.JLabel();
        name = new javax.swing.JLabel();
        email = new javax.swing.JLabel();
        number = new javax.swing.JLabel();
        profileavataricon = new javax.swing.JLabel();
        customerinfoicon = new javax.swing.JLabel();
        phoneicon = new javax.swing.JLabel();
        emailicon = new javax.swing.JLabel();
        addresspanel = new javax.swing.JPanel();
        shippingaddress = new javax.swing.JLabel();
        location = new javax.swing.JLabel();
        kathmandunepal = new javax.swing.JLabel();
        locationicon = new javax.swing.JLabel();
        mapicon = new javax.swing.JLabel();
        itemspanel = new javax.swing.JPanel();
        productdetail = new javax.swing.JPanel();
        product = new javax.swing.JLabel();
        quantity = new javax.swing.JLabel();
        unitprice = new javax.swing.JLabel();
        totalprice = new javax.swing.JLabel();
        productdetail3 = new javax.swing.JPanel();
        productname3 = new javax.swing.JLabel();
        productquantity3 = new javax.swing.JLabel();
        totalprice3 = new javax.swing.JLabel();
        unitprice3 = new javax.swing.JLabel();
        productdetail1 = new javax.swing.JPanel();
        productname1 = new javax.swing.JLabel();
        productquantity1 = new javax.swing.JLabel();
        totalprice1 = new javax.swing.JLabel();
        unitprice1 = new javax.swing.JLabel();
        productdetail2 = new javax.swing.JPanel();
        productname2 = new javax.swing.JLabel();
        productquantity2 = new javax.swing.JLabel();
        totalprice2 = new javax.swing.JLabel();
        unitprice2 = new javax.swing.JLabel();
        product3 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        productimage3 = new javax.swing.JLabel();
        product1 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        productimage1 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        product2 = new javax.swing.JLabel();
        orderitems = new javax.swing.JLabel();
        ordercubeicon = new javax.swing.JLabel();
        orderdetailslabel = new javax.swing.JLabel();
        backtoorderhistorybutton = new javax.swing.JButton();
        viewcompletedetailsofyourorderlabel = new javax.swing.JLabel();
        deliverydatepanel = new javax.swing.JPanel();
        delivereddatelabel = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        paymentpanel = new javax.swing.JPanel();
        paymentmethodpanel = new javax.swing.JPanel();
        paymentmethod = new javax.swing.JLabel();
        esewa = new javax.swing.JLabel();
        paymenticon = new javax.swing.JLabel();
        paymentstatuspanel = new javax.swing.JPanel();
        paymentstatus = new javax.swing.JLabel();
        status = new javax.swing.JLabel();
        orderdatepanel = new javax.swing.JPanel();
        orderdatelabel1 = new javax.swing.JLabel();
        orderdatelabel2 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        downloadinvoicepanel = new javax.swing.JPanel();
        downloadinvoicebutton = new javax.swing.JButton();
        downloadicon = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(780, 680));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        topsearchpanel.setBackground(new java.awt.Color(255, 255, 255));
        topsearchpanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        topsearchpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logolabel.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Downloads\\NexaCart-logo-medium.png")); // NOI18N
        logolabel.setText("jLabel2");
        topsearchpanel.add(logolabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 180, 60));

        notificationbutton.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Downloads\\bell-icon-medium.png")); // NOI18N
        notificationbutton.setBorder(null);
        topsearchpanel.add(notificationbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 0, 31, 50));
        topsearchpanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(194, 20, 23, 20));

        searchtextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        searchtextfield.setForeground(new java.awt.Color(74, 98, 131));
        searchtextfield.setText("           Search for products,brands and more");
        searchtextfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(74, 98, 131), 1, true));
        searchtextfield.addActionListener(this::searchtextfieldActionPerformed);
        topsearchpanel.add(searchtextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, 248, 40));

        profileiconbutton.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Downloads\\account-profile-icon-medium.png")); // NOI18N
        profileiconbutton.setBorder(null);
        topsearchpanel.add(profileiconbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(727, 0, 60, 50));

        jButton1.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Downloads\\cart-icon-medium.png")); // NOI18N
        jButton1.setBorder(null);
        topsearchpanel.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 0, 30, 50));

        jLabel42.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\search-magnifier-20x17.png")); // NOI18N
        jLabel42.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2));
        topsearchpanel.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 10, 30, 40));

        getContentPane().add(topsearchpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 799, 60));

        sidepanel.setBackground(new java.awt.Color(255, 255, 255));
        sidepanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        sidepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        profilepanel.setBackground(new java.awt.Color(255, 255, 255));
        profilepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Profilebutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Profilebutton.setText("Profile");
        Profilebutton.setBorder(null);
        Profilebutton.addActionListener(this::ProfilebuttonActionPerformed);
        profilepanel.add(Profilebutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        profileicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\customer-user-22x28.png")); // NOI18N
        profilepanel.add(profileicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 0, 30, 30));

        sidepanel.add(profilepanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 150, 39));

        orderspanel.setBackground(new java.awt.Color(204, 204, 204));
        orderspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Ordersbutton.setBackground(new java.awt.Color(204, 204, 204));
        Ordersbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Ordersbutton.setText("Orders");
        Ordersbutton.setBorder(null);
        orderspanel.add(Ordersbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        ordersicon.setBackground(new java.awt.Color(204, 204, 204));
        ordersicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-orders-20x20.png")); // NOI18N
        ordersicon.setOpaque(true);
        orderspanel.add(ordersicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 30));

        sidepanel.add(orderspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 150, 39));

        couponspanel.setBackground(new java.awt.Color(255, 255, 255));
        couponspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Couponsbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Couponsbutton.setText("Coupons");
        Couponsbutton.setBorder(null);
        couponspanel.add(Couponsbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        couponsicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-coupons-20x20.png")); // NOI18N
        couponspanel.add(couponsicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 30));

        sidepanel.add(couponspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 150, 39));

        mycartpanel.setBackground(new java.awt.Color(255, 255, 255));
        mycartpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Mycartbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Mycartbutton.setForeground(new java.awt.Color(18, 48, 90));
        Mycartbutton.setText("My cart");
        Mycartbutton.setBorder(null);
        mycartpanel.add(Mycartbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        mycarticon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-cart-20x20.png")); // NOI18N
        mycartpanel.add(mycarticon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 30));

        sidepanel.add(mycartpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 150, 39));

        productpanel.setBackground(new java.awt.Color(255, 255, 255));
        productpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        productbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        productbutton.setForeground(new java.awt.Color(18, 48, 90));
        productbutton.setText("Product");
        productbutton.setBorder(null);
        productbutton.addActionListener(this::productbuttonActionPerformed);
        productpanel.add(productbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        producticon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-product-20x20.png")); // NOI18N
        productpanel.add(producticon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 30));

        sidepanel.add(productpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 150, 39));

        dashboardpanel.setBackground(new java.awt.Color(255, 255, 255));
        dashboardpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Dashboardbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Dashboardbutton.setForeground(new java.awt.Color(18, 48, 90));
        Dashboardbutton.setText("Dashboard");
        Dashboardbutton.setBorder(null);
        dashboardpanel.add(Dashboardbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, 120, 39));

        dashboardicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-home-20x20.png")); // NOI18N
        dashboardpanel.add(dashboardicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 20, 30));

        sidepanel.add(dashboardpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 150, 39));

        settingspanel.setBackground(new java.awt.Color(255, 255, 255));
        settingspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Settingsbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Settingsbutton.setForeground(new java.awt.Color(18, 48, 90));
        Settingsbutton.setText("Settings");
        Settingsbutton.setBorder(null);
        Settingsbutton.addActionListener(this::SettingsbuttonActionPerformed);
        settingspanel.add(Settingsbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        settingsicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-settings-20x20.png")); // NOI18N
        settingspanel.add(settingsicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 40));

        sidepanel.add(settingspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 150, 39));

        wishlistpanel.setBackground(new java.awt.Color(255, 255, 255));
        wishlistpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Wishlistbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Wishlistbutton.setText("Wishlist");
        Wishlistbutton.setBorder(null);
        Wishlistbutton.addActionListener(this::WishlistbuttonActionPerformed);
        wishlistpanel.add(Wishlistbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        wishlisticon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-wishlist-20x20.png")); // NOI18N
        wishlistpanel.add(wishlisticon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 30, 40));

        sidepanel.add(wishlistpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 150, 39));

        logoutpanel.setBackground(new java.awt.Color(255, 255, 255));
        logoutpanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 0, 0), 2));
        logoutpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Logoutbutton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Logoutbutton.setForeground(new java.awt.Color(255, 102, 0));
        Logoutbutton.setText("Logout");
        Logoutbutton.setBorder(null);
        logoutpanel.add(Logoutbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 100, 30));

        logouticon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\nav-logout-20x20.png")); // NOI18N
        logoutpanel.add(logouticon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 40, 30));

        sidepanel.add(logoutpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 590, 150, 48));

        getContentPane().add(sidepanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 150, 639));

        centerpanel.setBackground(new java.awt.Color(227, 244, 255));
        centerpanel.setAutoscrolls(true);
        centerpanel.setPreferredSize(new java.awt.Dimension(649, 639));
        centerpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        progresspanel.setBackground(new java.awt.Color(255, 255, 255));
        progresspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setOpaque(true);
        progresspanel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 230, 80));

        jSeparator1.setBackground(new java.awt.Color(22, 119, 248));
        jSeparator1.setForeground(new java.awt.Color(22, 119, 248));
        jSeparator1.setPreferredSize(new java.awt.Dimension(549, 3));
        progresspanel.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(43, 35, -1, -1));
        progresspanel.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 30, -1, -1));
        progresspanel.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 30, -1, -1));
        progresspanel.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(22, 119, 248));
        jLabel1.setText("●");
        progresspanel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 30, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(22, 119, 248));
        jLabel4.setText("●");
        progresspanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(178, 18, -1, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(22, 119, 248));
        jLabel5.setText("●");
        progresspanel.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(376, 18, -1, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(22, 119, 248));
        jLabel7.setText("●");
        progresspanel.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, -1, 40));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(23, 45, 88));
        jLabel9.setText("Delivery Progress");
        progresspanel.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, -1));

        jLabel10.setText("Shipped");
        progresspanel.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 50, -1, -1));

        jLabel12.setForeground(new java.awt.Color(23, 45, 88));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Order Placed");
        progresspanel.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 49, -1, -1));

        jLabel13.setText("Processing");
        progresspanel.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 50, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\ordertracking.png")); // NOI18N
        progresspanel.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 40, 30));

        jLabel14.setText("Delivered");
        progresspanel.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(565, 50, 60, -1));

        centerpanel.add(progresspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 640, 70));

        customerinfopanel.setBackground(new java.awt.Color(255, 255, 255));
        customerinfopanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        customerinformation.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        customerinformation.setText("Customer Information");
        customerinfopanel.add(customerinformation, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, -1, -1));

        name.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        name.setText("Name");
        customerinfopanel.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, -1, -1));

        email.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        email.setText(".......@example.com");
        customerinfopanel.add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 50, -1, -1));

        number.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        number.setText("+977");
        customerinfopanel.add(number, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, -1, -1));

        profileavataricon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\avatar-icon-56x57.png")); // NOI18N
        profileavataricon.setText("jLabel32");
        customerinfopanel.add(profileavataricon, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 50, 50));

        customerinfoicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\customer-user-22x28.png")); // NOI18N
        customerinfopanel.add(customerinfoicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 20, 20));

        phoneicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\customer-phone-15x20.png")); // NOI18N
        customerinfopanel.add(phoneicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 20, 20));

        emailicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\customer-email-17x20.png")); // NOI18N
        customerinfopanel.add(emailicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 20, -1));

        centerpanel.add(customerinfopanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 310, 90));

        addresspanel.setBackground(new java.awt.Color(255, 255, 255));
        addresspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        shippingaddress.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        shippingaddress.setText("Shipping Address");
        addresspanel.add(shippingaddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, -1, -1));

        location.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        location.setText("Location");
        addresspanel.add(location, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, -1));

        kathmandunepal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        kathmandunepal.setText("Kathmandu,Nepal");
        addresspanel.add(kathmandunepal, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        locationicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\shipping-pin-20x26.png")); // NOI18N
        addresspanel.add(locationicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, 30, 40));

        mapicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\shipping-map-184x96.png")); // NOI18N
        addresspanel.add(mapicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 10, 140, 80));

        centerpanel.add(addresspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 250, 320, 90));

        itemspanel.setBackground(new java.awt.Color(255, 255, 255));
        itemspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        productdetail.setBackground(new java.awt.Color(227, 244, 255));
        productdetail.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        product.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        product.setText("Product");
        productdetail.add(product, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, -1, -1));

        quantity.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        quantity.setText("Quantity");
        productdetail.add(quantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, -1, -1));

        unitprice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        unitprice.setText("Unit Price");
        productdetail.add(unitprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, 80, -1));

        totalprice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        totalprice.setText("Total Price");
        productdetail.add(totalprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, -1, -1));

        itemspanel.add(productdetail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, 580, 40));

        productdetail3.setBackground(new java.awt.Color(255, 255, 255));
        productdetail3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 244, 255), 3));
        productdetail3.setForeground(new java.awt.Color(227, 244, 255));
        productdetail3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        productname3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        productname3.setText("Smart Watch");
        productdetail3.add(productname3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, 30));

        productquantity3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        productquantity3.setText("   1");
        productdetail3.add(productquantity3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 30, 30));

        totalprice3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        totalprice3.setText("$249");
        productdetail3.add(totalprice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, -1, 30));

        unitprice3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        unitprice3.setText("$249");
        productdetail3.add(unitprice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, -1, 30));

        itemspanel.add(productdetail3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 210, 510, 60));

        productdetail1.setBackground(new java.awt.Color(255, 255, 255));
        productdetail1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 244, 255), 3));
        productdetail1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        productname1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        productname1.setText("Apple iPhone 15");
        productdetail1.add(productname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 140, 30));

        productquantity1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        productquantity1.setText("   1");
        productdetail1.add(productquantity1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 30, 30));

        totalprice1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        totalprice1.setText("$799");
        productdetail1.add(totalprice1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, -1, 30));

        unitprice1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        unitprice1.setText("$799");
        productdetail1.add(unitprice1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, -1, 30));

        itemspanel.add(productdetail1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 510, 60));

        productdetail2.setBackground(new java.awt.Color(255, 255, 255));
        productdetail2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(227, 244, 255), 3));
        productdetail2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        productname2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        productname2.setText("Wireless Earbuds");
        productdetail2.add(productname2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, 40));

        productquantity2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        productquantity2.setText("1");
        productdetail2.add(productquantity2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, 30, 30));

        totalprice2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        totalprice2.setText("$129");
        productdetail2.add(totalprice2, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, -1, 30));

        unitprice2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        unitprice2.setText("$129");
        productdetail2.add(unitprice2, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, -1, 30));

        itemspanel.add(productdetail2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 150, 510, 60));

        product3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        product3.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 70, 60));

        productimage3.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Documents\\Codex\\2026-12-12\\hey-2\\work\\watch-thumb.jpg")); // NOI18N
        product3.add(productimage3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 50));

        itemspanel.add(product3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 70, 60));

        product1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        product1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 70, 60));

        productimage1.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Documents\\Codex\\2026-12-12\\hey-2\\work\\iphone-thumb.jpg")); // NOI18N
        product1.add(productimage1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 60));

        itemspanel.add(product1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 70, 60));

        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel10.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 70, 60));

        product2.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\Documents\\Codex\\2026-12-12\\hey-2\\work\\earbuds-thumb.jpg")); // NOI18N
        jPanel10.add(product2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 50));

        itemspanel.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 70, 60));

        orderitems.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        orderitems.setText("Order Items");
        itemspanel.add(orderitems, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 120, 30));

        ordercubeicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\order-items-cube-28x29.png")); // NOI18N
        itemspanel.add(ordercubeicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 30, 30));

        centerpanel.add(itemspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 640, 280));

        orderdetailslabel.setFont(new java.awt.Font("Baskerville Old Face", 0, 24)); // NOI18N
        orderdetailslabel.setForeground(new java.awt.Color(0, 51, 102));
        orderdetailslabel.setText("Order Details");
        centerpanel.add(orderdetailslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 150, 30));

        backtoorderhistorybutton.setFont(new java.awt.Font("Baskerville Old Face", 0, 12)); // NOI18N
        backtoorderhistorybutton.setForeground(new java.awt.Color(0, 51, 102));
        backtoorderhistorybutton.setText("Back to Order History");
        backtoorderhistorybutton.addActionListener(this::backtoorderhistorybuttonActionPerformed);
        centerpanel.add(backtoorderhistorybutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 140, 20));

        viewcompletedetailsofyourorderlabel.setForeground(new java.awt.Color(0, 51, 102));
        viewcompletedetailsofyourorderlabel.setText("View complete details of your order");
        centerpanel.add(viewcompletedetailsofyourorderlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 200, -1));

        deliverydatepanel.setBackground(new java.awt.Color(255, 255, 255));
        deliverydatepanel.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(227, 244, 255)));
        deliverydatepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        delivereddatelabel.setText("Delivered on Nov 3,2026");
        deliverydatepanel.add(delivereddatelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 50, 130, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\ghghfddfrd.png")); // NOI18N
        deliverydatepanel.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 120, 40));

        centerpanel.add(deliverydatepanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 80, 160, 80));

        paymentpanel.setBackground(new java.awt.Color(255, 255, 255));
        paymentpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        paymentmethodpanel.setBackground(new java.awt.Color(227, 244, 255));
        paymentmethodpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        paymentmethod.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        paymentmethod.setText("Payment Method");
        paymentmethodpanel.add(paymentmethod, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        esewa.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        esewa.setText("eSewa");
        paymentmethodpanel.add(esewa, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, -1, -1));

        paymenticon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\payment-card-26x28.png")); // NOI18N
        paymentmethodpanel.add(paymenticon, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 30, 20));

        paymentpanel.add(paymentmethodpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 110, 60));

        paymentstatuspanel.setBackground(new java.awt.Color(227, 244, 255));
        paymentstatuspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        paymentstatus.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        paymentstatus.setText("Payment Status");
        paymentstatuspanel.add(paymentstatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        status.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        status.setForeground(new java.awt.Color(51, 153, 0));
        status.setText("     Paid");
        paymentstatuspanel.add(status, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 60, 20));

        paymentpanel.add(paymentstatuspanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 100, 60));

        centerpanel.add(paymentpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 80, 240, 80));

        orderdatepanel.setBackground(new java.awt.Color(255, 255, 255));
        orderdatepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        orderdatelabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        orderdatelabel1.setForeground(new java.awt.Color(0, 51, 102));
        orderdatelabel1.setText("Order #NC-Year-No.");
        orderdatepanel.add(orderdatelabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, -1, -1));

        orderdatelabel2.setText("Order  Date: Nov 1, 2026 . 2:45 PM");
        orderdatepanel.add(orderdatelabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 180, 20));

        jLabel31.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\order-bag-icon-64x64.png")); // NOI18N
        orderdatepanel.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 60, 60));

        centerpanel.add(orderdatepanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 240, 80));

        downloadinvoicepanel.setBackground(new java.awt.Color(227, 244, 255));
        downloadinvoicepanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        downloadinvoicepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        downloadinvoicebutton.setForeground(new java.awt.Color(0, 51, 102));
        downloadinvoicebutton.setText("Download invoice");
        downloadinvoicepanel.add(downloadinvoicebutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 0, 130, 20));

        downloadicon.setBackground(new java.awt.Color(255, 255, 255));
        downloadicon.setForeground(new java.awt.Color(255, 255, 255));
        downloadicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\invoice-download-26x23.png")); // NOI18N
        downloadicon.setOpaque(true);
        downloadinvoicepanel.add(downloadicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 20));

        centerpanel.add(downloadinvoicepanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 40, 170, 20));

        getContentPane().add(centerpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 650, 639));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void searchtextfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchtextfieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchtextfieldActionPerformed

    private void ProfilebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProfilebuttonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ProfilebuttonActionPerformed

    private void productbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productbuttonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_productbuttonActionPerformed

    private void SettingsbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsbuttonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SettingsbuttonActionPerformed

    private void WishlistbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WishlistbuttonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_WishlistbuttonActionPerformed

    private void backtoorderhistorybuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backtoorderhistorybuttonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_backtoorderhistorybuttonActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new OrderDetailsFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Couponsbutton;
    private javax.swing.JButton Dashboardbutton;
    private javax.swing.JButton Logoutbutton;
    private javax.swing.JButton Mycartbutton;
    private javax.swing.JButton Ordersbutton;
    private javax.swing.JButton Profilebutton;
    private javax.swing.JButton Settingsbutton;
    private javax.swing.JButton Wishlistbutton;
    private javax.swing.JPanel addresspanel;
    private javax.swing.JButton backtoorderhistorybutton;
    private javax.swing.JPanel centerpanel;
    private javax.swing.JLabel couponsicon;
    private javax.swing.JPanel couponspanel;
    private javax.swing.JLabel customerinfoicon;
    private javax.swing.JPanel customerinfopanel;
    private javax.swing.JLabel customerinformation;
    private javax.swing.JLabel dashboardicon;
    private javax.swing.JPanel dashboardpanel;
    private javax.swing.JLabel delivereddatelabel;
    private javax.swing.JPanel deliverydatepanel;
    private javax.swing.JLabel downloadicon;
    private javax.swing.JButton downloadinvoicebutton;
    private javax.swing.JPanel downloadinvoicepanel;
    private javax.swing.JLabel email;
    private javax.swing.JLabel emailicon;
    private javax.swing.JLabel esewa;
    private javax.swing.JPanel itemspanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JLabel kathmandunepal;
    private javax.swing.JLabel location;
    private javax.swing.JLabel locationicon;
    private javax.swing.JLabel logolabel;
    private javax.swing.JLabel logouticon;
    private javax.swing.JPanel logoutpanel;
    private javax.swing.JLabel mapicon;
    private javax.swing.JLabel mycarticon;
    private javax.swing.JPanel mycartpanel;
    private javax.swing.JLabel name;
    private javax.swing.JButton notificationbutton;
    private javax.swing.JLabel number;
    private javax.swing.JLabel ordercubeicon;
    private javax.swing.JLabel orderdatelabel1;
    private javax.swing.JLabel orderdatelabel2;
    private javax.swing.JPanel orderdatepanel;
    private javax.swing.JLabel orderdetailslabel;
    private javax.swing.JLabel orderitems;
    private javax.swing.JLabel ordersicon;
    private javax.swing.JPanel orderspanel;
    private javax.swing.JLabel paymenticon;
    private javax.swing.JLabel paymentmethod;
    private javax.swing.JPanel paymentmethodpanel;
    private javax.swing.JPanel paymentpanel;
    private javax.swing.JLabel paymentstatus;
    private javax.swing.JPanel paymentstatuspanel;
    private javax.swing.JLabel phoneicon;
    private javax.swing.JLabel product;
    private javax.swing.JPanel product1;
    private javax.swing.JLabel product2;
    private javax.swing.JPanel product3;
    private javax.swing.JButton productbutton;
    private javax.swing.JPanel productdetail;
    private javax.swing.JPanel productdetail1;
    private javax.swing.JPanel productdetail2;
    private javax.swing.JPanel productdetail3;
    private javax.swing.JLabel producticon;
    private javax.swing.JLabel productimage1;
    private javax.swing.JLabel productimage3;
    private javax.swing.JLabel productname1;
    private javax.swing.JLabel productname2;
    private javax.swing.JLabel productname3;
    private javax.swing.JPanel productpanel;
    private javax.swing.JLabel productquantity1;
    private javax.swing.JLabel productquantity2;
    private javax.swing.JLabel productquantity3;
    private javax.swing.JLabel profileavataricon;
    private javax.swing.JLabel profileicon;
    private javax.swing.JButton profileiconbutton;
    private javax.swing.JPanel profilepanel;
    private javax.swing.JPanel progresspanel;
    private javax.swing.JLabel quantity;
    private javax.swing.JTextField searchtextfield;
    private javax.swing.JLabel settingsicon;
    private javax.swing.JPanel settingspanel;
    private javax.swing.JLabel shippingaddress;
    private javax.swing.JPanel sidepanel;
    private javax.swing.JLabel status;
    private javax.swing.JPanel topsearchpanel;
    private javax.swing.JLabel totalprice;
    private javax.swing.JLabel totalprice1;
    private javax.swing.JLabel totalprice2;
    private javax.swing.JLabel totalprice3;
    private javax.swing.JLabel unitprice;
    private javax.swing.JLabel unitprice1;
    private javax.swing.JLabel unitprice2;
    private javax.swing.JLabel unitprice3;
    private javax.swing.JLabel viewcompletedetailsofyourorderlabel;
    private javax.swing.JLabel wishlisticon;
    private javax.swing.JPanel wishlistpanel;
    // End of variables declaration//GEN-END:variables
}
