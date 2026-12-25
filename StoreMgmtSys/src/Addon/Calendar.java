package Addon;

import ThemedContainer.Theme;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeEvent;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.JTextComponent;

public class Calendar extends JFrame {
    private CalendarPanel calendar;
    
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Calendar(JTextComponent target) {
        // Window initialization
        
        setTitle("Chọn ngày...");
        setSize(300, 300);
        setMinimumSize(new java.awt.Dimension(300, 300));
        setResizable(false);
        setLocationRelativeTo(null);
        
        // Object initialization

        calendar = new CalendarPanel();

        JLabel lblDate = new JLabel("Ngày được chọn: ");

        JTextField txtDate = new JTextField(12);
        txtDate.setEditable(false);

        JButton btnToday = new JButton("Hôm nay");
        btnToday.addActionListener(e -> {
            calendar.set_date(new Date());
            updateSelectedDate(txtDate);
        });
        
        JButton btnSelect = new JButton("Chọn");
        btnSelect.addActionListener(e -> {
            target.setText(txtDate.getText());
            setVisible(false);
        });
        
        // Main layout setup
        
        BorderLayout bl = new BorderLayout(10, 10);
        setLayout(bl);
        
        JPanel topPanel = new JPanel();
        topPanel.add(lblDate);
        topPanel.add(txtDate);
        add(topPanel, BorderLayout.NORTH);
        
        add(calendar, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnToday);
        bottomPanel.add(btnSelect);
        add(bottomPanel, BorderLayout.SOUTH);

        // Calendar logic
        
        updateSelectedDate(txtDate);
        calendar.addPropertyChangeListener("calendar", e -> {
            updateSelectedDate(txtDate);
        });
    }

    private void updateSelectedDate(JTextField txtDate) {
        Date date = calendar.get_date();
        txtDate.setText(sdf.format(date));
    }
}

/**
 *  Original code by toedter, modified to fit project context
 *  https://github.com/toedter/jcalendar/
 * 
 *  License: LGPL v2.1
 */

class CalendarPanel extends JPanel implements PropertyChangeListener {
    private java.util.Calendar calendar;
    private JPanel pn_month_year;
    private DayChooser pn_day_chooser;
    private MonthChooser pn_month_chooser;
    private YearChooser spnr_year_chooser;
    private Locale locale;
    
    public CalendarPanel() {        
        this.locale = Locale.getDefault();
        calendar = java.util.Calendar.getInstance(this.locale);
                
        pn_day_chooser = new DayChooser();
        pn_day_chooser.addPropertyChangeListener(this);
        pn_day_chooser.set_locale(this.locale);
        
        spnr_year_chooser = new YearChooser();
        spnr_year_chooser.set_day_chooser(pn_day_chooser);
        spnr_year_chooser.addPropertyChangeListener(this);
        
        pn_month_chooser = new MonthChooser();
        pn_month_chooser.set_day_chooser(pn_day_chooser);
        pn_month_chooser.set_year_chooser(spnr_year_chooser);
        pn_month_chooser.addPropertyChangeListener(this);
        
        pn_month_year = new JPanel();
        pn_month_year.setLayout(new BorderLayout());
        pn_month_year.add(pn_month_chooser, BorderLayout.WEST);
        pn_month_year.add(spnr_year_chooser, BorderLayout.CENTER);
        pn_month_year.setBorder(BorderFactory.createEmptyBorder());
        
        setLayout(new BorderLayout());
        add(pn_month_year, BorderLayout.NORTH);
        add(pn_day_chooser, BorderLayout.CENTER);
        
        calendar.setTime(new Date());
    }
    
