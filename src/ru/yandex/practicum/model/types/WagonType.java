package ru.yandex.practicum.model.types;

/**
 * Типы вагонов, используемые на сортировочной станции.
 * Код типа - это буква, которой заканчивается номер вагона.
 * <p>
 * П - пустой
 * Г - грузовой
 * Л - пассажирский
 * О - опасные грузы
 */
public enum WagonType {
    EMPTY('П'),
    FREIGHT('Г'),
    PASSENGER('Л'),
    DANGEROUS('О');

    private final char code;

    WagonType(char code) {
        this.code = code;
    }

    public char getCode() {
        return code;
    }

    /**
     * Преобразует букву типа вагона в соответствующее значение enum.
     */
    public static WagonType fromCode(char code) {
        for (WagonType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Неизвестный тип вагона: " + code);
    }
}
