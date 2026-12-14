import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;

public class trial extends JFrame {

    Random random = new Random(); // random number generator

    // ================= CHANGE THESE TO YOUR COLLEGE DETAILS =================
    String collegeName = "SRM Institute of Science and Technology";
    String tagline = "Deemed to be University u/s 3 of UGC Act, 1956  |  NAAC A++ Grade  |  NIRF Top 20";
    String departmentName = "School of Computing \u00B7 Department of Networking & Communications";
    String aboutText = "Deemed to be University under section 3 of UGC Act, 1956. One of the top-ranking "
            + "universities in India with over 52,000 students and world-class faculty.";
    String collegeAddress = "Department of Networking & Communications, 8th Floor, Tech Park, Main Campus, "
            + "SRM Nagar, Kattankulathur - 603 203, Chengalpattu District, Tamil Nadu, India.";
    String collegePhone = "+91-44-27417000, 27417777";
    String collegeEmail = "hod.nc@srmist.edu.in";
    String heroImagePath = "college.jpg"; // put a photo with this name in the program folder
    String academicYear = "AY 2026-27 (ODD Semester)";
    int establishedYear = 1998;

    String tickerText = "   Admissions Open 2026-27   \u2022   Odd semester course allotment is published"
            + "   \u2022   Registration open for the Technical Symposium   \u2022   Placement drive on 05 Dec   \u2022   ";

    // ---- Faculty: {name, employee id, designation, subjects} ----
    // The first 7 come from your course allotment sheet. The rest are SAMPLE teachers - replace with real staff.
    String[][] facultyData = {
            {"Dr. Sahadeb Kuila", "102759", "Faculty Member", "Numerical Methods and Analysis"},
            {"Mahendran M", "103689", "Faculty Member", "Data Structures and Algorithms (Theory & Lab)"},
            {"Dr. G. Geetha", "101587", "Faculty Member", "Computer Organization and Architecture"},
            {"Dr. Kayalvizhi R", "102206", "Faculty Member", "Advanced Programming Practice"},
            {"Dr. Kanmani", "600052", "Faculty Member", "Operating Systems (Theory & Lab)"},
            {"Dr. Binu Jerline Harrini S", "103755", "Faculty Member", "Professional Ethics"},
            {"Dr. Nirmala K", "", "Faculty Member", "Department Faculty"},
            {"Dr. Ramesh Kumar", "", "Professor", "Computer Networks"},
            {"Dr. Meena Iyer", "", "Professor", "Cyber Security"},
            {"Dr. Suresh Babu", "", "Associate Professor", "Database Management Systems"},
            {"Dr. Farhana Begum", "", "Associate Professor", "Artificial Intelligence and Machine Learning"},
            {"Prof. Rajesh Menon", "", "Assistant Professor", "Cloud Computing"},
            {"Prof. Anitha S", "", "Assistant Professor", "Software Engineering"},
            {"Prof. Lakshmi Narayanan", "", "Assistant Professor", "Digital Signal Processing"}
    };

    // ---- Course allotment (from your sheet): {code, title, credit, regn type, category, course type, faculty, slot, room} ----
    String[][] allotment = {
            {"21MAB206T", "Numerical Methods and Analysis", "4", "Regular", "Basic Science", "Theory",
                    "Dr. Sahadeb Kuila (102759)", "A", "TP 504"},
            {"21CSC201J", "Data Structures and Algorithms", "4", "Regular", "Professional Core", "Lab Based Theory",
                    "Mahendran M (103689)", "B", "TP 504"},
            {"21CSS201T", "Computer Organization and Architecture", "4", "Regular", "Engineering Science", "Theory",
                    "Dr. G. Geetha (101587)", "C", "TP 504"},
            {"21CSC203P", "Advanced Programming Practice", "4", "Regular", "Professional Core", "Project Based Theory",
                    "Dr. Kayalvizhi R (102206)", "D", "TP 504"},
            {"21CSC202J", "Operating Systems", "4", "Regular", "Professional Core", "Lab Based Theory",
                    "Dr. Kanmani (600052)", "F", "TP 504"},
            {"21LEM202T", "UHV-II: Universal Human Values - Understanding Harmony and Ethical Human Conduct", "3",
                    "Regular", "Mandatory", "Theory", "To be Allotted", "-", "-"},
            {"21LEM201T", "Professional Ethics", "0", "Regular", "Mandatory", "Theory",
                    "Dr. Binu Jerline Harrini S (103755)", "P22-", "Online"},
            {"21CSC201J", "Data Structures and Algorithms (Lab)", "4", "Regular", "Professional Core", "Lab Based Theory",
                    "Mahendran M (103689)", "P37-P38-", "TP310 Integrative Programming Lab"},
            {"21CSC202J", "Operating Systems (Lab)", "4", "Regular", "Professional Core", "Lab Based Theory",
                    "Dr. Kanmani (600052)", "P17-P18-", "TP311 Embedded Programming Lab"}
    };

    // ---- Degree programs: {name, level, duration, eligibility} ----
    String btechEligibility = "10+2 with Physics, Chemistry and Mathematics";
    String mtechEligibility = "B.E. / B.Tech in a relevant branch with a valid GATE or entrance score";
    String[][] courses = {
            {"B.Tech Computer Science & Engineering", "UG", "4 Years", btechEligibility},
            {"B.Tech Information Technology", "UG", "4 Years", btechEligibility},
            {"B.Tech Electronics & Communication Engineering", "UG", "4 Years", btechEligibility},
            {"B.Tech Electrical & Electronics Engineering", "UG", "4 Years", btechEligibility},
            {"B.Tech Mechanical Engineering", "UG", "4 Years", btechEligibility},
            {"B.Tech Civil Engineering", "UG", "4 Years", btechEligibility},
            {"M.Tech Computer Science & Engineering", "PG", "2 Years", mtechEligibility},
            {"M.Tech Communication Systems", "PG", "2 Years", mtechEligibility},
            {"MCA (Master of Computer Applications)", "PG", "2 Years",
                    "Bachelor's degree with Mathematics at 10+2 or graduation level"},
            {"MBA (Master of Business Administration)", "PG", "2 Years",
                    "Bachelor's degree in any discipline with a valid entrance score"},
            {"Ph.D. in Engineering & Technology", "Doctoral", "3 - 5 Years",
                    "Master's degree in a relevant discipline, entrance test and interview"}
    };