    public Date get_date() { return new Date(calendar.getTimeInMillis()); }
    public void set_date(Date date) {
        Date old_date = calendar.getTime();
        calendar.setTime(date);
        int year = calendar.get(java.util.Calendar.YEAR);
        int month = calendar.get(java.util.Calendar.MONTH);
        int day = calendar.get(java.util.Calendar.DAY_OF_MONTH);
        
        spnr_year_chooser.set_year(year);
        pn_month_chooser.set_month(month);
        pn_day_chooser.set_day(day);
        pn_day_chooser.set_calendar(calendar);
        
        firePropertyChange("date", old_date, date);
    }
    
    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if (calendar != null) {
            java.util.Calendar c = (java.util.Calendar) calendar.clone();
            
            if (event.getPropertyName().equals("day")) {
                c.set(java.util.Calendar.DAY_OF_MONTH, ((Integer) event.getNewValue()).intValue());
                set_calendar(c, false);
            } else if (event.getPropertyName().equals("month")) {
                c.set(java.util.Calendar.MONTH, ((Integer) event.getNewValue()).intValue());
                set_calendar(c, false);
            } else if (event.getPropertyName().equals("year")) {
                c.set(java.util.Calendar.YEAR, ((Integer) event.getNewValue()).intValue());
                set_calendar(c, false);
            } else if (event.getPropertyName().equals("date")) {
                c.setTime((Date) event.getNewValue());
                set_calendar(c, true);
            }
        }
    }
    
    public void set_calendar(java.util.Calendar c, boolean update) {
        if (c == null) { set_date(null); }
        java.util.Calendar old_calendar = calendar;
        calendar = c;
        
        if (update) {
            spnr_year_chooser.set_year(c.get(java.util.Calendar.YEAR));
            pn_month_chooser.set_month(c.get(java.util.Calendar.MONTH));
            pn_day_chooser.set_day(c.get(java.util.Calendar.DATE));
        }
        
        firePropertyChange("calendar", old_calendar, calendar);
    }
}

class YearChooser extends JSpinner implements ChangeListener, ActionListener {
    protected DayChooser day_chooser;
    protected int old_year;
    protected int start_year;
    protected int end_year;
    
    public YearChooser() {
        super();
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        day_chooser = null;
        setModel(
            new SpinnerNumberModel(
                (int) calendar.get(java.util.Calendar.YEAR),
                (int) calendar.getMinimum(java.util.Calendar.YEAR),
                (int) calendar.getMaximum(java.util.Calendar.YEAR),
                1
            )
        );
        setEditor(new JSpinner.NumberEditor(this, "0"));
        
        addChangeListener(this);
        
        old_year = get_year();
    }
    
    public void set_year(int y) {
        setValue(y);
        
        if (day_chooser != null) {
            day_chooser.set_year(y);
        }
        
        firePropertyChange("year", old_year, y);
        old_year = y;
    }
    
    public int get_year() { return (int) getValue(); }

    public void set_day_chooser(DayChooser day_chooser) { this.day_chooser = day_chooser; }

    @Override
    public void stateChanged(ChangeEvent event) {
        int year = get_year();
        set_year(year);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        int year = get_year();
        set_year(year);
    }
}

class MonthChooser extends JPanel implements ItemListener, ChangeListener {
    private Locale locale;
    private int month;
    private int old_spinner_value = 0;
    private DayChooser day_chooser;
    private YearChooser year_chooser;
    private JComboBox cb_months;
    private JSpinner spnr_months;
    
    public MonthChooser() {
        super();
        
        cb_months = new JComboBox();
        cb_months.addItemListener(this);
        
        locale = Locale.getDefault();
        init_names();
        
        spnr_months = new JSpinner() {
            private final JTextField textField = new JTextField();
            
            public Dimension getPreferredSize() {
                Dimension size = super.getPreferredSize();
                return new Dimension(size.width, textField.getPreferredSize().height);
            }
        };
        spnr_months.addChangeListener(this);
        spnr_months.setEditor(cb_months);
        cb_months.setBorder(BorderFactory.createEmptyBorder());
        
        setLayout(new BorderLayout());
        add(spnr_months, BorderLayout.WEST);
        
        set_month(java.util.Calendar.getInstance().get(java.util.Calendar.MONTH), true);
    }
    
