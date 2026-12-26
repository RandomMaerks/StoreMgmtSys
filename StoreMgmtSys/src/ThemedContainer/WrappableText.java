/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThemedContainer;

import javax.swing.JTextArea;

/**
 *
 * @author Admin
 */
public class WrappableText extends JTextArea {
    public WrappableText(String text) {
        super(text);
        setWrapStyleWord(true);
        setLineWrap(true);
        setOpaque(false);
        setEditable(false);
        setFocusable(false);
    }
}
