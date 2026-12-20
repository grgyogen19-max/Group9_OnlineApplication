/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author rosha
 */
public class UserprofileFrame extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UserprofileFrame.class.getName());

    /**
     * Creates new form UserprofileFrame
     */
        // Paste this block in place of your original constructor.
       // Paste this block in place of your original constructor.
    private final java.util.prefs.Preferences store =
            java.util.prefs.Preferences.userNodeForPackage(UserprofileFrame.class)
                    .node("NexaCartProfileDemo");
    private final java.awt.Color hintColor = new java.awt.Color(74, 98, 131);
    private final java.awt.Color inputColor = new java.awt.Color(18, 48, 90);
    private String photoPath = "";
    private javax.swing.Icon originalAvatar;

    public UserprofileFrame() {
        initComponents();
        setTitle("NexaCart - My Profile");
        setLocationRelativeTo(null);
        setResizable(false);
        originalAvatar = profileiconbutton.getIcon();
        // Reserve space for the existing photo label, which has no initial width.
        userdetailspaanel.remove(jLabel1);
        userdetailspaanel.add(jLabel1,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 19, 48, 58));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        yournamelabel.setToolTipText("Saved profile name");
        installHint(fullnametextfield, "Full Name");
        installHint(emailaddresstextfield, "Email Address");
        installHint(phonenumbertextfield, "Phone Number");
        installHint(jTextField1, "Delivery Address");
        installHint(searchtextfield, "Search for products, brands and more");
        restoreProfile();
        setupProfileButtons();
        setupNepalPhone();
        setupLiveName();
        javax.swing.SwingUtilities.invokeLater(() -> Profilebutton.requestFocusInWindow());
    }

    private void installHint(javax.swing.JTextField field, String hint) {
        field.putClientProperty("profile.hint", hint);
        setValue(field, "");
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override public void focusGained(java.awt.event.FocusEvent e) {
                if (Boolean.TRUE.equals(field.getClientProperty("profile.showingHint"))) {
                    field.setText("");
                    field.setForeground(inputColor);
                    field.putClientProperty("profile.showingHint", false);
                }
            }
            @Override public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().trim().isEmpty()) setValue(field, "");
            }
        });
    }

    private void setValue(javax.swing.JTextField field, String value) {
        boolean empty = value == null || value.isEmpty();
        field.putClientProperty("profile.showingHint", empty);
        field.setForeground(empty ? hintColor : inputColor);
        field.setText(empty ? (String) field.getClientProperty("profile.hint") : value);
    }

    private String value(javax.swing.JTextField field) {
        return Boolean.TRUE.equals(field.getClientProperty("profile.showingHint"))
                ? "" : field.getText().trim();
    }

    private void restoreProfile() {
        setValue(fullnametextfield, store.get("name", ""));
        setValue(emailaddresstextfield, store.get("email", ""));
        setValue(phonenumbertextfield, localPhone(store.get("phone", "")));
        setValue(jTextField1, store.get("address", ""));
        updateName(store.get("name", ""));
        photoPath = store.get("photo", "");
        displayPhoto(photoPath);
    }

    private void updateName(String name) {
        String display = name.isEmpty() ? "Your Name" : name;
        yournamelabel.setText(display);
        yournamelabel.setToolTipText(display);
        yournamelabel.setBounds(61, 29, 250, 25);
    }

    private void warnField(javax.swing.JTextField field, String message) {
        javax.swing.JOptionPane.showMessageDialog(this, message,
                "Invalid information", javax.swing.JOptionPane.WARNING_MESSAGE);
        field.requestFocusInWindow();
    }

    private void saveProfile() {
        String name = value(fullnametextfield);
        String email = value(emailaddresstextfield);
        String phone = value(phonenumbertextfield);
        String address = value(jTextField1);
        if (name.length() > 100 || !name.matches("[\\p{L}][\\p{L}\\p{M} .â€™'-]*")) {
            warnField(fullnametextfield, "Enter a valid full name."); return;
        }
        if (email.length() > 254 || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            warnField(emailaddresstextfield, "Enter a valid email address."); return;
        }
        if (!phone.matches("[0-9]{10}")) {
            warnField(phonenumbertextfield, "Enter exactly 10 digits after +977."); return;
        }
        if (address.length() < 5 || address.length() > 500 || !address.matches(".*\\p{L}.*")) {
            warnField(jTextField1, "Enter a delivery address of 5â€“500 characters."); return;
        }
        if (!supportedArea(address)) {
            warnField(jTextField1, "Location not found in our demo delivery areas.\nEnter a supported city or locality in Nepal."); return;
        }
        if (!verifyEmailForSave(email)) return;
        try {
            store.put("name", name);
            store.put("email", email);
            if (email.equals(verifiedEmail)) store.put("verifiedEmail", email);
            else store.remove("verifiedEmail");
            store.put("phone", "+977" + phone);
            store.put("address", address);
            store.put("photo", photoPath);
            store.flush();
            restoreProfile();
            javax.swing.JOptionPane.showMessageDialog(this, "Profile saved successfully!" + (email.equals(verifiedEmail) ? "" : "\nDemo only: email ownership not verified."));
        } catch (java.util.prefs.BackingStoreException | RuntimeException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not save your profile.",
                    "Save error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean hasChanges() {
        return !value(fullnametextfield).equals(store.get("name", ""))
                || !value(emailaddresstextfield).equals(store.get("email", ""))
                || !value(phonenumbertextfield).equals(localPhone(store.get("phone", "")))
                || !value(jTextField1).equals(store.get("address", ""))
                || !photoPath.equals(store.get("photo", ""));
    }

    private boolean confirmDiscard() {
        return !hasChanges() || javax.swing.JOptionPane.showConfirmDialog(this,
                "Discard unsaved profile changes?", "Unsaved changes",
                javax.swing.JOptionPane.YES_NO_OPTION) == javax.swing.JOptionPane.YES_OPTION;
    }

    private void choosePhoto() {
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Image files", "jpg", "jpeg", "png"));
        if (chooser.showOpenDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.io.File file = chooser.getSelectedFile();
        if (file.length() > 10L * 1024 * 1024) {
            javax.swing.JOptionPane.showMessageDialog(this, "Choose an image under 10 MB."); return;
        }
        if (displayPhoto(file.getAbsolutePath())) {
            photoPath = file.getAbsolutePath();
            javax.swing.JOptionPane.showMessageDialog(this, "Photo selected. Click Save Changes.");
        } else {
            displayPhoto(photoPath);
            javax.swing.JOptionPane.showMessageDialog(this, "Could not read this image.");
        }
    }

    private javax.swing.Icon scaledIcon(java.awt.image.BufferedImage image, int size) {
        double scale = Math.min((double) size / image.getWidth(), (double) size / image.getHeight());
        return new javax.swing.ImageIcon(image.getScaledInstance(
                Math.max(1, (int)(image.getWidth() * scale)),
                Math.max(1, (int)(image.getHeight() * scale)), java.awt.Image.SCALE_SMOOTH));
    }

    private boolean displayPhoto(String path) {
        jLabel1.setIcon(null);
        profileiconbutton.setIcon(originalAvatar);
        if (path == null || path.isEmpty()) return true;
        try {
            java.awt.image.BufferedImage image = javax.imageio.ImageIO.read(new java.io.File(path));
            if (image == null) return false;
            jLabel1.setIcon(scaledIcon(image, 48));
            profileiconbutton.setIcon(scaledIcon(image, 32));
            return true;
        } catch (java.io.IOException | RuntimeException ex) { return false; }
    }

    private String orderText(javax.swing.JLabel... labels) {
        StringBuilder result = new StringBuilder();
        for (javax.swing.JLabel label : labels) result.append(label.getText().trim()).append(" ");
        return result.toString();
    }

    private void filterOrders() {
        String query = value(searchtextfield).toLowerCase(java.util.Locale.ROOT);
        orderpanel.setVisible(orderText(ordername1label, ordernumberlabel1, pricelabel1, statuslabel1).toLowerCase(java.util.Locale.ROOT).contains(query));
        orderpanel2.setVisible(orderText(ordername2label, ordernumberlabel2, pricelabel2, statuslabel2).toLowerCase(java.util.Locale.ROOT).contains(query));
        orderpanel3.setVisible(orderText(ordername3label, ordernumberlabel3, pricelabel3, statuslabel3).toLowerCase(java.util.Locale.ROOT).contains(query));
        recentorderslabel.setText(orderpanel.isVisible() || orderpanel2.isVisible() || orderpanel3.isVisible() ? "Recent orders" : "No matching orders");
        recentorderslabel.setBounds(359, 87, 280, 25);
        jPanelcenter.repaint();
    }

    private void showNotifications() {
        javax.swing.JOptionPane.showMessageDialog(this,
                orderText(ordername1label, statuslabel1) + "\n"
                + orderText(ordername2label, statuslabel2) + "\n"
                + orderText(ordername3label, statuslabel3), "Order updates",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void showAccountMenu() {
        javax.swing.JPopupMenu menu = new javax.swing.JPopupMenu();
        javax.swing.JMenuItem profile = new javax.swing.JMenuItem("My Profile");
        profile.addActionListener(e -> fullnametextfield.requestFocusInWindow());
        javax.swing.JMenuItem photo = new javax.swing.JMenuItem("Change Photo");
        photo.addActionListener(e -> choosePhoto());
        javax.swing.JMenuItem logout = new javax.swing.JMenuItem("Logout");
        logout.addActionListener(e -> logoutProfile());
        menu.add(profile); menu.add(photo); menu.addSeparator(); menu.add(logout);
        menu.show(profileiconbutton, 0, profileiconbutton.getHeight());
    }

    private void logoutProfile() {
        if (javax.swing.JOptionPane.showConfirmDialog(this, "Close this profile session?",
                "Logout", javax.swing.JOptionPane.YES_NO_OPTION) == javax.swing.JOptionPane.YES_OPTION
                && confirmDiscard()) dispose();
    }

    private void pendingPage(String page) {
        javax.swing.JOptionPane.showMessageDialog(this, page + " page is not connected yet.");
    }

    private void setupProfileButtons() {
        changephotobutton.addActionListener(e -> choosePhoto());
        notificationbutton.addActionListener(e -> showNotifications());
        profileiconbutton.addActionListener(e -> showAccountMenu());
        Logoutbutton.addActionListener(e -> logoutProfile());
        Dashboardbutton.addActionListener(e -> showDemoPage("Dashboard", "Welcome to NexaCart", "Browse your profile and recent orders."));
        logolabel.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        logolabel.setToolTipText("Dashboard");
        logolabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { Dashboardbutton.doClick(); }
        });
        Mycartbutton.addActionListener(e -> showDemoPage("My Cart", "Your cart", "No cart data is connected. Recent orders are not cart items."));
        jButton1.addActionListener(e -> Mycartbutton.doClick());
        Couponsbutton.addActionListener(e -> pendingPage("Coupons"));
        Ordersbutton.addActionListener(e -> { setValue(searchtextfield, ""); filterOrders(); showNotifications(); });
        emailaddresstextfield.addActionListener(e -> phonenumbertextfield.requestFocusInWindow());
        phonenumbertextfield.addActionListener(e -> jTextField1.requestFocusInWindow());
        jTextField1.addActionListener(e -> savechangesbutton.doClick());
        javax.swing.JButton[] buttons = {Dashboardbutton, productbutton, Mycartbutton,
            Wishlistbutton, Ordersbutton, Couponsbutton, Profilebutton, Settingsbutton,
            Logoutbutton, savechangesbutton, cancelbutton, changephotobutton,
            notificationbutton, profileiconbutton, jButton1};
        for (javax.swing.JButton button : buttons)
            button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        notificationbutton.setToolTipText("View order updates");
        profileiconbutton.setToolTipText("Account menu");
        jButton1.setToolTipText("My Cart");
        searchtextfield.setToolTipText("Search recent orders and press Enter");
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) {
                if (confirmDiscard()) dispose();
            }
        });
        // Use bundled resources when available; otherwise show readable fallback text.
        loadResource(logolabel, "/image/logo.png", "NexaCart", 170, 55);
        loadResource(notificationbutton, "/image/bell.jpg", "Bell", 28, 28);
        loadResource(jButton1, "/image/shopping_cart.jpg", "Cart", 28, 28);
        loadResource(profileiconbutton, "/image/user.jpg", "Account", 32, 32);
        originalAvatar = profileiconbutton.getIcon();
        displayPhoto(photoPath);
    }

    private void loadResource(javax.swing.JComponent component, String path, String fallback, int w, int h) {
        java.net.URL url = getClass().getResource(path);
        javax.swing.Icon icon = null;
        if (url != null) {
            try {
                java.awt.image.BufferedImage img = javax.imageio.ImageIO.read(url);
                if (img != null) {
                    double scale = Math.min((double) w / img.getWidth(), (double) h / img.getHeight());
                    icon = new javax.swing.ImageIcon(img.getScaledInstance(Math.max(1,(int)(img.getWidth()*scale)), Math.max(1,(int)(img.getHeight()*scale)), java.awt.Image.SCALE_SMOOTH));
                }
            } catch (java.io.IOException ex) { /* Use fallback. */ }
        }
        if (component instanceof javax.swing.JLabel) {
            javax.swing.JLabel label = (javax.swing.JLabel) component;
            if (icon == null && validIcon(label.getIcon())) icon = label.getIcon();
            label.setIcon(icon == null ? drawnIcon(fallback, w, h) : icon); label.setText("");
        } else if (component instanceof javax.swing.AbstractButton) {
            javax.swing.AbstractButton button = (javax.swing.AbstractButton) component;
            if (icon == null && validIcon(button.getIcon())) icon = button.getIcon();
            button.setIcon(icon == null ? drawnIcon(fallback, w, h) : icon); button.setText("");
            button.setMargin(new java.awt.Insets(0,0,0,0));
            button.setContentAreaFilled(false); button.setBorderPainted(false);
        }
    }

    private boolean validIcon(javax.swing.Icon icon) {
        return icon != null && icon.getIconWidth() > 0 && icon.getIconHeight() > 0;
    }

    // Draw built-in icons if the original image files cannot be found.
    private javax.swing.Icon drawnIcon(String type, int w, int h) {
        java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(w,h,java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = image.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(inputColor);
        if (type.equals("NexaCart")) {
            g.translate(5, (h-30)/2); g.setStroke(new java.awt.BasicStroke(2));
            g.drawLine(0,3,6,3); g.drawLine(6,3,11,20); g.drawLine(11,20,27,20);
            g.drawLine(9,7,30,7); g.drawLine(30,7,27,20); g.fillOval(11,23,5,5); g.fillOval(23,23,5,5);
            g.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 21));
            g.drawString("Nexa", 36, 23); int x=36+g.getFontMetrics().stringWidth("Nexa");
            g.setColor(new java.awt.Color(34,181,255)); g.drawString("Cart",x,23);
        } else {
            g.scale(w/32.0,h/32.0); g.setStroke(new java.awt.BasicStroke(2,1,1));
            if (type.equals("Bell")) {
                java.awt.geom.Path2D path=new java.awt.geom.Path2D.Double();
                path.moveTo(6,23);path.lineTo(9,19);path.lineTo(9,12);path.quadTo(9,5,16,5);path.quadTo(23,5,23,12);path.lineTo(23,19);path.lineTo(26,23);path.closePath();g.draw(path);g.drawArc(12,23,8,6,180,180);g.drawLine(16,3,16,5);
            } else if (type.equals("Cart")) {
                g.drawLine(2,5,7,5);g.drawLine(7,5,11,22);g.drawLine(11,22,27,22);g.drawLine(9,9,30,9);g.drawLine(30,9,27,22);g.fillOval(11,25,5,5);g.fillOval(23,25,5,5);
            } else { g.drawOval(3,3,26,26);g.drawOval(12,7,8,8);g.drawArc(8,16,16,13,0,180); }
        }
        g.dispose(); return new javax.swing.ImageIcon(image);
    }

    private String localPhone(String number) {
        return number.startsWith("+977") ? number.substring(4) : number;
    }

    private void setupNepalPhone() {
        javax.swing.JLabel code = new javax.swing.JLabel("+977", javax.swing.SwingConstants.CENTER);
        code.setFont(phonenumbertextfield.getFont()); code.setForeground(inputColor);
        code.setOpaque(true); code.setBackground(new java.awt.Color(227,244,255));
        code.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY));
        userdetailspaanel.remove(phonenumbertextfield);
        userdetailspaanel.add(code,new org.netbeans.lib.awtextra.AbsoluteConstraints(15,261,55,39));
        userdetailspaanel.add(phonenumbertextfield,new org.netbeans.lib.awtextra.AbsoluteConstraints(70,261,220,39));
        phonenumbertextfield.setToolTipText("Enter 10 digits without +977");
        userdetailspaanel.revalidate(); userdetailspaanel.repaint();
    }

    private void setupLiveName() {
        javax.swing.border.Border normal = fullnametextfield.getBorder();
        fullnametextfield.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void check() {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    String n=value(fullnametextfield);
                    boolean bad=!n.isEmpty() && (n.length()>100 || !n.matches("[\\p{L}][\\p{L}\\p{M} .â€™'-]*"));
                    fullnametextfield.setBorder(bad ? javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED,2) : normal);
                    fullnametextfield.setToolTipText(bad ? "Invalid name: numbers are not allowed" : "Enter your full name");
                });
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e){check();}
            public void removeUpdate(javax.swing.event.DocumentEvent e){check();}
            public void changedUpdate(javax.swing.event.DocumentEvent e){check();}
        });
    }

    // Demo coverage list: validates the final locality/city component, not a street or house.
    private boolean supportedArea(String address) {
        String[] parts=address.toLowerCase(java.util.Locale.ROOT).trim().split("\\s*,\\s*");
        int i=parts.length-1;
        if (parts[i].equals("nepal")) i--;
        if (i<0) return false;
        return java.util.Arrays.asList("kathmandu","lalitpur","patan","bhaktapur","pokhara","bharatpur","biratnagar","birgunj","butwal","dharan","hetauda","janakpur","nepalgunj","dhangadhi","thamel","kirtipur","banepa","itahari","damak","boudha","balaju","gongabu").contains(parts[i].trim());
    }

    private void showDemoPage(String title, String heading, String body) {
        javax.swing.JOptionPane.showMessageDialog(this, heading+"\n\n"+body,title,javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private String verifiedEmail = "";
    private long lastOtpRequest = 0;

    private boolean verifyEmailForSave(String email) {
        if (email.equals(verifiedEmail) || email.equals(store.get("verifiedEmail", ""))) {
            verifiedEmail=email; return true;
        }
        String sender=System.getenv("NEXACART_SMTP_EMAIL");
        String password=System.getenv("NEXACART_SMTP_PASSWORD");
        if (sender==null || password==null || sender.isEmpty() || password.isEmpty()) {
            return javax.swing.JOptionPane.showConfirmDialog(this,
                "Email verification is not configured.\nSave an UNVERIFIED local demo profile only?\nThis does not create an account.",
                "Demo mode",javax.swing.JOptionPane.YES_NO_OPTION)==javax.swing.JOptionPane.YES_OPTION;
        }
        if (System.currentTimeMillis()-lastOtpRequest<60000) {
            warnField(emailaddresstextfield,"Wait 60 seconds before requesting another code."); return false;
        }
        lastOtpRequest=System.currentTimeMillis();
        String otp=String.format(java.util.Locale.ROOT,"%06d",new java.security.SecureRandom().nextInt(1000000));
        javax.swing.JDialog progress=new javax.swing.JDialog(this,"Sending verification code",true);
        progress.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        progress.add(new javax.swing.JLabel("   Sending email, please wait...   "));
        progress.setSize(310,100);progress.setLocationRelativeTo(this);
        javax.swing.SwingWorker<Void,Void> worker=new javax.swing.SwingWorker<Void,Void>() {
            protected Void doInBackground() throws Exception { sendOtp(sender,password,email,otp); return null; }
            protected void done(){progress.dispose();}
        };
        worker.execute();progress.setVisible(true);
        try {worker.get();} catch(Exception e) {warnField(emailaddresstextfield,"Verification email could not be sent. Check email and SMTP settings.");return false;}
        long expires=System.currentTimeMillis()+300000;
        for(int i=0;i<3;i++) {
            String entered=javax.swing.JOptionPane.showInputDialog(this,"Enter the six-digit code sent to "+email+" (expires in 5 minutes):");
            if(entered==null) return false;
            if(System.currentTimeMillis()>expires) break;
            if(otp.equals(entered.trim())) {verifiedEmail=email;return true;}
            javax.swing.JOptionPane.showMessageDialog(this,"Incorrect verification code.");
        }
        warnField(emailaddresstextfield,"Email not verified. Profile was not saved.");return false;
    }

    private void sendOtp(String sender,String password,String recipient,String otp) throws java.io.IOException {
        String safe="^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if(!sender.matches(safe)||!recipient.matches(safe)) throw new java.io.IOException("Unsupported email format");
        javax.net.ssl.SSLSocketFactory factory=(javax.net.ssl.SSLSocketFactory)javax.net.ssl.SSLSocketFactory.getDefault();
        try(java.net.Socket raw=new java.net.Socket()) {
            raw.connect(new java.net.InetSocketAddress("smtp.gmail.com",465),10000);raw.setSoTimeout(10000);
            try(javax.net.ssl.SSLSocket socket=(javax.net.ssl.SSLSocket)factory.createSocket(raw,"smtp.gmail.com",465,true)) {
            socket.setSoTimeout(10000);
            javax.net.ssl.SSLParameters params=socket.getSSLParameters();params.setEndpointIdentificationAlgorithm("HTTPS");socket.setSSLParameters(params);socket.startHandshake();
            java.io.BufferedReader in=new java.io.BufferedReader(new java.io.InputStreamReader(socket.getInputStream(),java.nio.charset.StandardCharsets.US_ASCII));
            java.io.BufferedWriter out=new java.io.BufferedWriter(new java.io.OutputStreamWriter(socket.getOutputStream(),java.nio.charset.StandardCharsets.US_ASCII));
            smtpReply(in,220);smtpCommand(in,out,"EHLO nexacart.local",250);smtpCommand(in,out,"AUTH LOGIN",334);
            smtpCommand(in,out,java.util.Base64.getEncoder().encodeToString(sender.getBytes(java.nio.charset.StandardCharsets.UTF_8)),334);
            smtpCommand(in,out,java.util.Base64.getEncoder().encodeToString(password.getBytes(java.nio.charset.StandardCharsets.UTF_8)),235);
            smtpCommand(in,out,"MAIL FROM:<"+sender+">",250);smtpCommand(in,out,"RCPT TO:<"+recipient+">",250);smtpCommand(in,out,"DATA",354);
            out.write("From: "+sender+"\r\nTo: "+recipient+"\r\nSubject: NexaCart verification code\r\n\r\nYour verification code is "+otp+". It expires in 5 minutes.\r\n.\r\n");out.flush();smtpReply(in,250);
            try {smtpCommand(in,out,"QUIT",221);} catch(java.io.IOException ignored){}
            }
        }
    }
    private void smtpCommand(java.io.BufferedReader in,java.io.BufferedWriter out,String command,int expected) throws java.io.IOException {
        out.write(command+"\r\n");out.flush();smtpReply(in,expected);
    }
    private void smtpReply(java.io.BufferedReader in,int expected) throws java.io.IOException {
        String line; do {line=in.readLine();if(line==null||line.length()<4)throw new java.io.IOException("SMTP response invalid");} while(line.charAt(3)=='-');
        if(!line.startsWith(Integer.toString(expected)+" "))throw new java.io.IOException("SMTP request failed");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelcenter = new javax.swing.JPanel();
        userdetailspaanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        yournamelabel = new javax.swing.JLabel();
        changephotobutton = new javax.swing.JButton();
        fullnamelabel = new javax.swing.JLabel();
        fullnametextfield = new javax.swing.JTextField();
        emailaddresslabel = new javax.swing.JLabel();
        emailaddresstextfield = new javax.swing.JTextField();
        phonenumberlabel = new javax.swing.JLabel();
        phonenumbertextfield = new javax.swing.JTextField();
        deliveryaaddresslabel = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        savechangesbutton = new javax.swing.JButton();
        cancelbutton = new javax.swing.JButton();
        myprofilelabel = new javax.swing.JLabel();
        recentorderslabel = new javax.swing.JLabel();
        orderpanel = new javax.swing.JPanel();
        ordername1label = new javax.swing.JLabel();
        ordernumberlabel1 = new javax.swing.JLabel();
        pricelabel1 = new javax.swing.JLabel();
        statuslabel1 = new javax.swing.JLabel();
        orderpanel2 = new javax.swing.JPanel();
        ordername2label = new javax.swing.JLabel();
        ordernumberlabel2 = new javax.swing.JLabel();
        pricelabel2 = new javax.swing.JLabel();
        statuslabel2 = new javax.swing.JLabel();
        orderpanel3 = new javax.swing.JPanel();
        ordername3label = new javax.swing.JLabel();
        ordernumberlabel3 = new javax.swing.JLabel();
        pricelabel3 = new javax.swing.JLabel();
        statuslabel3 = new javax.swing.JLabel();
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
        topsearchpanel = new javax.swing.JPanel();
        logolabel = new javax.swing.JLabel();
        notificationbutton = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        searchtextfield = new javax.swing.JTextField();
        profileiconbutton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelcenter.setBackground(new java.awt.Color(227, 244, 255));
        jPanelcenter.setAutoscrolls(true);
        jPanelcenter.setPreferredSize(new java.awt.Dimension(649, 639));
        jPanelcenter.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userdetailspaanel.setBackground(new java.awt.Color(255, 255, 255));
        userdetailspaanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        userdetailspaanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        userdetailspaanel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 19, -1, 58));

        yournamelabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        yournamelabel.setForeground(new java.awt.Color(18, 48, 90));
        yournamelabel.setText("Your Name");
        userdetailspaanel.add(yournamelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 29, -1, -1));

        changephotobutton.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        changephotobutton.setForeground(new java.awt.Color(11, 111, 214));
        changephotobutton.setText("Change photo");
        changephotobutton.setBorderPainted(false);
        changephotobutton.setContentAreaFilled(false);
        userdetailspaanel.add(changephotobutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 48, -1, -1));

        fullnamelabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        fullnamelabel.setForeground(new java.awt.Color(18, 48, 90));
        fullnamelabel.setText("Full Name");
        userdetailspaanel.add(fullnamelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 97, 76, 29));

        fullnametextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fullnametextfield.setForeground(new java.awt.Color(74, 98, 131));
        fullnametextfield.setText("  Full Name");
        fullnametextfield.setAutoscrolls(false);
        fullnametextfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        fullnametextfield.addActionListener(this::fullnametextfieldActionPerformed);
        userdetailspaanel.add(fullnametextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 126, 275, 39));

        emailaddresslabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        emailaddresslabel.setForeground(new java.awt.Color(18, 48, 90));
        emailaddresslabel.setText("Email Address");
        userdetailspaanel.add(emailaddresslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 165, 100, 29));

        emailaddresstextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        emailaddresstextfield.setForeground(new java.awt.Color(74, 98, 131));
        emailaddresstextfield.setText(" Email Address");
        emailaddresstextfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        userdetailspaanel.add(emailaddresstextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 194, 275, 39));

        phonenumberlabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        phonenumberlabel.setForeground(new java.awt.Color(18, 48, 90));
        phonenumberlabel.setText("Phone Number");
        userdetailspaanel.add(phonenumberlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 232, 110, 29));

        phonenumbertextfield.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        phonenumbertextfield.setForeground(new java.awt.Color(74, 98, 131));
        phonenumbertextfield.setText(" Phone Number");
        phonenumbertextfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        userdetailspaanel.add(phonenumbertextfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 261, 275, 39));

        deliveryaaddresslabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        deliveryaaddresslabel.setForeground(new java.awt.Color(18, 48, 90));
        deliveryaaddresslabel.setText("Delivery Address");
        userdetailspaanel.add(deliveryaaddresslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 300, 120, 29));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(74, 98, 131));
        jTextField1.setText(" Delivery Address");
        jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        userdetailspaanel.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 329, 275, 39));

        savechangesbutton.setBackground(new java.awt.Color(34, 181, 255));
        savechangesbutton.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        savechangesbutton.setForeground(new java.awt.Color(18, 48, 90));
        savechangesbutton.setText("Save Changes");
        savechangesbutton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(34, 181, 255), 1, true));
        savechangesbutton.addActionListener(this::savechangesbuttonActionPerformed);
        userdetailspaanel.add(savechangesbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 380, 99, 39));

        cancelbutton.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        cancelbutton.setForeground(new java.awt.Color(18, 48, 90));
        cancelbutton.setText("Cancel");
        cancelbutton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        cancelbutton.addActionListener(this::cancelbuttonActionPerformed);
        userdetailspaanel.add(cancelbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 380, 69, 39));

        jPanelcenter.add(userdetailspaanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 87, 321, 436));

        myprofilelabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 24)); // NOI18N
        myprofilelabel.setForeground(new java.awt.Color(18, 48, 90));
        myprofilelabel.setText("My Profile");
        jPanelcenter.add(myprofilelabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 39, 150, 39));

        recentorderslabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        recentorderslabel.setForeground(new java.awt.Color(18, 48, 90));
        recentorderslabel.setText("Recent orders");
        jPanelcenter.add(recentorderslabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(359, 87, -1, -1));

        orderpanel.setBackground(new java.awt.Color(255, 255, 255));
        orderpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ordername1label.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        ordername1label.setForeground(new java.awt.Color(18, 48, 90));
        ordername1label.setText("Apple iPhone 15");
        orderpanel.add(ordername1label, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 10, 130, -1));

        ordernumberlabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ordernumberlabel1.setForeground(new java.awt.Color(74, 98, 131));
        ordernumberlabel1.setText("Order#1048");
        orderpanel.add(ordernumberlabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 29, 84, -1));

        pricelabel1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        pricelabel1.setText("$799");
        orderpanel.add(pricelabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 40, 29));

        statuslabel1.setBackground(new java.awt.Color(188, 229, 255));
        statuslabel1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        statuslabel1.setForeground(new java.awt.Color(18, 48, 90));
        statuslabel1.setText("   Delivered");
        statuslabel1.setOpaque(true);
        orderpanel.add(statuslabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, 80, 29));

        jPanelcenter.add(orderpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(351, 116, 290, 58));

        orderpanel2.setBackground(new java.awt.Color(255, 255, 255));
        orderpanel2.setPreferredSize(new java.awt.Dimension(290, 58));
        orderpanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ordername2label.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        ordername2label.setForeground(new java.awt.Color(18, 48, 90));
        ordername2label.setText("Wireless Earbuds");
        orderpanel2.add(ordername2label, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 10, 120, -1));

        ordernumberlabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ordernumberlabel2.setForeground(new java.awt.Color(74, 98, 131));
        ordernumberlabel2.setText("Order#1047");
        orderpanel2.add(ordernumberlabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 29, -1, -1));

        pricelabel2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        pricelabel2.setText("$129");
        orderpanel2.add(pricelabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 40, 29));

        statuslabel2.setBackground(new java.awt.Color(34, 181, 255));
        statuslabel2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        statuslabel2.setForeground(new java.awt.Color(18, 48, 90));
        statuslabel2.setText("    Shipped");
        statuslabel2.setOpaque(true);
        statuslabel2.setPreferredSize(new java.awt.Dimension(35, 15));
        orderpanel2.add(statuslabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, 80, 29));

        jPanelcenter.add(orderpanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(353, 182, -1, -1));

        orderpanel3.setBackground(new java.awt.Color(255, 255, 255));
        orderpanel3.setPreferredSize(new java.awt.Dimension(290, 58));
        orderpanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ordername3label.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        ordername3label.setForeground(new java.awt.Color(18, 48, 90));
        ordername3label.setText("Smart Watch ");
        orderpanel3.add(ordername3label, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 10, -1, -1));

        ordernumberlabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ordernumberlabel3.setForeground(new java.awt.Color(74, 98, 131));
        ordernumberlabel3.setText("Order#1046");
        orderpanel3.add(ordernumberlabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 29, -1, -1));

        pricelabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        pricelabel3.setText("$249");
        orderpanel3.add(pricelabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 10, 40, 39));

        statuslabel3.setBackground(new java.awt.Color(255, 255, 255));
        statuslabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        statuslabel3.setForeground(new java.awt.Color(18, 48, 90));
        statuslabel3.setText("    Pending");
        statuslabel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(74, 98, 131), 1, true));
        statuslabel3.setOpaque(true);
        orderpanel3.add(statuslabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, 80, 29));

        jPanelcenter.add(orderpanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(353, 249, -1, -1));

        getContentPane().add(jPanelcenter, new org.netbeans.lib.awtextra.AbsoluteConstraints(149, 60, 650, 639));

        sidepanel.setBackground(new java.awt.Color(255, 255, 255));
        sidepanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        sidepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        profilepanel.setBackground(new java.awt.Color(204, 204, 204));
        profilepanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Profilebutton.setBackground(new java.awt.Color(204, 204, 204));
        Profilebutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Profilebutton.setText("Profile");
        Profilebutton.setBorder(null);
        Profilebutton.addActionListener(this::ProfilebuttonActionPerformed);
        profilepanel.add(Profilebutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        profileicon.setBackground(new java.awt.Color(204, 204, 204));
        profileicon.setIcon(new javax.swing.ImageIcon("C:\\Users\\rosha\\OneDrive\\Desktop\\customer-user-22x28.png")); // NOI18N
        profileicon.setOpaque(true);
        profilepanel.add(profileicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 30, 30));

        sidepanel.add(profilepanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 150, 39));

        orderspanel.setBackground(new java.awt.Color(255, 255, 255));
        orderspanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Ordersbutton.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Ordersbutton.setText("Orders");
        Ordersbutton.setBorder(null);
        orderspanel.add(Ordersbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 110, 39));

        ordersicon.setBackground(new java.awt.Color(255, 255, 255));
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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void fullnametextfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullnametextfieldActionPerformed
        // TODO aemailaddresstextfield.requestFocusInWindow();
   
    }//GEN-LAST:event_fullnametextfieldActionPerformed

    private void savechangesbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_savechangesbuttonActionPerformed
        saveProfile();

    }//GEN-LAST:event_savechangesbuttonActionPerformed

    private void cancelbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelbuttonActionPerformed
        if (confirmDiscard()) restoreProfile();
    }//GEN-LAST:event_cancelbuttonActionPerformed

    private void ProfilebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProfilebuttonActionPerformed
        fullnametextfield.requestFocusInWindow();
    }//GEN-LAST:event_ProfilebuttonActionPerformed

    private void productbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productbuttonActionPerformed
        pendingPage("Product");
    }//GEN-LAST:event_productbuttonActionPerformed

    private void SettingsbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsbuttonActionPerformed
        pendingPage("Settings");
    }//GEN-LAST:event_SettingsbuttonActionPerformed

    private void WishlistbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WishlistbuttonActionPerformed
        pendingPage("Wishlist");
    }//GEN-LAST:event_WishlistbuttonActionPerformed

    private void searchtextfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchtextfieldActionPerformed
        filterOrders();
    }//GEN-LAST:event_searchtextfieldActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new UserprofileFrame().setVisible(true));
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
    private javax.swing.JButton cancelbutton;
    private javax.swing.JButton changephotobutton;
    private javax.swing.JLabel couponsicon;
    private javax.swing.JPanel couponspanel;
    private javax.swing.JLabel dashboardicon;
    private javax.swing.JPanel dashboardpanel;
    private javax.swing.JLabel deliveryaaddresslabel;
    private javax.swing.JLabel emailaddresslabel;
    private javax.swing.JTextField emailaddresstextfield;
    private javax.swing.JLabel fullnamelabel;
    private javax.swing.JTextField fullnametextfield;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JPanel jPanelcenter;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel logolabel;
    private javax.swing.JLabel logouticon;
    private javax.swing.JPanel logoutpanel;
    private javax.swing.JLabel mycarticon;
    private javax.swing.JPanel mycartpanel;
    private javax.swing.JLabel myprofilelabel;
    private javax.swing.JButton notificationbutton;
    private javax.swing.JLabel ordername1label;
    private javax.swing.JLabel ordername2label;
    private javax.swing.JLabel ordername3label;
    private javax.swing.JLabel ordernumberlabel1;
    private javax.swing.JLabel ordernumberlabel2;
    private javax.swing.JLabel ordernumberlabel3;
    private javax.swing.JPanel orderpanel;
    private javax.swing.JPanel orderpanel2;
    private javax.swing.JPanel orderpanel3;
    private javax.swing.JLabel ordersicon;
    private javax.swing.JPanel orderspanel;
    private javax.swing.JLabel phonenumberlabel;
    private javax.swing.JTextField phonenumbertextfield;
    private javax.swing.JLabel pricelabel1;
    private javax.swing.JLabel pricelabel2;
    private javax.swing.JLabel pricelabel3;
    private javax.swing.JButton productbutton;
    private javax.swing.JLabel producticon;
    private javax.swing.JPanel productpanel;
    private javax.swing.JLabel profileicon;
    private javax.swing.JButton profileiconbutton;
    private javax.swing.JPanel profilepanel;
    private javax.swing.JLabel recentorderslabel;
    private javax.swing.JButton savechangesbutton;
    private javax.swing.JTextField searchtextfield;
    private javax.swing.JLabel settingsicon;
    private javax.swing.JPanel settingspanel;
    private javax.swing.JPanel sidepanel;
    private javax.swing.JLabel statuslabel1;
    private javax.swing.JLabel statuslabel2;
    private javax.swing.JLabel statuslabel3;
    private javax.swing.JPanel topsearchpanel;
    private javax.swing.JPanel userdetailspaanel;
    private javax.swing.JLabel wishlisticon;
    private javax.swing.JPanel wishlistpanel;
    private javax.swing.JLabel yournamelabel;
    // End of variables declaration//GEN-END:variables
}