    public void init_names() {
        DateFormatSymbols dfs = new DateFormatSymbols(locale);
        String[] month_names = dfs.getMonths();
        
        if (cb_months.getItemCount() == 12) {
            cb_months.removeAllItems();
        }
        
        for (int i = 0; i < 12; i++) {
            cb_months.addItem(month_names[i]);
        }
        
        cb_months.setSelectedIndex(month);
    }
    
    public void set_month(int m, boolean select) {
        int old_month = month;
        month = m;
        
        if (select) { cb_months.setSelectedIndex(month); }
        
        if (day_chooser != null) { day_chooser.set_month(month); }
        
        firePropertyChange("month", old_month, month);
    }
    
    public void set_month(int m) {
        if (m < 0 || m == Integer.MIN_VALUE) {
            set_month(0, true);
        } else if (m > 11) {
            set_month(11, true);
        } else {
            set_month(m, true);
        }
    }
    
    public int get_month() { return month; }
   
    @Override
    public void itemStateChanged(ItemEvent event) {
        if (event.getStateChange() == ItemEvent.SELECTED) {
            int index = cb_months.getSelectedIndex();
            if ((index >= 0) && (index != month)) {
                set_month(index, false);
            }
        }
    }

    @Override
    public void stateChanged(ChangeEvent event) {
        SpinnerNumberModel model = (SpinnerNumberModel) ((JSpinner) event.getSource()).getModel();
        int value = model.getNumber().intValue();
        boolean increase = (value > old_spinner_value) ? true : false;
        old_spinner_value = value;
        
        int month = get_month();
        
        if (increase) {
            month += 1;
            if (month == 12) {
                month = 0;
                if (year_chooser != null) {
                    int year = year_chooser.get_year();
                    year += 1;
                    year_chooser.set_year(year);
                }
            }
        } else {
            month -= 1;
            if (month == -1) {
                month = 11;
                if (year_chooser != null) {
                    int year = year_chooser.get_year();
                    year -= 1;
                    year_chooser.set_year(year);
                }
            }
        }
        
        set_month(month, true);
    }    

    public void set_day_chooser(DayChooser day_chooser) { this.day_chooser = day_chooser; }
    public void set_year_chooser(YearChooser year_chooser) { this.year_chooser = year_chooser; }
}

class DayChooser extends JPanel implements ActionListener, KeyListener {
    protected JButton[] btn_days;
    protected JButton[] btn_weeks;
    protected JButton btn_selected_day;
    protected JPanel pn_weeks;
    protected JPanel pn_days;
    protected int day;
    protected String[] day_names;
    protected java.util.Calendar calendar;
    protected java.util.Calendar today;
    protected Locale locale;
    //protected ArrayList date_evaluators;
    protected Color CLR_SUNDAY;
    protected Color CLR_WEEKDAY;
    protected Color CLR_SELECTED;
    
