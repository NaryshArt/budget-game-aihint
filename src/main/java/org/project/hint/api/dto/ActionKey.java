package org.project.hint.api.dto;

// Сборка и разбор ключа хода вида "<kind>:<id>" (§4).
// Примеры: ACTION:12, PROGRAM:3, JOB:5.
// Числовые id из разных таблиц пересекаются — одного числа недостаточно.
// Flutter сравнивает ключ как строку — формат должен быть стабильным.
// Мусорный ключ (неверный формат, неизвестный kind) отвергается с исключением.
public final class ActionKey {

    public enum Kind { ACTION, PROGRAM, JOB }

    private final Kind kind;
    private final long id;

    private ActionKey(Kind kind, long id) {
        this.kind = kind;
        this.id = id;
    }

    public static ActionKey of(Kind kind, long id) {
        // TODO: реализовать
        throw new UnsupportedOperationException("TODO");
    }

    // Разбирает строку "<kind>:<id>"; бросает IllegalArgumentException при неверном формате
    public static ActionKey parse(String key) {
        // TODO: реализовать
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String toString() {
        return kind.name() + ":" + id;
    }

    public Kind getKind() { return kind; }
    public long getId()   { return id; }
}