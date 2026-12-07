// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/**
 * Una mossa dell'Ultimate Tris: rigaGrande e colonnaGrande dicono il tris piccolo, riga e colonna
 * la casella dentro il tris piccolo; tutti da 0 a 2, dall'alto e da sinistra.
 */
public record Mossa(int rigaGrande, int colonnaGrande, int riga, int colonna) {
}