    // ---- Notices: {date, text} (sample - replace) ----
    String[][] notices = {
            {"02 Nov 2026", "Odd semester course allotment for AY 2026-27 is published. Check your slot and room."},
            {"05 Nov 2026", "Mid-semester examination timetable will be displayed on the notice board."},
            {"10 Nov 2026", "Last date to submit publication and patent details for the annual research report."},
            {"18 Nov 2026", "Registration is open for the National Level Technical Symposium."},
            {"25 Nov 2026", "Faculty meeting on curriculum review and academic audit."},
            {"01 Dec 2026", "Placement training sessions start for final-year students."}
    };

    // ---- Events: {date, title, venue} (sample - replace) ----
    String[][] events = {
            {"15 Nov 2026", "National Level Technical Symposium", "Main Auditorium"},
            {"22 Nov 2026", "Workshop on Cloud Computing and DevOps", "Computer Lab 2"},
            {"05 Dec 2026", "Campus Placement Drive", "Placement Cell"},
            {"12 Dec 2026", "Guest Lecture on Cyber Security", "Seminar Hall"},
            {"20 Jan 2027", "Annual Sports Meet", "College Ground"},
            {"10 Feb 2027", "Research Day and Paper Presentation", "Conference Hall"}
    };

    String[][] milestones = {
            {"NBA & NAAC Accredited", "Over " + (5 + random.nextInt(10))
                    + " programs accredited under national quality standards."},
            {"Industry Certified", "Over " + (500 + random.nextInt(1500))
                    + " students certified in networking and cloud every year."},
            {"High Research Output", (1000 + random.nextInt(2000))
                    + " indexed papers with an average H-index of " + (20 + random.nextInt(30)) + "."}
    };

    String[] rankings = {
            "NAAC A++ Grade with 3.55 CGPA",
            "MHRD / UGC Category I University",
            "NIRF Top 20 Indian Universities",
            "ABET Engineering Accreditation (USA)"
    };
    // ========================================================================

    String contactInfo = "Phone: " + collegePhone + "   |   Email: " + collegeEmail
            + "   |   Visitors today: " + (1000 + random.nextInt(9000));

    String[] categories = {
            "Journal", "Conference", "Patent", "Consultancy", "Award", "Achievement", "Faculty"
    };

    // sample titles for the random generator (same order as "categories")
    String[][] sampleTitles = {
            {"Deep Learning for Medical Image Analysis", "Energy Efficient Routing in Wireless Sensor Networks",
                    "Blockchain Based Secure Data Sharing"},
            {"IoT Based Smart Campus Monitoring", "5G Network Slicing and Optimization",
                    "Cyber Security Threat Detection using AI"},
            {"Smart Irrigation Control System", "Wearable Device for Health Monitoring",
                    "Face Recognition Based Attendance System"},
            {"Network Security Audit for Local Industry", "Wi-Fi Infrastructure Design for a Hospital",
                    "Embedded System Design for a Manufacturing Unit"},
            {"Best Researcher Award", "Best Teacher Award", "Young Innovator Award"},
            {"Mentored Winning Team at Smart India Hackathon", "Invited Keynote Speaker at International Conference",
                    "Top Reviewer Recognition in IEEE Journals"},
            {"Faculty Development Program on AI", "Guest Lecture on Cyber Security",
                    "Research Grant Sanctioned by DST"}
    };

    // form fields
    JTextField titleField = new JTextField(12);
    JTextField personField = new JTextField(12);
    JTextField yearField = new JTextField(5);
    JComboBox<String> categoryBox = new JComboBox<>(categories);
    JTextField enquiryName = new JTextField(18);
    JTextField enquiryEmail = new JTextField(18);
    JTextArea enquiryMsg = new JTextArea(4, 18);

    // Department Vital Statistics: value = base + rand(range)
    String[] statNames = {"Established", "Faculty & Staff", "Students Enrolled", "Publications",
            "Funded Projects", "Patents Filed & Granted", "Ph.D Awarded"};
    String[] statDesc = {"Year of Foundation", "Professors & Labs", "UG, PG & Ph.D", "Scopus & SCI Indexed",
            "DST, DRDO, ISRO", "IPR & Inventions", "Doctoral Scholars"};
    int[] statBase = {0, 100, 2000, 500, 5, 50, 20};
    int[] statRange = {0, 200, 3000, 2000, 50, 200, 100};
    boolean[] statPlus = {false, true, false, true, false, false, true};
    JLabel[] statValueLabels = new JLabel[statNames.length];
    JLabel[] statFormulaLabels = new JLabel[statNames.length];

    JLabel[] countLabels = new JLabel[categories.length];
    JButton[] chipButtons;
    CardGrid researchGrid;
    JLabel tickerLabel = new JLabel(" ");
    int tickerPos = 0;

    // menu
    String[] navLabels = {"Home", "Notices", "Faculty", "Courses", "Allotment", "Research", "Events", "Contact"};
    JButton[] navButtons = new JButton[navLabels.length];
    JComponent[] navTargets = new JComponent[navLabels.length];

    ArrayList<String[]> records = new ArrayList<>();
    File dataFile = new File("simple_college_records.txt");
    File enquiryFile = new File("enquiries.txt");
    JScrollPane pageScroll;
    JPanel researchPanel; // shown only on the Research tab
    JPanel formPanel;     // add-record form, shown only on the Research tab

    // Colors
    Color navy = new Color(18, 38, 92);
    Color darkNavy = new Color(10, 24, 62);
    Color gold = new Color(245, 178, 30);
    Color background = new Color(244, 246, 251);
    Color lightBlue = new Color(226, 234, 248);
    Color softText = new Color(200, 210, 235);
    Color grayText = new Color(110, 118, 140);

