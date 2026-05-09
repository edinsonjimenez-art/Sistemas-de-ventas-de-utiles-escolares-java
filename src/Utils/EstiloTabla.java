
package Utils;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class EstiloTabla {

    
    
     public static void aplicarEstiloTablaVentas(JTable tabla) {
        tabla.setRowHeight(20); // 🔽 Altura menor para hacerla más pequeña
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12)); // 🔽 Fuente más pequeña
        tabla.setGridColor(new Color(220, 220, 220));
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(true);
        tabla.setSelectionBackground(new Color(51, 153, 255));
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setBackground(Color.WHITE);
        tabla.setIntercellSpacing(new Dimension(0, 0)); // 🔑 Celdas pegadas
        
        
// 🎯 Cabecera azul oscuro elegante
JTableHeader header = tabla.getTableHeader();
header.setPreferredSize(new Dimension(100, 25));
header.setReorderingAllowed(false);
header.setDefaultRenderer(new DefaultTableCellRenderer() {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        JLabel lbl = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
        lbl.setOpaque(true);
        lbl.setBackground(new Color(40, 60, 90)); // 💙 Azul oscuro elegante
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(80, 80, 80))); // Borde sutil
        return lbl;
    }
});

        // 📐 Ajuste de anchos tipo Excel (más compactos)
        int[] anchos = {60, 90, 160, 60, 80, 90};
        TableColumnModel colModel = tabla.getColumnModel();
        for (int i = 0; i < anchos.length && i < colModel.getColumnCount(); i++) {
            colModel.getColumn(i).setPreferredWidth(anchos[i]);
        }

        // 🎨 Estilo profesional para todas las celdas
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            Font negrita = new Font("Segoe UI", Font.BOLD, 12);
            Font normal = new Font("Segoe UI", Font.PLAIN, 12);

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                JLabel label = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
                label.setOpaque(true);
                label.setBorder(BorderFactory.createEmptyBorder(1, 2, 1, 2)); // 🔽 Padding ajustado

                boolean esSubtotal = false;
                try {
                    Object celda = table.getValueAt(row, 2);
                    esSubtotal = celda != null && celda.toString().startsWith("Subtotal Factura");
                } catch (Exception ignored) {}

                if (esSubtotal) {
                    label.setFont(negrita);
                    label.setBackground(new Color(200, 225, 250));
                    label.setForeground(new Color(0, 0, 80));
                } else {
                    label.setFont(normal);
                    label.setBackground(Color.WHITE);
                    label.setForeground(Color.BLACK);
                }

                if (isSelected) {
                    label.setBackground(table.getSelectionBackground());
                    label.setForeground(table.getSelectionForeground());
                }

                return label;
            }
        });
    }
     
     //// 📦 Estilo para la tabla de productos (por ejemplo en factura)
     
    public static void aplicarEstiloTablaProductos(JTable tabla) {
    tabla.setRowHeight(22);
    tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    tabla.setGridColor(new Color(220, 220, 220));
    tabla.setShowGrid(true);
    tabla.setBackground(Color.WHITE);
    tabla.setSelectionBackground(new Color(51, 153, 255));
    tabla.setSelectionForeground(Color.WHITE);
    tabla.setIntercellSpacing(new Dimension(0, 0)); // 🔑 Elimina separación entre celdas
    
    /// 🎯 Cabecera gris oscuro elegante (casi negro)
      JTableHeader header = tabla.getTableHeader();
      header.setPreferredSize(new Dimension(100, 25));
      header.setReorderingAllowed(false);
      header.setDefaultRenderer(new DefaultTableCellRenderer() {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        JLabel lbl = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
        lbl.setOpaque(true);
        lbl.setBackground(new Color(30, 30, 30)); // ⚫ Negro atenuado elegante
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(70, 70, 70))); // Borde suave
        return lbl;
    }
});

    // 📐 Anchos personalizados por columna
    int[] anchos = {180, 80, 100, 100};
    TableColumnModel colModel = tabla.getColumnModel();
    for (int i = 0; i < anchos.length && i < colModel.getColumnCount(); i++) {
        colModel.getColumn(i).setPreferredWidth(anchos[i]);
    }

    // 🧱 Estilo de celdas (centrado, zebra, padding)
    tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        Font fuente = new Font("Segoe UI", Font.PLAIN, 12);

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            JLabel label = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
            label.setOpaque(true);
            label.setFont(fuente);
            label.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4)); // Padding interior

            if (!isSelected) {
                label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245)); // Zebra
                label.setForeground(Color.BLACK);
            } else {
                label.setBackground(table.getSelectionBackground());
                label.setForeground(table.getSelectionForeground());
            }

            label.setHorizontalAlignment(SwingConstants.CENTER); // 🔵 Centrado total

            return label;
        }
    });
}
    
    
    // para la tabla de ingresar clientes 
    
  public static void aplicarEstiloTablaClientes(JTable tabla) {
    tabla.setRowHeight(22);
    tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    tabla.setGridColor(new Color(220, 220, 220));
    tabla.setShowGrid(true);
    tabla.setBackground(Color.WHITE);
  tabla.setSelectionBackground(new Color(70, 100, 150)); // Azul sobrio
    tabla.setSelectionForeground(Color.WHITE);
    tabla.setIntercellSpacing(new Dimension(0, 0));

    // 🎯 Cabecera con azul oscuro elegante
    JTableHeader header = tabla.getTableHeader();
    header.setPreferredSize(new Dimension(100, 25));
    header.setReorderingAllowed(false);
    header.setDefaultRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            JLabel lbl = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
            lbl.setOpaque(true);
            lbl.setBackground(new Color(40, 60, 90)); // Azul oscuro elegante
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
            lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(80, 80, 80)));
            return lbl;
        }
    });

    // 🧱 Celdas con estilo zebra
    tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        Font fuente = new Font("Segoe UI", Font.PLAIN, 12);

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            JLabel label = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
            label.setOpaque(true);
            label.setFont(fuente);
            label.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

            if (!isSelected) {
                label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245)); // Zebra
                label.setForeground(Color.BLACK);
            } else {
                label.setBackground(table.getSelectionBackground());
                label.setForeground(table.getSelectionForeground());
            }

            return label;
        }
    });

    // 📐 Ajustar automáticamente columnas si lo deseas
    tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
}  
    
    
  
  
  
  
  public static void aplicarEstiloTablaproductos(JTable tabla) {
    tabla.setRowHeight(22);
    tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    tabla.setGridColor(new Color(220, 220, 220));
    tabla.setShowGrid(true);
    tabla.setBackground(Color.WHITE);
    tabla.setSelectionBackground(new Color(70, 100, 150)); // 🔵 Azul sobrio
    tabla.setSelectionForeground(Color.WHITE);
    tabla.setIntercellSpacing(new Dimension(0, 0)); // 🔑 Celdas unidas

    // 🎨 Cabecera con estilo profesional azul oscuro
    JTableHeader header = tabla.getTableHeader();
    header.setPreferredSize(new Dimension(100, 25));
    header.setReorderingAllowed(false);
    header.setDefaultRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            JLabel lbl = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
            lbl.setOpaque(true);
            lbl.setBackground(new Color(45, 60, 90)); // Azul oscuro elegante
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
            lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(80, 80, 80)));
            return lbl;
        }
    });

    // 📐 Anchos personalizados por columna
    int[] anchos = {80, 180, 100, 80};
    TableColumnModel colModel = tabla.getColumnModel();
    for (int i = 0; i < anchos.length && i < colModel.getColumnCount(); i++) {
        colModel.getColumn(i).setPreferredWidth(anchos[i]);
    }

    // 🧱 Estilo de celdas con filas zebra y alineación centrada
    tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        Font fuente = new Font("Segoe UI", Font.PLAIN, 12);

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            JLabel label = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER);
            label.setOpaque(true);
            label.setFont(fuente);
            label.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4)); // Padding interior

            if (!isSelected) {
                label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245)); // Zebra
                label.setForeground(Color.BLACK);
            } else {
                label.setBackground(table.getSelectionBackground());
                label.setForeground(table.getSelectionForeground());
            }

            return label;
        }
    });
    
  }
  
  
  
  
 public static void aplicarEstiloTablaBusqueda(JTable tabla) {
    tabla.setRowHeight(22);
    tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    tabla.setGridColor(new Color(220, 220, 220));
    tabla.setShowGrid(true);
    tabla.setBackground(Color.WHITE);
    tabla.setSelectionBackground(new Color(70, 100, 150));
    tabla.setSelectionForeground(Color.WHITE);
    tabla.setIntercellSpacing(new Dimension(0, 0));

    JTableHeader header = tabla.getTableHeader();
    header.setPreferredSize(new Dimension(100, 25));
    header.setReorderingAllowed(false);
    header.setFont(new Font("Segoe UI", Font.BOLD, 13));

    // ✅ Renderizador personalizado para que SÍ tome color
    DefaultTableCellRenderer rendererCabecera = new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            JLabel label = new JLabel(value.toString());
            label.setOpaque(true);
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(Color.WHITE);
            label.setBackground(new Color(25, 80, 170)); // Azul brillante
            label.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 4)); // Padding interno
            label.setHorizontalAlignment(SwingConstants.LEFT);
            return label;
        }
    };

    // 🔁 Aplicar renderizador a cada columna del header
    TableColumnModel columnModel = header.getColumnModel();
    for (int i = 0; i < columnModel.getColumnCount(); i++) {
        columnModel.getColumn(i).setHeaderRenderer(rendererCabecera);
    }

    // 🧱 Celdas cuerpo: zebra
    tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        Font fuente = new Font("Segoe UI", Font.PLAIN, 12);
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            JLabel label = new JLabel(value != null ? value.toString() : "");
            label.setOpaque(true);
            label.setFont(fuente);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
            if (!isSelected) {
                label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                label.setForeground(Color.BLACK);
            } else {
                label.setBackground(table.getSelectionBackground());
                label.setForeground(table.getSelectionForeground());
            }
            return label;
        }
    });

    // 📐 Ajuste de ancho para cabeceras completas
    TableColumnModel colModel = tabla.getColumnModel();
    FontMetrics fm = header.getFontMetrics(header.getFont());
    for (int i = 0; i < colModel.getColumnCount(); i++) {
        TableColumn col = colModel.getColumn(i);
        String headerText = col.getHeaderValue().toString();
        int headerWidth = fm.stringWidth(headerText) + 24;
        col.setPreferredWidth(headerWidth);
    }
}
 
 
 
 
 
 
 public static void aplicarEstiloTablaResumen(JTable tabla) {
    tabla.setRowHeight(22);
    tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    tabla.setGridColor(new Color(220, 220, 220));
    tabla.setShowGrid(true);
    tabla.setBackground(Color.WHITE);
    tabla.setSelectionBackground(new Color(70, 100, 150));
    tabla.setSelectionForeground(Color.WHITE);
    tabla.setIntercellSpacing(new Dimension(0, 0));

    JTableHeader header = tabla.getTableHeader();
    header.setPreferredSize(new Dimension(100, 25));
    header.setReorderingAllowed(false);
    header.setFont(new Font("Segoe UI", Font.BOLD, 13));

    // Renderizador de cabecera personalizado
    DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            JLabel label = new JLabel(value.toString());
            label.setOpaque(true);
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(Color.WHITE);
            label.setBackground(new Color(25, 80, 170)); // azul fuerte
            label.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 4));
            label.setHorizontalAlignment(SwingConstants.CENTER); // Centrar el texto
            return label;
        }
    };

    // Aplicar el renderizador a cada columna de la cabecera
    TableColumnModel columnModel = tabla.getColumnModel();
    for (int i = 0; i < columnModel.getColumnCount(); i++) {
        columnModel.getColumn(i).setHeaderRenderer(headerRenderer);
    }

    // Estilo zebra para las filas del cuerpo
    tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        Font fuente = new Font("Segoe UI", Font.PLAIN, 12);

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = new JLabel(value != null ? value.toString() : "");
            label.setOpaque(true);
            label.setFont(fuente);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
            if (!isSelected) {
                label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                label.setForeground(Color.BLACK);
            } else {
                label.setBackground(table.getSelectionBackground());
                label.setForeground(table.getSelectionForeground());
            }
            return label;
        }
    });

    // Autoajustar ancho por cabeceras
    FontMetrics fm = header.getFontMetrics(header.getFont());
    for (int i = 0; i < columnModel.getColumnCount(); i++) {
        TableColumn col = columnModel.getColumn(i);
        String texto = col.getHeaderValue().toString();
        int ancho = fm.stringWidth(texto) + 24;
        col.setPreferredWidth(ancho);
    }
}
    
}