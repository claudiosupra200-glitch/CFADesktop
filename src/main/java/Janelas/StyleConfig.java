package Janelas;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import java.util.Enumeration;

public class StyleConfig {
    public static void apply() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            FlatLightLaf.setup();
        }
        
        // Personalização sofisticada e premium
        UIManager.put("Button.arc", 12);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);
        UIManager.put("CheckBox.arc", 6);
        
        // Cores e Estilos
        UIManager.put("AccentColor", new Color(41, 128, 185)); // Azul elegante
        UIManager.put("Button.hoverBackground", new Color(235, 245, 251));
        
        // Tabelas modernas e responsivas
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.intercellSpacing", new java.awt.Dimension(0, 5));
        UIManager.put("Table.rowHeight", 35);
        UIManager.put("Table.selectionBackground", new Color(235, 245, 251));
        UIManager.put("Table.selectionForeground", Color.BLACK);
        
        // Abas modernas
        UIManager.put("TabbedPane.showTabSeparators", true);
        UIManager.put("TabbedPane.tabHeight", 45);
        UIManager.put("TabbedPane.selectedBackground", Color.WHITE);
        
        // Fontes Premium
        setUIFont(new javax.swing.plaf.FontUIResource("Segoe UI", Font.PLAIN, 15));
    }
    
    public static void setupWindow(JFrame frame) {
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);
        
        // Adicionar um padding global se possível, ou garantir que o layout seja responsivo
        if (frame.getContentPane() instanceof JComponent) {
            ((JComponent) frame.getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        }
    }
    
    private static void setUIFont(javax.swing.plaf.FontUIResource f) {
        Enumeration<Object> keys = UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = UIManager.get(key);
            if (value instanceof javax.swing.plaf.FontUIResource) {
                UIManager.put(key, f);
            }
        }
    }
}