    public trial() {
        setTitle(collegeName);
        setSize(1180, 800);
        setMinimumSize(new Dimension(980, 640));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // header + menu stay fixed at the top, the rest of the page scrolls
        add(createTopArea(), BorderLayout.NORTH);

        pageScroll = new JScrollPane(createPage());
        pageScroll.setBorder(null);
        pageScroll.getVerticalScrollBar().setUnitIncrement(16);
        add(pageScroll, BorderLayout.CENTER);

        loadRecords();
        if (records.size() < 20) {
            generateRandomRecords(60); // fill the site with sample records
        }
        setActiveNav(0);
        startTicker();
        setVisible(true);
    }

    // =====================================================================
    //  small helper classes
    // =====================================================================

    // page that follows the window width
    class PagePanel extends JPanel implements Scrollable {
        public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
        public int getScrollableUnitIncrement(Rectangle r, int o, int d) { return 20; }
        public int getScrollableBlockIncrement(Rectangle r, int o, int d) { return 100; }
        public boolean getScrollableTracksViewportWidth() { return true; }
        public boolean getScrollableTracksViewportHeight() { return false; }
    }

    // round avatar with initials (used for faculty)
    class Avatar extends JPanel {
        String text;

        Avatar(String text) {
            this.text = text;
            setOpaque(false);
            setPreferredSize(new Dimension(56, 56));
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(navy);
            g2.fillOval(0, 0, 55, 55);
            g2.setColor(gold);
            g2.setFont(new Font("SansSerif", Font.BOLD, 18));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, (56 - fm.stringWidth(text)) / 2, (56 + fm.getAscent()) / 2 - 3);
        }
    }

    // hero picture banner
    class HeroPanel extends JPanel {
        Image image;

        HeroPanel() {
            ImageIcon icon = new ImageIcon(heroImagePath);
            if (new File(heroImagePath).exists() && icon.getIconWidth() > 0) {
                image = icon.getImage();
            }
            setPreferredSize(new Dimension(100, 200));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            if (image != null) {
                int iw = image.getWidth(null);
                int ih = image.getHeight(null);
                double scale = Math.max((double) w / iw, (double) h / ih);
                int dw = (int) (iw * scale);
                int dh = (int) (ih * scale);
                g2.drawImage(image, (w - dw) / 2, (h - dh) / 2, dw, dh, null);
            } else {
                g2.setPaint(new GradientPaint(0, 0, navy, w, h, new Color(70, 120, 210)));
                g2.fillRect(0, 0, w, h);
            }

            g2.setColor(new Color(0, 0, 0, 110));
            g2.fillRect(0, 0, w, h);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Serif", Font.BOLD, 32));
            g2.drawString("Welcome to " + collegeName, 30, h / 2 - 8);

            g2.setColor(gold);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
            g2.drawString("Faculty, courses, research and achievements - all in one place.", 30, h / 2 + 24);

            if (image == null) {
                g2.setColor(new Color(255, 255, 255, 150));
                g2.setFont(new Font("SansSerif", Font.ITALIC, 12));
                g2.drawString("Tip: put a photo named \"" + heroImagePath
                        + "\" in the program folder to show it here.", 30, h - 14);
            }
        }
    }

    // a grid of cards with its own search box (used in every section)
    class CardGrid extends JPanel {
        int columns;
        JTextField searchBox = new JTextField(16);
        JLabel countLabel = new JLabel(" ");
        JPanel holder = new JPanel(new BorderLayout());
        ArrayList<JPanel> cards = new ArrayList<>();
        ArrayList<String> keys = new ArrayList<>();
        ArrayList<String> tags = new ArrayList<>();
        String activeTag = null;

        CardGrid(int columns) {
            super(new BorderLayout(0, 12));
            this.columns = columns;
            setOpaque(false);
            holder.setOpaque(false);

            JLabel searchLabel = new JLabel("Search:");
            searchLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
            searchLabel.setForeground(navy);

            JButton clear = new JButton("Clear");
            styleButton(clear, lightBlue, navy);
            clear.addActionListener(e -> searchBox.setText(""));

            countLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
            countLabel.setForeground(grayText);

            JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
            bar.setOpaque(false);
            bar.add(searchLabel);
            bar.add(searchBox);
            bar.add(clear);
            bar.add(countLabel);

            add(bar, BorderLayout.NORTH);
            add(holder, BorderLayout.CENTER);

            // filter while typing
            searchBox.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) { refresh(); }
                public void removeUpdate(DocumentEvent e) { refresh(); }
                public void changedUpdate(DocumentEvent e) { refresh(); }
            });
        }

        void clearCards() {
            cards.clear();
            keys.clear();
            tags.clear();
        }

        void addCard(JPanel card, String searchText, String tag) {
            cards.add(card);
            keys.add(searchText.toLowerCase());
            tags.add(tag);
        }

        void setTag(String tag) {
            activeTag = tag;
            refresh();
        }

        void refresh() {
            String text = searchBox.getText().trim().toLowerCase();
            JPanel grid = new JPanel(new GridLayout(0, columns, 16, 16));
            grid.setOpaque(false);
            int shown = 0;
            for (int i = 0; i < cards.size(); i++) {
                if (activeTag != null && !activeTag.equals(tags.get(i))) {
                    continue;
                }
                if (!text.isEmpty() && !keys.get(i).contains(text)) {
                    continue;
                }
                grid.add(cards.get(i));
                shown++;
            }

            holder.removeAll();
            if (shown == 0) {
                JLabel none = new JLabel("No results found.");
                none.setFont(new Font("SansSerif", Font.PLAIN, 15));
                none.setForeground(grayText);
                none.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
                holder.add(none, BorderLayout.NORTH);
            } else {
                int n = shown;
                while (n % columns != 0) { // empty fillers keep all cards the same width
                    JPanel filler = new JPanel();
                    filler.setOpaque(false);
                    grid.add(filler);
                    n++;
                }
                holder.add(grid, BorderLayout.NORTH);
            }
            countLabel.setText("Showing " + shown + " of " + cards.size());
            holder.revalidate();
            holder.repaint();
        }
    }

    // =====================================================================
    //  TOP: info bar, logo + name, menu, news ticker
    // =====================================================================
    JPanel createTopArea() {
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JPanel infoBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 4));
        infoBar.setBackground(darkNavy);

        JLabel info = new JLabel(contactInfo);
        info.setForeground(softText);
        info.setFont(new Font("SansSerif", Font.PLAIN, 12));
        infoBar.add(info);

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 12));
        header.setBackground(navy);

        // SRM IMAGE LOGO
        ImageIcon logoIcon = new ImageIcon("srm_logo.png");

        JLabel logo;

        if (logoIcon.getIconWidth() > 0) {
            Image logoImage = logoIcon.getImage().getScaledInstance(
                    70, 70, Image.SCALE_SMOOTH);

            logo = new JLabel(new ImageIcon(logoImage));
        } else {
            // Fallback if logo image is not found
            logo = new JLabel("SRM", SwingConstants.CENTER);
            logo.setOpaque(true);
            logo.setBackground(gold);
            logo.setForeground(navy);
            logo.setFont(new Font("Serif", Font.BOLD, 26));
        }

        logo.setPreferredSize(new Dimension(70, 70));

        JPanel nameBox = new JPanel(new GridLayout(2, 1));
        nameBox.setOpaque(false);

        JLabel name = new JLabel(collegeName);
        name.setFont(new Font("Serif", Font.BOLD, 28));
        name.setForeground(Color.WHITE);

        JLabel tag = new JLabel(tagline);
        tag.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tag.setForeground(gold);

        nameBox.add(name);
        nameBox.add(tag);

        header.add(logo);
        header.add(nameBox);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        nav.setBackground(new Color(30, 58, 130));

        for (int i = 0; i < navLabels.length; i++) {
            final int index = i;

            navButtons[i] = new JButton(navLabels[i]);
            navButtons[i].setFont(new Font("SansSerif", Font.BOLD, 14));
            navButtons[i].setForeground(Color.WHITE);
            navButtons[i].setBackground(new Color(30, 58, 130));
            navButtons[i].setOpaque(true);
            navButtons[i].setBorderPainted(false);
            navButtons[i].setFocusPainted(false);
            navButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            navButtons[i].setPreferredSize(new Dimension(105, 42));
            navButtons[i].addActionListener(e -> goTo(index));

            nav.add(navButtons[i]);
        }


        // Moving news bar
        JLabel newsTag = new JLabel("NEWS");
        newsTag.setFont(new Font("SansSerif", Font.BOLD, 13));
        newsTag.setForeground(Color.WHITE);
        newsTag.setOpaque(true);
        newsTag.setBackground(navy);
        newsTag.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));

        tickerLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        tickerLabel.setForeground(navy);

        JPanel tickerBar = new JPanel(new BorderLayout(10, 0));
        tickerBar.setBackground(gold);
        tickerBar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 12));
        tickerBar.add(newsTag, BorderLayout.WEST);
        tickerBar.add(tickerLabel, BorderLayout.CENTER);

        top.add(infoBar);
        top.add(header);
        top.add(nav);
        top.add(tickerBar);

        return top;
    }

    void startTicker() {
        Timer timer = new Timer(120, e -> {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 100; i++) {
                sb.append(tickerText.charAt((tickerPos + i) % tickerText.length()));
            }
            tickerLabel.setText(sb.toString());
            tickerPos = (tickerPos + 1) % tickerText.length();
        });
        timer.start();
    }

    // menu click: highlight + show/hide research + scroll to that section
    void goTo(int index) {
        setActiveNav(index);

        // Research & Achievements (and its add-record form) appear only on the Research tab
        boolean onResearch = (index == 5);
        researchPanel.setVisible(onResearch);
        formPanel.setVisible(false); // the old file-based form is no longer used
        pageScroll.getViewport().getView().revalidate();
        pageScroll.getViewport().getView().validate(); // re-layout so getY() is correct

        JComponent target = navTargets[index];
        int y = (target == null) ? 0 : target.getY();
        int max = Math.max(0, pageScroll.getViewport().getView().getHeight()
                - pageScroll.getViewport().getHeight());
        pageScroll.getViewport().setViewPosition(new Point(0, Math.min(y, max)));
    }

    void setActiveNav(int index) {
        for (int i = 0; i < navButtons.length; i++) {
            if (i == index) {
                navButtons[i].setBackground(gold);
                navButtons[i].setForeground(navy);
            } else {
                navButtons[i].setBackground(new Color(30, 58, 130));
                navButtons[i].setForeground(Color.WHITE);
            }
        }
    }

    // =====================================================================
    //  THE WHOLE SCROLLING PAGE
    // =====================================================================
    JPanel createPage() {
        PagePanel page = new PagePanel();
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBackground(darkNavy); // empty space under the footer blends in

        JPanel hero = new HeroPanel();
        JPanel notices = createNoticesSection();
        JPanel faculty = createFacultySection();
        JPanel coursesSec = createCoursesSection();
        JPanel allot = createAllotmentSection();
        JPanel research = createResearchSection();
        JPanel eventsSec = createEventsSection();
        JPanel contact = createContactSection();

        // same order as navLabels
        navTargets[0] = hero;
        navTargets[1] = notices;
        navTargets[2] = faculty;
        navTargets[3] = coursesSec;
        navTargets[4] = allot;
        navTargets[5] = research;
        navTargets[6] = eventsSec;
        navTargets[7] = contact;

        researchPanel = research;
        formPanel = new JPanel(); // old add-record form is replaced by the JDBC Research Portal
        researchPanel.setVisible(false); // hidden on Home (and every tab except Research)
        formPanel.setVisible(false);

        addToPage(page, hero);
        addToPage(page, createStatsSection());
        addToPage(page, notices);
        addToPage(page, faculty);
        addToPage(page, coursesSec);
        addToPage(page, allot);
        addToPage(page, research);
        addToPage(page, eventsSec);
        addToPage(page, createMilestonesSection());
        addToPage(page, contact);
        addToPage(page, createFooter());
        return page;
    }

    void addToPage(JPanel page, JComponent c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        page.add(c);
    }

    // white box section with a title
    JPanel section(String title, JComponent body) {
        JPanel box = new JPanel(new BorderLayout(0, 12));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 222, 238)),
                BorderFactory.createEmptyBorder(18, 22, 20, 22)));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        heading.setForeground(navy);
        box.add(heading, BorderLayout.NORTH);
        box.add(body, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(background);
        wrapper.setBorder(BorderFactory.createEmptyBorder(8, 24, 8, 24));
        wrapper.add(box, BorderLayout.CENTER);
        return wrapper;
    }

    // a normal bordered card with a gold stripe on the left
    JPanel newCard() {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(new Color(250, 251, 254));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 222, 238)),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 4, 0, 0, gold),
                        BorderFactory.createEmptyBorder(12, 12, 12, 14))));
        return card;
    }

    JLabel badge(String text, Color bg, Color fg) {
        JLabel l = new JLabel(text);
        l.setOpaque(true);
        l.setBackground(bg);
        l.setForeground(fg);
        l.setFont(new Font("SansSerif", Font.BOLD, 12));
        l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        return l;
    }

    JPanel leftBox(JComponent c) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setOpaque(false);
        p.add(c);
        return p;
    }

    // =====================================================================
    //  DEPARTMENT VITAL STATISTICS (random numbers)
    // =====================================================================
    JPanel createStatsSection() {
        Color teal = new Color(2, 104, 130);
        Color tealCard = new Color(1, 90, 114);

        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(teal);
        panel.setBorder(BorderFactory.createEmptyBorder(22, 24, 26, 24));

        JLabel title = new JLabel("\u2726  DEPARTMENT VITAL STATISTICS");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JLabel note = new JLabel("Randomized via Java logic (Established: " + establishedYear + " fixed)");
        note.setFont(new Font("SansSerif", Font.PLAIN, 13));
        note.setForeground(new Color(215, 235, 240));

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);
        titleBox.add(title);
        titleBox.add(note);

        JButton reroll = new JButton("Re-roll Random Values");
        reroll.setFont(new Font("Monospaced", Font.BOLD, 13));
        styleButton(reroll, new Color(70, 140, 160), Color.WHITE);
        reroll.setPreferredSize(new Dimension(220, 38));
        reroll.addActionListener(e -> rollStats());

        JPanel buttonBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 4));
        buttonBox.setOpaque(false);
        buttonBox.add(reroll);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(60, 140, 160)),
                BorderFactory.createEmptyBorder(0, 0, 14, 0)));
        header.add(titleBox, BorderLayout.WEST);
        header.add(buttonBox, BorderLayout.EAST);

        JPanel grid = new JPanel(new GridLayout(1, statNames.length, 12, 0));
        grid.setOpaque(false);
        for (int i = 0; i < statNames.length; i++) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(tealCard);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(20, 125, 150)),
                    BorderFactory.createEmptyBorder(16, 6, 14, 6)));

            statValueLabels[i] = new JLabel("0", SwingConstants.CENTER);
            statValueLabels[i].setFont(new Font("SansSerif", Font.BOLD, 26));
            statValueLabels[i].setForeground(Color.WHITE);
            statValueLabels[i].setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel name = new JLabel(centerHtml(esc(statNames[i])), SwingConstants.CENTER);
            name.setFont(new Font("SansSerif", Font.BOLD, 14));
            name.setForeground(gold);
            name.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel desc = new JLabel(centerHtml(esc(statDesc[i])), SwingConstants.CENTER);
            desc.setFont(new Font("SansSerif", Font.PLAIN, 13));
            desc.setForeground(Color.WHITE);
            desc.setAlignmentX(Component.CENTER_ALIGNMENT);

            statFormulaLabels[i] = new JLabel(" ", SwingConstants.CENTER);
            statFormulaLabels[i].setFont(new Font("Monospaced", Font.PLAIN, 10));
            statFormulaLabels[i].setForeground(new Color(150, 225, 225));
            statFormulaLabels[i].setAlignmentX(Component.CENTER_ALIGNMENT);

            card.add(statValueLabels[i]);
            card.add(Box.createVerticalStrut(8));
            card.add(name);
            card.add(Box.createVerticalStrut(10));
            card.add(desc);
            card.add(Box.createVerticalStrut(6));
            card.add(statFormulaLabels[i]);
            grid.add(card);
        }

        panel.add(header, BorderLayout.NORTH);
        panel.add(grid, BorderLayout.CENTER);
        rollStats();
        return panel;
    }

    String centerHtml(String text) {
        return "<html><div style='width:100px;text-align:center'>" + text + "</div></html>";
    }

    // new random values: base + random.nextInt(range)
    void rollStats() {
        for (int i = 0; i < statNames.length; i++) {
            if (i == 0) {
                statValueLabels[i].setText(String.valueOf(establishedYear));
                statFormulaLabels[i].setText(centerHtml(establishedYear + " (Constant)"));
                continue;
            }
            int value = statBase[i] + random.nextInt(statRange[i]);
            statValueLabels[i].setText(String.format("%,d", value) + (statPlus[i] ? "+" : ""));
            int low = statBase[i];
            int high = statBase[i] + statRange[i] - 1;
            statFormulaLabels[i].setText(centerHtml(
                    low + " + rand(" + statRange[i] + ") \u2192 [" + low + "-" + high + "]"));
        }
    }

    // =====================================================================
    //  NOTICES
    // =====================================================================
    JPanel createNoticesSection() {
        CardGrid grid = new CardGrid(1);
        for (String[] n : notices) {
            JPanel row = new JPanel(new BorderLayout(16, 0));
            row.setBackground(new Color(250, 251, 254));
            row.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(215, 222, 238)),
                    BorderFactory.createEmptyBorder(10, 14, 10, 14)));

            JLabel date = badge(n[0], gold, navy);
            JLabel text = new JLabel(n[1]);
            text.setFont(new Font("SansSerif", Font.PLAIN, 14));
            text.setForeground(new Color(40, 50, 80));

            row.add(leftBox(date), BorderLayout.WEST);
            row.add(text, BorderLayout.CENTER);
            grid.addCard(row, n[0] + " " + n[1], "");
        }
        grid.refresh();
        return section("Notices & Announcements", grid);
    }

    // =====================================================================
    //  FACULTY DIRECTORY
    // =====================================================================
    JPanel createFacultySection() {
        CardGrid grid = new CardGrid(3);
        for (String[] f : facultyData) {
            JPanel card = newCard();
            card.setLayout(new BorderLayout(14, 0));

            JPanel avatarBox = new JPanel(new BorderLayout());
            avatarBox.setOpaque(false);
            avatarBox.add(new Avatar(initials(f[0])), BorderLayout.NORTH);

            JPanel info = new JPanel();
            info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
            info.setOpaque(false);

            JLabel name = new JLabel("<html><div style='width:165px'>" + esc(f[0]) + "</div></html>");
            name.setFont(new Font("SansSerif", Font.BOLD, 15));
            name.setForeground(new Color(25, 35, 60));

            JLabel role = new JLabel(f[2]);
            role.setFont(new Font("SansSerif", Font.BOLD, 12));
            role.setForeground(new Color(30, 90, 170));

            info.add(name);
            info.add(Box.createVerticalStrut(2));
            info.add(role);
            if (!f[1].isEmpty()) {
                JLabel id = new JLabel("Employee ID: " + f[1]);
                id.setFont(new Font("SansSerif", Font.PLAIN, 12));
                id.setForeground(grayText);
                info.add(Box.createVerticalStrut(2));
                info.add(id);
            }
            JLabel teaches = new JLabel("<html><div style='width:165px'>Subjects: " + esc(f[3]) + "</div></html>");
            teaches.setFont(new Font("SansSerif", Font.PLAIN, 12));
            teaches.setForeground(grayText);
            info.add(Box.createVerticalStrut(6));
            info.add(teaches);

            card.add(avatarBox, BorderLayout.WEST);
            card.add(info, BorderLayout.CENTER);
            grid.addCard(card, f[0] + " " + f[1] + " " + f[2] + " " + f[3], "");
        }
        grid.refresh();
        return section("Our Faculty", grid);
    }

    String initials(String name) {
        String clean = name.replace("Dr.", "").replace("Prof.", "").trim();
        String[] parts = clean.split("\\s+");
        String first = parts[0].substring(0, 1).toUpperCase();
        if (parts.length == 1) {
            return first;
        }
        return first + parts[parts.length - 1].substring(0, 1).toUpperCase();
    }

    // =====================================================================
    //  COURSES OFFERED (degree programs)
    // =====================================================================
    JPanel createCoursesSection() {
        CardGrid grid = new CardGrid(3);
        for (String[] c : courses) {
            JPanel card = newCard();

            JLabel duration = new JLabel(c[2]);
            duration.setFont(new Font("SansSerif", Font.BOLD, 12));
            duration.setForeground(grayText);

            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            top.add(leftBox(badge(c[1], lightBlue, navy)), BorderLayout.WEST);
            top.add(duration, BorderLayout.EAST);

            JLabel name = new JLabel("<html><div style='width:210px'>" + esc(c[0]) + "</div></html>");
            name.setFont(new Font("SansSerif", Font.BOLD, 15));
            name.setForeground(new Color(25, 35, 60));

            JLabel eligibility = new JLabel("<html><div style='width:210px'>Eligibility: "
                    + esc(c[3]) + "</div></html>");
            eligibility.setFont(new Font("SansSerif", Font.PLAIN, 12));
            eligibility.setForeground(grayText);

            card.add(top, BorderLayout.NORTH);
            card.add(name, BorderLayout.CENTER);
            card.add(eligibility, BorderLayout.SOUTH);
            grid.addCard(card, c[0] + " " + c[1] + " " + c[2] + " " + c[3], "");
        }
        grid.refresh();
        return section("Courses Offered", grid);
    }

    // =====================================================================
    //  COURSE ALLOTMENT (subjects, faculty, slot, room)
    // =====================================================================
    JPanel createAllotmentSection() {
        CardGrid grid = new CardGrid(3);
        for (String[] a : allotment) {
            JPanel card = newCard();

            String slot = a[7].equals("-") ? "Slot: TBA" : "Slot " + a[7];
            JLabel slotLabel = new JLabel(slot);
            slotLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
            slotLabel.setForeground(grayText);

            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            top.add(leftBox(badge(a[0], lightBlue, navy)), BorderLayout.WEST);
            top.add(slotLabel, BorderLayout.EAST);

            JLabel title = new JLabel("<html><div style='width:210px'>" + esc(a[1]) + "</div></html>");
            title.setFont(new Font("SansSerif", Font.BOLD, 15));
            title.setForeground(new Color(25, 35, 60));

            String room = a[8].equals("-") ? "To be announced" : a[8];
            JLabel details = new JLabel("<html><div style='width:210px'>"
                    + "Faculty: " + esc(a[6]) + "<br>"
                    + "Credits: " + esc(a[2]) + "  \u00B7  " + esc(a[3]) + "<br>"
                    + esc(a[4]) + "  \u00B7  " + esc(a[5]) + "<br>"
                    + "Room: " + esc(room) + "</div></html>");
            details.setFont(new Font("SansSerif", Font.PLAIN, 12));
            details.setForeground(grayText);

            card.add(top, BorderLayout.NORTH);
            card.add(title, BorderLayout.CENTER);
            card.add(details, BorderLayout.SOUTH);

            String key = a[0] + " " + a[1] + " " + a[2] + " " + a[3] + " " + a[4] + " " + a[5]
                    + " " + a[6] + " " + a[7] + " " + a[8];
            grid.addCard(card, key, "");
        }
        grid.refresh();
        return section("Course Allotment - " + academicYear, grid);
    }

    // =====================================================================
    //  RESEARCH & ACHIEVEMENTS (count cards, filter chips, search, record cards)
    // =====================================================================
    JPanel createResearchSection() {
        // The original Research tab now hosts the JDBC Research Portal.
        // All other sections and the original portal layout remain unchanged.
        return new ResearchHub();
    }

    // =====================================================================
    //  EVENTS
    // =====================================================================
    JPanel createEventsSection() {
        CardGrid grid = new CardGrid(3);
        for (String[] ev : events) {
            JPanel card = newCard();

            JLabel title = new JLabel("<html><div style='width:210px'>" + esc(ev[1]) + "</div></html>");
            title.setFont(new Font("SansSerif", Font.BOLD, 15));
            title.setForeground(new Color(25, 35, 60));

            JLabel venue = new JLabel("Venue: " + ev[2]);
            venue.setFont(new Font("SansSerif", Font.PLAIN, 12));
            venue.setForeground(grayText);

            card.add(leftBox(badge(ev[0], gold, navy)), BorderLayout.NORTH);
            card.add(title, BorderLayout.CENTER);
            card.add(venue, BorderLayout.SOUTH);
            grid.addCard(card, ev[0] + " " + ev[1] + " " + ev[2], "");
        }
        grid.refresh();
        return section("Upcoming Events", grid);
    }

    // =====================================================================
    //  MILESTONES
    // =====================================================================
    JPanel createMilestonesSection() {
        JPanel cards = new JPanel(new GridLayout(1, milestones.length, 16, 0));
        cards.setBackground(Color.WHITE);

        for (String[] m : milestones) {
            JPanel card = newCard();

            JLabel title = new JLabel(m[0]);
            title.setFont(new Font("SansSerif", Font.BOLD, 16));
            title.setForeground(new Color(25, 35, 60));

            JLabel desc = new JLabel("<html><div style='width:200px'>" + esc(m[1]) + "</div></html>");
            desc.setFont(new Font("SansSerif", Font.PLAIN, 14));
            desc.setForeground(grayText);

            card.add(title, BorderLayout.NORTH);
            card.add(desc, BorderLayout.CENTER);
            cards.add(card);
        }
        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.add(cards, BorderLayout.NORTH);
        return section("Department Milestones & Accreditation", holder);
    }

    // =====================================================================
    //  CONTACT / ENQUIRY
    // =====================================================================
    JPanel createContactSection() {
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);
        left.add(infoLine("Address", collegeAddress));
        left.add(infoLine("Phone", collegePhone));
        left.add(infoLine("Email", collegeEmail));
        left.add(infoLine("Office Hours", "Monday to Saturday, 9:00 AM - 4:30 PM"));

        JPanel fields = new JPanel(new GridLayout(2, 1, 0, 8));
        fields.setOpaque(false);
        enquiryName.setBorder(BorderFactory.createTitledBorder("Your Name"));
        enquiryEmail.setBorder(BorderFactory.createTitledBorder("Email Address"));
        fields.add(enquiryName);
        fields.add(enquiryEmail);

        enquiryMsg.setLineWrap(true);
        enquiryMsg.setWrapStyleWord(true);
        JScrollPane msgScroll = new JScrollPane(enquiryMsg);
        msgScroll.setBorder(BorderFactory.createTitledBorder("Message"));
        msgScroll.setPreferredSize(new Dimension(100, 110));

        JButton send = new JButton("Send Enquiry");
        styleButton(send, navy, Color.WHITE);
        send.addActionListener(e -> sendEnquiry());
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 8));
        buttonRow.setOpaque(false);
        buttonRow.add(send);

        JPanel right = new JPanel(new BorderLayout(0, 8));
        right.setOpaque(false);
        right.add(fields, BorderLayout.NORTH);
        right.add(msgScroll, BorderLayout.CENTER);
        right.add(buttonRow, BorderLayout.SOUTH);

        JPanel body = new JPanel(new GridLayout(1, 2, 30, 0));
        body.setOpaque(false);
        body.add(left);
        body.add(right);
        return section("Contact Us / Enquiry", body);
    }

    JLabel infoLine(String label, String value) {
        JLabel l = new JLabel("<html><div style='width:300px'><b>" + esc(label) + "</b><br>"
                + esc(value) + "</div></html>");
        l.setFont(new Font("SansSerif", Font.PLAIN, 14));
        l.setForeground(new Color(50, 60, 90));
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        return l;
    }

    void sendEnquiry() {
        String name = enquiryName.getText().trim();
        String email = enquiryEmail.getText().trim();
        String message = enquiryMsg.getText().trim();

        if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in your name, email and message.");
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.");
            return;
        }
        try (PrintWriter out = new PrintWriter(new FileWriter(enquiryFile, true))) {
            out.println(name.replace("|", "/") + "|" + email.replace("|", "/") + "|"
                    + message.replace("|", "/").replace("\n", " "));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Could not save your enquiry.");
            return;
        }
        enquiryName.setText("");
        enquiryEmail.setText("");
        enquiryMsg.setText("");
        JOptionPane.showMessageDialog(this, "Thank you! Your enquiry has been received.");
    }

    // =====================================================================
    //  ADD-RECORD FORM
    // =====================================================================
    JPanel createFormSection() {
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        row1.setBackground(Color.WHITE);
        row1.add(new JLabel("Category:"));
        row1.add(categoryBox);
        row1.add(new JLabel("Title / Name:"));
        row1.add(titleField);
        row1.add(new JLabel("Faculty / Person:"));
        row1.add(personField);
        row1.add(new JLabel("Year:"));
        row1.add(yearField);

        JButton addButton = new JButton("Add Record");
        JButton clearButton = new JButton("Clear Fields");
        JButton randomButton = new JButton("Generate Random Records");
        styleButton(addButton, navy, Color.WHITE);
        styleButton(clearButton, lightBlue, navy);
        styleButton(randomButton, gold, navy);
        addButton.addActionListener(e -> addRecord());
        clearButton.addActionListener(e -> clearFields());
        randomButton.addActionListener(e -> generateRandomRecords(25));

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        row2.setBackground(Color.WHITE);
        row2.add(addButton);
        row2.add(clearButton);
        row2.add(randomButton);

        JPanel form = new JPanel(new GridLayout(2, 1));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Add a New Research / Achievement Record"));
        form.add(row1);
        form.add(row2);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(background);
        wrapper.setBorder(BorderFactory.createEmptyBorder(8, 24, 24, 24));
        wrapper.add(form, BorderLayout.CENTER);
        return wrapper;
    }

    // =====================================================================
    //  FOOTER
    // =====================================================================
    JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(darkNavy);
        footer.setBorder(BorderFactory.createMatteBorder(4, 0, 0, 0, gold));

        JPanel cols = new JPanel(new GridLayout(1, 4, 30, 0));
        cols.setOpaque(false);
        cols.setBorder(BorderFactory.createEmptyBorder(30, 24, 20, 24));

        JPanel col1 = new JPanel();
        col1.setLayout(new BoxLayout(col1, BoxLayout.Y_AXIS));
        col1.setOpaque(false);
        JLabel nameLabel = new JLabel("<html><div style='width:210px'>" + esc(collegeName.toUpperCase()) + "</div></html>");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        JLabel dept = new JLabel("<html><div style='width:200px'>" + esc(departmentName) + "</div></html>");
        dept.setFont(new Font("SansSerif", Font.BOLD, 13));
        dept.setForeground(gold);
        col1.add(nameLabel);
        col1.add(footerText(aboutText));
        col1.add(Box.createVerticalStrut(8));
        col1.add(dept);

        JPanel col2 = footerColumn("Quick Navigation");
        int[] linkIndexes = {0, 1, 2, 3, 4, 5, 6, 7};
        for (int idx : linkIndexes) {
            col2.add(footerLink(navLabels[idx], idx));
        }

        JPanel col3 = footerColumn("Accreditation & Ranking");
        for (String line : rankings) {
            col3.add(footerText("\u2605  " + line));
        }

        JPanel col4 = footerColumn("Campus Contact");
        col4.add(footerText(collegeAddress));
        col4.add(footerText("Phone: " + collegePhone));
        col4.add(footerText("Email: " + collegeEmail));

        cols.add(col1);
        cols.add(col2);
        cols.add(col3);
        cols.add(col4);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(40, 60, 110)),
                BorderFactory.createEmptyBorder(14, 0, 14, 0)));
        JLabel copy = new JLabel("\u00A9 2026 " + collegeName + ". All Rights Reserved.");
        copy.setFont(new Font("SansSerif", Font.PLAIN, 12));
        copy.setForeground(softText);
        JLabel legal = new JLabel("Privacy Policy   \u00B7   Terms of Use   \u00B7   Sitemap");
        legal.setFont(new Font("SansSerif", Font.PLAIN, 12));
        legal.setForeground(softText);
        bar.add(copy, BorderLayout.WEST);
        bar.add(legal, BorderLayout.EAST);

        JPanel barHolder = new JPanel(new BorderLayout());
        barHolder.setOpaque(false);
        barHolder.setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 24));
        barHolder.add(bar, BorderLayout.CENTER);

        footer.add(cols, BorderLayout.CENTER);
        footer.add(barHolder, BorderLayout.SOUTH);
        return footer;
    }

    JPanel footerColumn(String heading) {
        JPanel col = new JPanel();
        col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
        col.setOpaque(false);
        JLabel h = new JLabel(heading.toUpperCase());
        h.setFont(new Font("SansSerif", Font.BOLD, 14));
        h.setForeground(Color.WHITE);
        h.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        col.add(h);
        return col;
    }

    JLabel footerText(String text) {
        JLabel l = new JLabel("<html><div style='width:190px'>" + esc(text) + "</div></html>");
        l.setFont(new Font("SansSerif", Font.PLAIN, 14));
        l.setForeground(softText);
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        return l;
    }

    JLabel footerLink(String text, int navIndex) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 14));
        l.setForeground(softText);
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        l.setCursor(new Cursor(Cursor.HAND_CURSOR));
        l.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                goTo(navIndex);
            }
            public void mouseEntered(MouseEvent e) {
                l.setForeground(gold);
            }
            public void mouseExited(MouseEvent e) {
                l.setForeground(softText);
            }
        });
        return l;
    }

    // =====================================================================
    //  RECORD LOGIC
    // =====================================================================
    String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    boolean isCategory(String name) {
        for (String c : categories) {
            if (c.equals(name)) {
                return true;
            }
        }
        return false;
    }

    void addRecord() {
        String category = (String) categoryBox.getSelectedItem();
        String title = titleField.getText().trim();
        String person = personField.getText().trim();
        String year = yearField.getText().trim();

        if (title.isEmpty() || person.isEmpty() || year.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }
        try {
            int y = Integer.parseInt(year);
            if (y < 1900 || y > 2100) {
                JOptionPane.showMessageDialog(this, "Enter a year between 1900 and 2100.");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year must be a number.");
            return;
        }

        records.add(new String[]{category, title, person, year});
        saveRecords();
        clearFields();
        JOptionPane.showMessageDialog(this, "Record added successfully!");
    }

    void deleteRecord(String[] record) {
        int answer = JOptionPane.showConfirmDialog(
                this, "Delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            records.remove(record);
            saveRecords();
        }
    }

    // adds random records (random category, title, faculty and year)
    void generateRandomRecords(int count) {
        for (int i = 0; i < count; i++) {
            int c = random.nextInt(categories.length);
            String[] titles = sampleTitles[c];
            String title = titles[random.nextInt(titles.length)];
            String person = facultyData[random.nextInt(facultyData.length)][0];
            String year = String.valueOf(2015 + random.nextInt(12)); // 2015 to 2026
            records.add(new String[]{categories[c], title, person, year});
        }
        saveRecords();
        if (researchGrid != null) {
        }
    }

    void clearFields() {
        titleField.setText("");
        personField.setText("");
        yearField.setText("");
        categoryBox.setSelectedIndex(0);
    }

    void saveRecords() {
        try (PrintWriter out = new PrintWriter(new FileWriter(dataFile))) {
            for (String[] record : records) {
                String[] safeRecord = record.clone();
                for (int i = 0; i < safeRecord.length; i++) {
                    safeRecord[i] = safeRecord[i].replace("|", "/").replace("\n", " ");
                }
                out.println(String.join("|", safeRecord));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Could not save records.");
        }
    }

    void loadRecords() {
        if (!dataFile.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] record = line.split("\\|", -1);
                // old "Student" records are dropped because that category was removed
                if (record.length == 4 && isCategory(record[0])) {
                    records.add(record);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Could not load saved records.");
        }
    }

    void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new trial());
    }
}