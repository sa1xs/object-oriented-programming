package object_oriented_programming.practice_formas05.bl.entities;

import java.util.Objects;

/** Conserva la identidad de una fila junto con su entidad geometrica. */
public final class RegistroForma<T extends Forma> {
    private final long id;
    private final T forma;

    public RegistroForma(long id, T forma) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        this.id = id;
        this.forma = Objects.requireNonNull(forma);
    }

    public long getId() { return id; }
    public T getForma() { return forma; }
}
