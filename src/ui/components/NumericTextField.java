package ui.components;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

public class NumericTextField extends JTextField {
    private static final int MAX_LENGTH = 6;
    
    public NumericTextField() {
        super();
        setDocument(new NumericDocument());
        setPreferredSize(new Dimension(200, 30));
        setMaximumSize(new Dimension(200, 30));
        setBorder(BorderFactory.createCompoundBorder(
                new javax.swing.border.LineBorder(new Color(200, 200, 200), 1),
                new javax.swing.border.EmptyBorder(5, 10, 5, 10)
        ));
        setFont(new Font("Inter", Font.PLAIN, 14));
        
        // Add placeholder text
        setText("Enter 6 digits");
        setForeground(Color.GRAY);
        
        // Add focus listeners for placeholder behavior
        addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (getText().equals("Enter 6 digits")) {
                    setText("");
                    setForeground(Color.BLACK);
                }
            }
            
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (getText().isEmpty()) {
                    setText("Enter 6 digits");
                    setForeground(Color.GRAY);
                }
            }
        });
    }
    
    /**
     * Custom document that only allows numeric input up to 6 digits.
     */
    private static class NumericDocument extends PlainDocument {
        @Override
        public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
            if (str == null) {
                return;
            }
            
            // Remove any non-digit characters
            String numericOnly = str.replaceAll("[^0-9]", "");
            
            // Check if adding this would exceed the maximum length
            if (getLength() + numericOnly.length() <= MAX_LENGTH) {
                super.insertString(offs, numericOnly, a);
            }
        }
    }
    
    /**
     * Gets the numeric value as a string, removing placeholder if present.
     * @return The numeric value or empty string if invalid
     */
    public String getNumericValue() {
        String text = getText();
        if (text.equals("Enter 6 digits")) {
            return "";
        }
        return text;
    }
    
    /**
     * Checks if the input is a valid 6-digit number.
     * @return true if valid, false otherwise
     */
    public boolean isValidInput() {
        String value = getNumericValue();
        return value.length() == 6 && value.matches("\\d{6}");
    }
    
    /**
     * Clears the field and resets to placeholder.
     */
    public void clear() {
        setText("Enter 6 digits");
        setForeground(Color.GRAY);
    }
} 