    public DayChooser() {
        super();
        setBackground(Color.BLUE);
        
        //date_evaluators = new ArrayList(1);
        
        locale = Locale.getDefault();
        btn_days = new JButton[49];
        btn_selected_day = null;
        calendar = java.util.Calendar.getInstance(locale);
        today = (java.util.Calendar) calendar.clone();
        
        pn_days = new JPanel();
        pn_days.setLayout(new GridLayout(7, 7));
        
        CLR_SUNDAY = new Color(164, 0, 0);
        CLR_WEEKDAY = new Color(0, 90, 164);

        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                int index = (y * 7) + x;
                if (y == 0) {
                    btn_days[index] = new JButton();
                } else {
                    btn_days[index] = new JButton("x") {
                        @Override
                        public void paint(Graphics g) {
                            if (btn_selected_day == this) {
                                g.setColor(CLR_SELECTED);
                                g.fillRect(0, 0, getWidth(), getHeight());
                            }
                            super.paint(g);
                        }
                    };
                    btn_days[index].addActionListener(this);
                    btn_days[index].addKeyListener(this);
                }
                btn_days[index].setMargin(new Insets(0, 0, 0, 0));
                btn_days[index].setFocusPainted(false);
                pn_days.add(btn_days[index]);
            }
        }
        
        pn_weeks = new JPanel();
        pn_weeks.setLayout(new GridLayout(7, 1));
        btn_weeks = new JButton[7];
        
        for (int i = 0; i < 7; i++) {
            btn_weeks[i] = new JButton();
            btn_weeks[i].setMargin(new Insets(0, 0, 0, 0));
            btn_weeks[i].setFocusPainted(false);
            btn_weeks[i].setForeground(new Color(100, 100, 100));
            
            if (i != 0) {
                btn_weeks[i].setText("0" + (i + 1));
            }
            
            pn_weeks.add(btn_weeks[i]);
        }
        
        init();
        
        set_day(java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_MONTH));
        
        setLayout(new BorderLayout());
        add(pn_days, BorderLayout.CENTER);
        add(pn_weeks, BorderLayout.WEST);
    }
    
    protected void init() {
        CLR_SELECTED = new Color(160, 160, 160);
        Date date = calendar.getTime();
        calendar = java.util.Calendar.getInstance(locale);
        calendar.setTime(date);
        
        draw_day_names();
        draw_days();
    }
    
    private void draw_day_names() {
        int first_day_of_week = calendar.getFirstDayOfWeek();
        DateFormatSymbols dfs = new DateFormatSymbols(locale);
        day_names = dfs.getShortWeekdays();
        
        int day = first_day_of_week;
        int max_day_characters = 3;
        for (int i = 0; i < 7; i++) {
            if (day_names[day].length() >= max_day_characters) {
                day_names[day] = day_names[day].substring(0, max_day_characters);
            }
            btn_days[i].setText(day_names[day]);
            
            if (day == 1) {
                btn_days[i].setForeground(CLR_SUNDAY);
            } else {
                btn_days[i].setForeground(CLR_WEEKDAY);
            }
            
            if (day < 7) {
                day++;
            } else {
                day -= 6;
            }
        }
    }
    
    protected void draw_days() {
        java.util.Calendar temp_calendar = (java.util.Calendar) calendar.clone();
        temp_calendar.set(java.util.Calendar.HOUR_OF_DAY, 0);
        temp_calendar.set(java.util.Calendar.MINUTE, 0);
        temp_calendar.set(java.util.Calendar.SECOND, 0);
        temp_calendar.set(java.util.Calendar.MILLISECOND, 0);
        
        int first_day_of_week = temp_calendar.getFirstDayOfWeek();
        temp_calendar.set(java.util.Calendar.DAY_OF_MONTH, 1);
        
        int first_day = temp_calendar.get(java.util.Calendar.DAY_OF_WEEK) - first_day_of_week;
        
        if (first_day < 0) { first_day += 7; }
        
        int i;
        for (i = 0; i < first_day; i++) {
            btn_days[i + 7].setVisible(false);
            btn_days[i + 7].setText("");
        }
        
        temp_calendar.add(java.util.Calendar.MONTH, 1);
        
        Date first_day_in_next_month = temp_calendar.getTime();
        temp_calendar.add(java.util.Calendar.MONTH, -1);
        
        Date day = temp_calendar.getTime();
        int n = 0;
        Color CLR_FOREGROUND = getForeground();
        
        while (day.before(first_day_in_next_month)) {
            btn_days[i + n + 7].setText(Integer.toString(n + 1));
            btn_days[i + n + 7].setVisible(true);
            
            if (
                (temp_calendar.get(java.util.Calendar.DAY_OF_YEAR) == today.get(java.util.Calendar.DAY_OF_YEAR))
                && (temp_calendar.get(java.util.Calendar.YEAR) == today.get(java.util.Calendar.YEAR))
                ) {
                btn_days[i + n + 7].setForeground(CLR_SUNDAY);
            } else {
                btn_days[i + n + 7].setForeground(CLR_FOREGROUND);
            }
            
            if ((n + 1) == this.day) {
                btn_days[i + n + 7].setBackground(CLR_SELECTED);
                btn_selected_day = btn_days[i + n + 7];
            } else {
                btn_days[i + n + 7].setBackground((new JButton()).getBackground());
            }
            
            n++;
            temp_calendar.add(java.util.Calendar.DATE, 1);
            day = temp_calendar.getTime();
        }
        
        for (int k = n + i + 7; k < 49; k++) {
            btn_days[k].setVisible(false);;
            btn_days[k].setText("");
        }
        
        draw_weeks();
    }
    
    protected void draw_weeks() {
        java.util.Calendar temp_calendar = (java.util.Calendar) calendar.clone();
        
        for (int i = 1; i < 7; i++) {
            temp_calendar.set(java.util.Calendar.DAY_OF_MONTH, (i * 7) - 6);
            
            int week = temp_calendar.get(java.util.Calendar.WEEK_OF_YEAR);
            String button_text = String.format("%02d", week);
            
            btn_weeks[i].setText(button_text);
            
            if ((i == 5) || (i == 6)) {
                btn_weeks[i].setVisible(btn_days[i * 7].isVisible());
            }
        }
    }
    
    public int get_day() { return day; }
    
    public void set_day(int d) {
        if (d < 1) { d = 1; }
        java.util.Calendar temp_calendar = (java.util.Calendar) calendar.clone();
        temp_calendar.set(java.util.Calendar.DAY_OF_MONTH, 1);
        temp_calendar.add(java.util.Calendar.MONTH, 1);
        temp_calendar.add(java.util.Calendar.DATE, -1);
        
        int max_days_in_month = temp_calendar.get(java.util.Calendar.DATE);
        if (d > max_days_in_month) { d = max_days_in_month; }
        
        int old_day = day;
        day = d;
        
        if (btn_selected_day != null) {
            btn_selected_day.setBackground((new JButton()).getBackground());
            btn_selected_day.repaint();
        }
        
        for (int i = 7; i < 49; i++) {
            if (btn_days[i].getText().equals(Integer.toString(day))) {
                btn_selected_day = btn_days[i];
                btn_selected_day.setBackground(CLR_SELECTED);
                break;
            }
        }
        
        firePropertyChange("day", old_day, day);
    }
    
    public void set_month(int m) {
        calendar.set(java.util.Calendar.MONTH, m);
        int max_days = calendar.getActualMaximum(java.util.Calendar.DAY_OF_MONTH);
        
        if (day > max_days) {
            day = max_days;
        }
        
        draw_days();
    }
    
    public void set_year(int y) {
        calendar.set(java.util.Calendar.YEAR, y);
        draw_days();
    }
    
    public void set_calendar(java.util.Calendar calendar) {
        this.calendar = calendar;
        draw_days();
    }
    
    @Override
    public void actionPerformed(ActionEvent event) {
        JButton button = (JButton) event.getSource();
        String button_text = button.getText();
        int day = Integer.parseInt(button_text);
        set_day(day);        
    }
    
    @Override
    public void keyPressed(KeyEvent event) {
        int offset = 0;
        if (event.getKeyCode() == KeyEvent.VK_UP) {
            offset = -7;
        } else if (event.getKeyCode() == KeyEvent.VK_DOWN) {
            offset = 7;
        } else if (event.getKeyCode() == KeyEvent.VK_LEFT) {
            offset = -1;
        } else if (event.getKeyCode() == KeyEvent.VK_RIGHT) {
            offset = 1;
        }
        
        int new_day = get_day() + offset;
        if ((new_day >= 1) && (new_day <= calendar.getMaximum(java.util.Calendar.DAY_OF_MONTH))) {
            set_day(new_day);
        }
    }
    
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public void set_locale(Locale locale) { this.locale = locale; }
}