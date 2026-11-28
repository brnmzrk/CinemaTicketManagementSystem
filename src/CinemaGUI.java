import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.io.File;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.function.IntConsumer;

public class CinemaGUI extends JFrame {
    private boolean dark = true;
    private static final Color ACCENT = new Color(99, 102, 241), DANGER = new Color(239, 68, 68), SUCCESS = new Color(34, 197, 94);
    private static final int ROWS = 8, COLS = 10;
    private Color bg()   { return dark ? new Color(11, 15, 25)    : new Color(248, 250, 252); }
    private Color surf() { return dark ? new Color(19, 26, 42)    : Color.WHITE; }
    private Color line() { return dark ? new Color(38, 49, 73)    : new Color(226, 232, 240); }
    private Color text() { return dark ? new Color(241, 245, 249) : new Color(15, 23, 42); }
    private Color mute() { return dark ? new Color(148, 163, 184) : new Color(100, 116, 139); }
    private Color soft() { return dark ? new Color(34, 42, 74)    : new Color(238, 242, 255); }
    private final String[] movies = {"Interstellar", "Inception", "Oppenheimer", "Dune: Part Two", "Recep İvedik 7"};
    private final String[] genres = {"Sci-Fi · 2h 49m · ★ 8.7", "Thriller · 2h 28m · ★ 8.8", "Drama · 3h 00m · ★ 8.9", "Sci-Fi · 2h 46m · ★ 8.6", "Comedy · 2h 13m · ★ 7.4"};
    private final String[] files  = {"interstellar.jpg", "inception.jpg", "oppenheimer.jpg", "dune.jpg", "recep.jpg"};
    private final String[] urls   = {"https://upload.wikimedia.org/wikipedia/en/b/bc/Interstellar_film_poster.jpg", "https://upload.wikimedia.org/wikipedia/en/2/2e/Inception_%282010%29_theatrical_poster.jpg",
            "https://upload.wikimedia.org/wikipedia/en/4/4a/Oppenheimer_%28film%29.jpg", "https://upload.wikimedia.org/wikipedia/en/5/52/Dune_Part_Two_poster.jpeg", "https://upload.wikimedia.org/wikipedia/tr/5/5f/Recep%C4%B0vedik7.jpg"};
    private final Color[][] pal = {{new Color(15,23,42), new Color(234,179,8)}, {new Color(15,23,42), new Color(14,165,233)},
            {new Color(69,10,10), new Color(249,115,22)}, {new Color(67,20,7), new Color(245,158,11)}, {new Color(20,83,45), new Color(132,204,22)}};
    private final Image[] posters = new Image[5];
    private final String[] showTimes = {"10.00", "13.00", "16.00", "19.00", "22.00"}, halls = {"Hall 1 · IMAX", "Hall 2 · Dolby", "Hall 3 · VIP"};
    private final int[] prices = {220, 180, 300};
    private final CinemaSystem system = new CinemaSystem();
    private int nextId = 500000, movieIdx = 0, showIdx = 3, hallIdx = 0, queueMovieIdx = 0;
    private final boolean[][] selected = new boolean[ROWS][COLS];
    private final Btn[][] seats = new Btn[ROWS][COLS];
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final String[] keys = {"book", "tickets", "queue", "stack"};
    private final Btn[] navBtns = new Btn[4];
    private Btn themeBtn;
    private final JTextField nameField = field(14), searchField = field(14), queueIdField = field(6);
    private final JLabel sumMovie = label("", 15, true, false), sumGenre = label("", 12, false, true);
    private final JLabel sumHall = label("", 13, true, false), sumSession = label("", 13, true, false), sumSeats = label("—", 13, true, false), sumPrice = label("", 13, true, false), sumTotal = label("0 TL", 18, true, false);
    private final JLabel queueHint = label("", 12, false, true), statusLabel = label("Ready.", 13, false, true);
    private Color statusColor;
    private final JLabel statTickets = label("0", 13, true, false), statQueue = label("0", 13, true, false), statStack = label("0", 13, true, false);
    private final JTable[] tables = new JTable[3];
    private DefaultTableModel ticketModel, queueModel, stackModel;
    public CinemaGUI() {
        loadSampleData(); loadPosters();
        setTitle("Cineverse — Ticket & Seat Management"); setSize(1280, 820); setMinimumSize(new Dimension(1120, 740));
        setDefaultCloseOperation(EXIT_ON_CLOSE); setLocationRelativeTo(null);
        JPanel root = new JPanel(new BorderLayout()) { protected void paintComponent(Graphics g) { g.setColor(bg()); g.fillRect(0, 0, getWidth(), getHeight()); } };
        root.add(buildSidebar(), BorderLayout.WEST); content.setOpaque(false);
        content.add(buildBookingView(), keys[0]); content.add(buildTicketsView(), keys[1]);
        content.add(buildQueueView(), keys[2]);   content.add(buildStackView(), keys[3]);
        JPanel main = new JPanel(new BorderLayout()); main.setOpaque(false); statusLabel.setBorder(new EmptyBorder(4, 34, 16, 34));
        main.add(content, BorderLayout.CENTER); main.add(statusLabel, BorderLayout.SOUTH); root.add(main, BorderLayout.CENTER);
        setContentPane(root); applyTheme(); showView(0); refreshAll();
    }
    private void loadPosters() {
        for (int i = 0; i < movies.length; i++) {
            final int idx = i;
            for (String d : new String[]{"posters/", "src/posters/", "../posters/", ""}) {
                File f = new File(d + files[i]); if (f.exists()) { try { posters[i] = ImageIO.read(f); break; } catch (Exception ignored) {} }
            }
            if (posters[i] == null) { Thread t = new Thread(() -> { try { posters[idx] = ImageIO.read(URI.create(urls[idx]).toURL()); repaint(); } catch (Exception ignored) {} }); t.setDaemon(true); t.start(); }
        }
    }
    private JPanel buildSidebar() {
        JPanel side = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) { g.setColor(surf()); g.fillRect(0, 0, getWidth(), getHeight()); g.setColor(line()); g.fillRect(getWidth() - 1, 0, 1, getHeight()); }
        };
        side.setPreferredSize(new Dimension(235, 0)); side.setBorder(new EmptyBorder(26, 18, 22, 18));
        JPanel top = box(left(label("Cineverse", 22, true, false)), vgap(3), left(label("Ticket & Seat Studio", 12, false, true)), vgap(24));
        String[] titles = {"Book a seat", "Tickets  ·  LinkedList", "Waiting  ·  Queue", "Cancelled  ·  Stack"};
        for (int i = 0; i < 4; i++) {
            final int idx = i; (navBtns[i] = new Btn(titles[i], 3, e -> showView(idx))).setMaximumSize(new Dimension(220, 40));
            top.add(left(navBtns[i])); top.add(vgap(6));
        }
        side.add(top, BorderLayout.NORTH); (themeBtn = new Btn("☀  Light mode", 1, e -> toggleTheme())).setMaximumSize(new Dimension(220, 36));
        side.add(box(left(themeBtn), vgap(18), left(label("OVERVIEW", 11, true, true)), vgap(8),
                left(statRow("Active tickets", statTickets)), left(statRow("In queue", statQueue)), left(statRow("Cancelled", statStack))), BorderLayout.SOUTH);
        return side;
    }
    private void toggleTheme() { dark = !dark; themeBtn.setText(dark ? "☀  Light mode" : "🌙  Dark mode"); applyTheme(); repaint(); }
    private void showView(int idx) { for (int i = 0; i < 4; i++) navBtns[i].setSelected(i == idx); cards.show(content, keys[idx]); repaint(); }
    private JPanel buildBookingView() {
        JPanel page = page("Book a seat", "Pick a movie, hall, showtime and select your seats.", null);
        JPanel body = new JPanel(new BorderLayout(20, 12)); body.setOpaque(false);
        body.add(box(chipBar("MOVIE", movies, movieIdx, i -> { movieIdx = i; clearSelection(); refreshBooking(); }), vgap(2),
                chipBar("HALL", halls, hallIdx, i -> { hallIdx = i; clearSelection(); refreshAll(); }), vgap(2),
                chipBar("SESSION", showTimes, showIdx, i -> { showIdx = i; clearSelection(); refreshAll(); })), BorderLayout.NORTH);
        JPanel map = card(new BorderLayout(0, 12), 16, 22, 14, 22);
        map.add(new JComponent() {
            { setPreferredSize(new Dimension(0, 42)); }
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = aa(g); int w = getWidth();
                g2.setPaint(new GradientPaint(0, 6, new Color(99, 102, 241, 70), 0, 38, new Color(99, 102, 241, 0)));
                g2.fill(new QuadCurve2D.Float(50, 26, w / 2f, 2, w - 50, 26));
                g2.setColor(ACCENT); g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.draw(new QuadCurve2D.Float(50, 24, w / 2f, 4, w - 50, 24));
                g2.setColor(mute()); g2.setFont(new Font("SansSerif", Font.BOLD, 10));
                String s = "S C R E E N"; g2.drawString(s, (w - g2.getFontMetrics().stringWidth(s)) / 2, 38); g2.dispose();
            }
        }, BorderLayout.NORTH);
        JPanel grid = new JPanel(new GridBagLayout()); grid.setOpaque(false);
        GridBagConstraints gc = new GridBagConstraints(); gc.insets = new Insets(4, 4, 4, 4);
        for (int c = 0; c < COLS; c++) { gc.gridx = c + 1; gc.gridy = 0; grid.add(label(String.valueOf(c + 1), 11, false, true), gc); }
        for (int r = 0; r < ROWS; r++) {
            gc.gridx = 0; gc.gridy = r + 1; grid.add(label(String.valueOf((char) ('A' + r)), 11, true, true), gc);
            for (int c = 0; c < COLS; c++) {
                final int rr = r, cc = c; gc.gridx = c + 1; grid.add(seats[r][c] = new Btn((char) ('A' + r) + String.valueOf(c + 1), 5, e -> onSeatClicked(rr, cc)), gc);
            }
        }
        map.add(grid, BorderLayout.CENTER);
        JPanel leg = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 0)); leg.setOpaque(false);
        leg.add(legendDot(0, "Available")); leg.add(legendDot(1, "Selected")); leg.add(legendDot(2, "Occupied (click to cancel)"));
        map.add(leg, BorderLayout.SOUTH); body.add(map, BorderLayout.CENTER);
        JPanel sum = card(new BorderLayout(0, 10), 14, 16, 14, 16); sum.setPreferredSize(new Dimension(285, 0));
        sum.add(new JComponent() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = aa(g); g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                int w = getWidth(), h = getHeight(); g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, 16, 16));
                Image img = posters[movieIdx];
                if (img != null && img.getWidth(null) > 0) {
                    int iw = img.getWidth(null), ih = img.getHeight(null), dw = iw * h / ih;
                    g2.drawImage(img, 0, 0, w, h, null); g2.setColor(new Color(0, 0, 0, 140)); g2.fillRect(0, 0, w, h); g2.drawImage(img, (w - dw) / 2, 0, dw, h, null);
                } else {
                    Color[] c = pal[movieIdx]; g2.setPaint(new GradientPaint(0, 0, c[0], w, h, c[1])); g2.fillRect(0, 0, w, h);
                    g2.setColor(Color.WHITE); g2.setFont(new Font("SansSerif", Font.BOLD, 20)); g2.drawString(movies[movieIdx], 16, h - 22);
                }
                g2.setClip(null); g2.setColor(line()); g2.drawRoundRect(0, 0, w - 1, h - 1, 16, 16); g2.dispose();
            }
        }, BorderLayout.CENTER);
        nameField.setMaximumSize(new Dimension(400, 34));
        Btn bookBtn = new Btn("Book tickets", 0, e -> handleBook()); bookBtn.setMaximumSize(new Dimension(400, 38));
        sum.add(box(left(sumMovie), vgap(2), left(sumGenre), vgap(8), left(statRow("Hall", sumHall)), left(statRow("Session", sumSession)),
                left(statRow("Seats", sumSeats)), left(statRow("Price", sumPrice)), left(statRow("Total", sumTotal)), vgap(6),
                left(label("Customer name", 11, true, true)), vgap(4), left(nameField), vgap(8), left(bookBtn)), BorderLayout.SOUTH);
        body.add(sum, BorderLayout.EAST); page.add(body, BorderLayout.CENTER); return page;
    }
    private JPanel buildTicketsView() {
        searchField.addActionListener(e -> handleFind());
        JPanel page = page("Tickets", "Active reservations stored in your custom singly linked list (double-click a row for E-Ticket).",
                row(new Btn("Sort by show time", 1, e -> handleSort()), new Btn("Cancel selected", 2, e -> handleCancelSelected())));
        JPanel body = new JPanel(new BorderLayout(0, 12)); body.setOpaque(false);
        body.add(row(label("Ticket ID:", 12, true, true), searchField, new Btn("Find", 1, e -> handleFind())), BorderLayout.NORTH);
        body.add(wrapTable(tables[0] = makeTable(ticketModel = model("TICKET ID", "CUSTOMER", "MOVIE", "SEAT", "SHOW TIME"))), BorderLayout.CENTER);
        tables[0].addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = tables[0].getSelectedRow();
                if (e.getClickCount() == 2 && r >= 0) showTicketPass(String.valueOf(ticketModel.getValueAt(r, 0)), (String) ticketModel.getValueAt(r, 1),
                        (String) ticketModel.getValueAt(r, 2), (String) ticketModel.getValueAt(r, 3), (String) ticketModel.getValueAt(r, 4), prices[hallIdx] + " TL");
            }
        });
        page.add(body, BorderLayout.CENTER); return page;
    }
    private JPanel buildQueueView() {
        JPanel page = page("Waiting queue", "First-in, first-out (FIFO) waiting line for sold-out sessions.", row(new Btn("Process next customer", 0, e -> handleProcessQueue())));
        JPanel top = box(left(row(label("Customer ID:", 12, true, true), queueIdField, chipBar(null, movies, queueMovieIdx, i -> queueMovieIdx = i), new Btn("Add to queue", 1, e -> handleEnqueue()))), vgap(4), left(queueHint));
        JPanel body = new JPanel(new BorderLayout(0, 12)); body.setOpaque(false); body.add(top, BorderLayout.NORTH);
        body.add(wrapTable(tables[1] = makeTable(queueModel = model("POSITION", "CUSTOMER ID", "MOVIE", "REQUESTED AT"))), BorderLayout.CENTER);
        page.add(body, BorderLayout.CENTER); return page;
    }
    private JPanel buildStackView() {
        JPanel page = page("Cancellations", "Last-in, first-out (LIFO) stack — the most recent cancellation is restored first.", row(new Btn("Undo last cancellation", 0, e -> handleUndo())));
        page.add(wrapTable(tables[2] = makeTable(stackModel = model("POSITION", "TICKET ID", "CUSTOMER", "CANCELLED AT"))), BorderLayout.CENTER); return page;
    }
    private void onSeatClicked(int r, int c) {
        Ticket t = findAt(movies[movieIdx], showTimes[showIdx], seatCode(r, c));
        if (t != null) {
            if (JOptionPane.showConfirmDialog(this, "Seat " + seatCode(r, c) + " belongs to " + t.getCustomerName() + " (#" + t.getTicketID() + ").\nCancel this ticket?",
                    "Occupied seat", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { system.cancelTicket(t.getTicketID()); refreshAll(); notify("Ticket #" + t.getTicketID() + " cancelled and pushed to stack.", true); }
            return;
        }
        selected[r][c] = !selected[r][c]; refreshBooking();
    }
    private void handleBook() {
        String name = nameField.getText().trim(); if (name.isEmpty()) { notify("Enter a customer name first.", false); return; }
        String list = ""; int n = 0, firstId = nextId;
        for (int r = 0; r < ROWS; r++) for (int c = 0; c < COLS; c++) if (selected[r][c]) {
            system.addTicket(new Ticket(name, movies[movieIdx], seatCode(r, c), showTimes[showIdx], nextId++)); list += (n++ == 0 ? "" : ", ") + (char) ('A' + r) + (c + 1);
        }
        if (n == 0) { notify("Select at least one seat.", false); return; }
        String total = (n * prices[hallIdx]) + " TL", hallSeat = halls[hallIdx] + " · " + list;
        clearSelection(); nameField.setText(""); refreshAll(); notify("Booked " + n + " ticket(s) for " + name + " (" + hallSeat + ").", true);
        showTicketPass(n == 1 ? String.valueOf(firstId) : firstId + ".." + (nextId - 1), name, movies[movieIdx], hallSeat, showTimes[showIdx], total);
    }
    private void handleSort() { system.sortTicketsByShowTime(); refreshAll(); notify("Tickets sorted by show time (bubble sort).", true); }
    private void handleCancelSelected() {
        int row = tables[0].getSelectedRow(); if (row < 0) { notify("Select a ticket row first.", false); return; }
        int id = (Integer) ticketModel.getValueAt(row, 0); system.cancelTicket(id); refreshAll(); notify("Ticket #" + id + " cancelled and pushed to stack.", true);
    }
    private void handleFind() {
        int id = parseId(searchField); if (id < 0) return;
        Ticket t = system.getTicketList().findTicket(id); if (t == null) { notify("No ticket with ID " + id + ".", false); return; }
        for (int i = 0; i < ticketModel.getRowCount(); i++) if ((Integer) ticketModel.getValueAt(i, 0) == id) tables[0].setRowSelectionInterval(i, i);
        notify("Found #" + id + " · " + t.getCustomerName() + " · " + t.getMovieName() + " · " + t.getSeatNumber(), true);
    }
    private void handleEnqueue() {
        int id = parseId(queueIdField); if (id < 0) return;
        system.addSeatRequest(new SeatRequest(id, movies[queueMovieIdx])); queueIdField.setText(""); refreshAll(); notify("Customer " + id + " added to waiting queue for " + movies[queueMovieIdx] + ".", true);
    }
    private void handleProcessQueue() {
        SeatRequest next = system.getSeatQueue().peek(); if (next == null) { notify("Waiting queue is empty.", false); return; }
        String show = showTimes[showIdx], seat = firstFree(next.getMovieName(), show); if (seat == null) { notify("No free seat for " + next.getMovieName() + " at " + show + ".", false); return; }
        Ticket t = system.processWaitingCustomer(seat, show, nextId++); refreshAll(); notify("Customer " + next.getCustomerID() + " assigned seat " + t.getSeatNumber() + " (#" + t.getTicketID() + ").", true);
    }
    private void handleUndo() {
        CancellationRecord top = system.getCancellationStack().peek(); if (top == null) { notify("Cancellation stack is empty.", false); return; }
        Ticket t = top.getTicket(); if (t != null && findAt(t.getMovieName(), t.getShowTime(), t.getSeatNumber()) != null) { notify("Seat " + t.getSeatNumber() + " is already taken; cannot restore.", false); return; }
        CancellationRecord rec = system.undoLastCancellation(); refreshAll(); notify("Restored ticket #" + rec.getTicketId() + " (" + rec.getCustomerName() + ").", true);
    }
    private void refreshAll() {
        refreshBooking(); SimpleDateFormat fmt = new SimpleDateFormat("HH:mm:ss"); ticketModel.setRowCount(0);
        for (Ticket t : system.getTicketList().toArray()) ticketModel.addRow(new Object[]{t.getTicketID(), t.getCustomerName(), t.getMovieName(), t.getSeatNumber(), t.getShowTime()});
        queueModel.setRowCount(0); SeatRequest[] reqs = system.getSeatQueue().toArray();
        for (int i = 0; i < reqs.length; i++) queueModel.addRow(new Object[]{i == 0 ? "1 (front)" : String.valueOf(i + 1), reqs[i].getCustomerID(), reqs[i].getMovieName(), fmt.format(new Date(reqs[i].getRequestTime()))});
        stackModel.setRowCount(0); CancellationRecord[] recs = system.getCancellationStack().toArray();
        for (int i = 0; i < recs.length; i++) stackModel.addRow(new Object[]{i == 0 ? "1 (top)" : String.valueOf(i + 1), recs[i].getTicketId(), recs[i].getCustomerName(), fmt.format(new Date(recs[i].getCancellationTime()))});
        statTickets.setText(String.valueOf(system.getTicketList().size())); statQueue.setText(String.valueOf(system.getSeatQueue().size()));
        statStack.setText(String.valueOf(system.getCancellationStack().size()));
        queueHint.setText("Next customer gets the first free seat in " + halls[hallIdx] + " (" + showTimes[showIdx] + ").");
    }
    private void refreshBooking() {
        String s = ""; int n = 0;
        for (int r = 0; r < ROWS; r++) for (int c = 0; c < COLS; c++) {
            Btn b = seats[r][c];
            if (findAt(movies[movieIdx], showTimes[showIdx], seatCode(r, c)) != null) { selected[r][c] = false; b.state = 2; }
            else if (selected[r][c]) { b.state = 1; if (n < 5) s += (n == 0 ? "" : ", ") + (char) ('A' + r) + (c + 1); n++; }
            else b.state = 0;
        }
        if (n > 5) s += " +" + (n - 5);
        sumMovie.setText(movies[movieIdx]); sumGenre.setText(genres[movieIdx]); sumHall.setText(halls[hallIdx]);
        sumSession.setText(showTimes[showIdx]); sumSeats.setText(n == 0 ? "—" : s);
        sumPrice.setText(prices[hallIdx] + " TL"); sumTotal.setText((n * prices[hallIdx]) + " TL"); repaint();
    }
    private Ticket findAt(String m, String sh, String seat) {
        for (Ticket t : system.getTicketList().toArray()) if (t.getMovieName().equals(m) && t.getShowTime().equals(sh) && t.getSeatNumber().equals(seat)) return t;
        return null;
    }
    private String firstFree(String m, String sh) {
        for (int r = 0; r < ROWS; r++) for (int c = 0; c < COLS; c++) if (findAt(m, sh, seatCode(r, c)) == null) return seatCode(r, c);
        return null;
    }
    private void clearSelection() { for (int r = 0; r < ROWS; r++) for (int c = 0; c < COLS; c++) selected[r][c] = false; }
    private String seatCode(int r, int c) { return halls[hallIdx] + " · " + (char) ('A' + r) + (c + 1); }
    private void notify(String msg, boolean ok) { statusColor = ok ? SUCCESS : DANGER; statusLabel.setText(msg); statusLabel.repaint(); }
    private int parseId(JTextField f) { try { return Integer.parseInt(f.getText().trim()); } catch (NumberFormatException e) { notify("Please enter a valid numeric ID.", false); return -1; } }
    private void showTicketPass(String id, String name, String movie, String seat, String show, String total) {
        JPanel pass = new JPanel() {
            { setPreferredSize(new Dimension(320, 360)); setOpaque(false); }
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = aa(g); int w = getWidth(), h = getHeight();
                g2.setColor(surf()); g2.fillRoundRect(0, 0, w - 1, h - 1, 22, 22);
                g2.setColor(ACCENT); g2.fillRoundRect(0, 0, w - 1, 64, 22, 22); g2.fillRect(0, 48, w - 1, 16);
                g2.setColor(Color.WHITE); g2.setFont(new Font("SansSerif", Font.BOLD, 18)); g2.drawString("CINEVERSE  ·  E-TICKET", 22, 36);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11)); g2.drawString("TICKET #" + id, 22, 54);
                String[][] rows = {{"CUSTOMER", name}, {"MOVIE", movie}, {"HALL & SEAT", seat}, {"SHOW TIME", show}, {"TOTAL PAID", total}};
                for (int i = 0, y = 92; i < rows.length; i++, y += 38) {
                    g2.setColor(mute()); g2.setFont(new Font("SansSerif", Font.BOLD, 10)); g2.drawString(rows[i][0], 24, y);
                    g2.setColor(text()); g2.setFont(new Font("SansSerif", Font.BOLD, 14)); g2.drawString(rows[i][1], 24, y + 17);
                }
                g2.setColor(line()); for (int x = 18; x < w - 18; x += 10) g2.fillRect(x, 282, 6, 2);
                g2.setColor(text()); int seed = id.hashCode();
                for (int x = 34, i = 0; x < w - 34; x += 5, i++) g2.fillRect(x, 298, ((seed >> (i % 16)) & 1) == 0 ? 2 : 3, 38);
                g2.setColor(line()); g2.drawRoundRect(0, 0, w - 1, h - 1, 22, 22); g2.dispose();
            }
        };
        JOptionPane.showMessageDialog(this, pass, "Ticket Pass #" + id, JOptionPane.PLAIN_MESSAGE);
    }
    private JPanel page(String title, String sub, JComponent actions) {
        JPanel p = new JPanel(new BorderLayout(0, 14)); p.setOpaque(false); p.setBorder(new EmptyBorder(22, 34, 8, 34));
        JPanel head = new JPanel(new BorderLayout()); head.setOpaque(false);
        head.add(box(left(label(title, 26, true, false)), vgap(3), left(label(sub, 13, false, true))), BorderLayout.WEST);
        if (actions != null) head.add(actions, BorderLayout.EAST);
        p.add(head, BorderLayout.NORTH); return p;
    }
    private JPanel card(LayoutManager l, int top, int left, int bot, int right) {
        JPanel p = new JPanel(l) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = aa(g); g2.setColor(surf()); g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
                g2.setColor(line()); g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18); g2.dispose();
            }
        };
        p.setOpaque(false); p.setBorder(new EmptyBorder(top, left, bot, right)); return p;
    }
    private JPanel chipBar(String title, String[] items, int init, IntConsumer onPick) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 2)); row.setOpaque(false);
        if (title != null) { JLabel l = label(title, 11, true, true); l.setPreferredSize(new Dimension(58, 28)); row.add(l); }
        Btn[] btns = new Btn[items.length];
        for (int i = 0; i < items.length; i++) {
            final int idx = i;
            btns[i] = new Btn(items[i], 4, e -> { for (int j = 0; j < items.length; j++) btns[j].setSelected(j == idx); onPick.accept(idx); });
            btns[i].setSelected(i == init); row.add(btns[i]);
        }
        return row;
    }
    private JPanel statRow(String k, JLabel v) {
        JPanel r = new JPanel(new BorderLayout()); r.setOpaque(false); r.setMaximumSize(new Dimension(400, 22));
        r.add(label(k, 12, false, true), BorderLayout.WEST); r.add(v, BorderLayout.EAST); return r;
    }
    private JComponent legendDot(int state, String text) {
        return row(new JComponent() {
            { setPreferredSize(new Dimension(14, 14)); }
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = aa(g); g2.setColor(state == 1 ? ACCENT : state == 2 ? line() : surf()); g2.fillRoundRect(0, 0, 13, 13, 5, 5);
                g2.setColor(state == 1 ? ACCENT : line()); g2.drawRoundRect(0, 0, 12, 12, 5, 5); g2.dispose();
            }
        }, label(text, 12, false, true));
    }
    private DefaultTableModel model(String... cols) { return new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } }; }
    private JTable makeTable(DefaultTableModel m) {
        JTable t = new JTable(m); t.setRowHeight(40); t.setShowVerticalLines(false); t.setIntercellSpacing(new Dimension(0, 1));
        t.setFont(new Font("SansSerif", Font.PLAIN, 13)); t.setFillsViewportHeight(true);
        t.getTableHeader().setPreferredSize(new Dimension(0, 38)); t.getTableHeader().setReorderingAllowed(false);
        DefaultTableCellRenderer r = new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean f, int row, int col) {
                super.getTableCellRendererComponent(tb, v, sel, f, row, col); boolean hdr = row < 0;
                setBackground(hdr ? surf() : (sel ? soft() : surf())); setForeground(hdr ? mute() : (sel ? ACCENT : text()));
                setFont(new Font("SansSerif", hdr ? Font.BOLD : Font.PLAIN, hdr ? 11 : 13));
                setBorder(hdr ? new CompoundBorder(new MatteBorder(0, 0, 1, 0, line()), new EmptyBorder(0, 16, 0, 16)) : new EmptyBorder(0, 16, 0, 16));
                return this;
            }
        };
        t.setDefaultRenderer(Object.class, r); t.getTableHeader().setDefaultRenderer(r); return t;
    }
    private JPanel wrapTable(JTable t) {
        JPanel c = card(new BorderLayout(), 6, 6, 6, 6); JScrollPane sp = new JScrollPane(t);
        sp.setBorder(BorderFactory.createEmptyBorder()); sp.setViewportBorder(BorderFactory.createEmptyBorder());
        sp.setOpaque(false); sp.getViewport().setOpaque(false); c.add(sp, BorderLayout.CENTER); return c;
    }
    private void applyTheme() {
        for (JTextField f : new JTextField[]{nameField, searchField, queueIdField}) {
            f.setBackground(bg()); f.setForeground(text()); f.setCaretColor(text());
            f.setBorder(new CompoundBorder(new LineBorder(line(), 1, true), new EmptyBorder(6, 10, 6, 10)));
        }
        for (JTable t : tables) if (t != null) { t.setBackground(surf()); t.setGridColor(line()); }
    }
    private JLabel label(String s, int sz, boolean bold, boolean muted) {
        JLabel l = new JLabel(s) { public Color getForeground() { return (this == statusLabel && statusColor != null) ? statusColor : (muted ? mute() : text()); } };
        l.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, sz)); return l;
    }
    private static JTextField field(int cols) { JTextField f = new JTextField(cols); f.setFont(new Font("SansSerif", Font.PLAIN, 13)); return f; }
    private static JPanel box(Component... cs) { JPanel p = new JPanel(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS)); p.setOpaque(false); for (Component c : cs) p.add(c); return p; }
    private static Component vgap(int h) { return Box.createVerticalStrut(h); }
    private static JPanel row(JComponent... cs) { JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); p.setOpaque(false); for (JComponent c : cs) p.add(c); return p; }
    private static <T extends JComponent> T left(T c) { c.setAlignmentX(Component.LEFT_ALIGNMENT); return c; }
    private static Graphics2D aa(Graphics g) { Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); return g2; }
    private class Btn extends JButton {
        final int kind; int state; // 0=primary, 1=ghost, 2=danger, 3=nav, 4=chip, 5=seat
        Btn(String text, int kind, ActionListener al) {
            super(kind == 5 ? "" : text); this.kind = kind; addActionListener(al);
            setUI(new BasicButtonUI()); setOpaque(false); setContentAreaFilled(false); setBorderPainted(false); setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (kind == 5) { setToolTipText("Seat " + text); setPreferredSize(new Dimension(34, 30)); }
            else { setFont(new Font("SansSerif", kind == 4 ? Font.PLAIN : Font.BOLD, 13)); setBorder(new EmptyBorder(kind == 4 ? 6 : 9, kind == 3 ? 14 : 16, kind == 4 ? 6 : 9, 16)); }
        }
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = aa(g); boolean hov = getModel().isRollover(), sel = isSelected();
            int w = getWidth(), h = getHeight(), arc = kind == 4 ? h : 12;
            if (kind == 5) {
                Color fill = state == 1 ? ACCENT : state == 2 ? line() : (hov ? soft() : bg()), brd = state == 1 || hov ? ACCENT : line();
                int[][] pts = {{5, 3, w - 10, h - 11, 7}, {1, 5, 4, h - 11, 4}, {w - 5, 5, 4, h - 11, 4}, {3, h - 9, w - 6, 7, 6}};
                for (int[] p : pts) { g2.setColor(fill); g2.fillRoundRect(p[0], p[1], p[2], p[3], p[4], p[4]); g2.setColor(brd); g2.drawRoundRect(p[0], p[1], p[2], p[3], p[4], p[4]); }
                g2.dispose(); return;
            }
            Color fill = surf(), fg = text(), brd = line();
            if (kind == 0) { fill = hov ? ACCENT.darker() : ACCENT; fg = Color.WHITE; brd = null; }
            else if (kind == 2) { fg = DANGER; brd = DANGER; }
            else if (kind == 3) { fill = sel ? soft() : (hov ? bg() : surf()); fg = sel ? ACCENT : text(); brd = null; }
            else if (kind == 4 && sel) { fill = ACCENT; fg = Color.WHITE; brd = null; }
            else if (hov) fill = bg();
            g2.setColor(fill); g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
            if (brd != null) { g2.setColor(brd); g2.drawRoundRect(0, 0, w - 1, h - 1, arc, arc); }
            if (kind == 3 && sel) { g2.setColor(ACCENT); g2.fillRoundRect(3, 9, 4, h - 18, 4, 4); }
            g2.setColor(fg); g2.setFont(getFont()); FontMetrics fm = g2.getFontMetrics();
            g2.drawString(getText(), kind == 3 ? 16 : (w - fm.stringWidth(getText())) / 2, (h + fm.getAscent() - fm.getDescent()) / 2); g2.dispose();
        }
    }
    private void loadSampleData() {
        Object[][] d = {{"Baran Mızrak","Interstellar","Hall 1 · IMAX · C4","19.00",123321},{"Ahmet Yılmaz","Interstellar","Hall 1 · IMAX · C5","19.00",123322},
                {"Mehmet Kaya","Interstellar","Hall 2 · Dolby · D6","22.00",123323},{"Mustafa Demir","Inception","Hall 1 · IMAX · A2","13.00",123324},
                {"Ali Çelik","Interstellar","Hall 1 · IMAX · E5","19.00",123325},{"Ege Ubay","Interstellar","Hall 1 · IMAX · E6","19.00",123326},{"Kerem Şahin","Interstellar","Hall 1 · IMAX · C7","19.00",123330}};
        for (Object[] x : d) system.addTicket(new Ticket((String)x[0], (String)x[1], (String)x[2], (String)x[3], (Integer)x[4]));
        system.addSeatRequest(new SeatRequest(4001, "Interstellar")); system.addSeatRequest(new SeatRequest(4002, "Inception"));
        system.cancelTicket(123330);
    }
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        SwingUtilities.invokeLater(() -> new CinemaGUI().setVisible(true));
    }
}