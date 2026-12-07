// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/** I due segni del tris. */
public enum Segno {
    X, O;

    /** L'altro segno: O per X, X per O. */
    public Segno altro() {
        return this == X ? O : X;
    }
}
