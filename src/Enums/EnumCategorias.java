/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Enums;

/**
 *
 * @author usuario
 */
public enum EnumCategorias {
    INSULATED_TERMINALS("INSULATED TERMINALS"),
    CABLE_TIES("CABLE TIES"),
    NYLON_CABLE_GLAND("NYLON CABLE GLAND"),
    BRASS_CABLE_GLAND("BRASS CABLE GLAND"),
    PE_BLACK_CORRUGATE_FLEXIBLE("PE BLACK CORRUGATE FLEXIBLE(SPLIT MODEL)");
    
    private final String valor;

    private EnumCategorias(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
