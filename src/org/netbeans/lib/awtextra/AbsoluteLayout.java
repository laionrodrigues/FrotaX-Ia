package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Layout de posicionamento absoluto usado pelas telas geradas pelo NetBeans.
 * Implementação própria e mínima, compatível com o AbsoluteLayout original,
 * para que o projeto compile sem depender da biblioteca do NetBeans.
 */
public class AbsoluteLayout implements LayoutManager2, Serializable {
    private final Map<Component, AbsoluteConstraints> constraints = new HashMap<>();

    @Override
    public void addLayoutComponent(String name, Component comp) {
        throw new IllegalArgumentException("Use AbsoluteConstraints para adicionar componentes.");
    }

    @Override
    public void addLayoutComponent(Component comp, Object constr) {
        if (!(constr instanceof AbsoluteConstraints)) {
            throw new IllegalArgumentException("A restrição deve ser um AbsoluteConstraints.");
        }
        constraints.put(comp, (AbsoluteConstraints) constr);
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraints.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return calcularTamanho(parent, true);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return calcularTamanho(parent, false);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public void layoutContainer(Container parent) {
        for (Component comp : parent.getComponents()) {
            AbsoluteConstraints c = constraints.get(comp);
            if (c == null) {
                continue;
            }
            Dimension preferido = comp.getPreferredSize();
            int largura = c.width == -1 ? preferido.width : c.width;
            int altura = c.height == -1 ? preferido.height : c.height;
            comp.setBounds(c.x, c.y, largura, altura);
        }
    }

    @Override
    public float getLayoutAlignmentX(Container target) {
        return 0f;
    }

    @Override
    public float getLayoutAlignmentY(Container target) {
        return 0f;
    }

    @Override
    public void invalidateLayout(Container target) {
        // Nada em cache para invalidar.
    }

    private Dimension calcularTamanho(Container parent, boolean preferido) {
        int largura = 0;
        int altura = 0;
        for (Component comp : parent.getComponents()) {
            AbsoluteConstraints c = constraints.get(comp);
            if (c == null) {
                continue;
            }
            Dimension tamanho = preferido ? comp.getPreferredSize() : comp.getMinimumSize();
            int w = c.width == -1 ? tamanho.width : c.width;
            int h = c.height == -1 ? tamanho.height : c.height;
            largura = Math.max(largura, c.x + w);
            altura = Math.max(altura, c.y + h);
        }
        Insets insets = parent.getInsets();
        return new Dimension(largura + insets.left + insets.right, altura + insets.top + insets.bottom);
    }
}
