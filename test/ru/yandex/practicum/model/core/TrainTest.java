package ru.yandex.practicum.model.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.model.types.WagonType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для модели Train:
 * проверяем соответствие HiddenWatchImpl.
 */
class TrainTest {

    private Train train;

    @BeforeEach
    void setUp() {
        train = new Train("0001");
    }

    @Test
    void testCannotAddWithoutLocomotive() {
        Wagon w = new Wagon("11111111", WagonType.FREIGHT);
        assertFalse(train.canAccept(w));
    }

    @Test
    void testFreightTrainAcceptsFreightAndEmpty() {
        train.setLocomotive(new Locomotive("ЭВЛ", 10));

        Wagon f1 = new Wagon("11111111", WagonType.FREIGHT);
        Wagon empty = new Wagon("22222222", WagonType.EMPTY);

        assertTrue(train.canAccept(f1));
        train.updateTypeIfNeeded(f1);
        train.addWagon(f1);

        assertTrue(train.canAccept(empty));
    }

    @Test
    void testPassengerTrainAcceptsOnlyPassenger() {
        train.setLocomotive(new Locomotive("ЭВЛ", 10));

        Wagon p = new Wagon("11111111", WagonType.PASSENGER);
        Wagon f = new Wagon("22222222", WagonType.FREIGHT);

        assertTrue(train.canAccept(p));
        train.updateTypeIfNeeded(p);
        train.addWagon(p);

        assertFalse(train.canAccept(f));
    }

    @Test
    void testPassengerWagonOnlyFirstIfTypeUndefined() {
        train.setLocomotive(new Locomotive("ЭВЛ", 10));

        Wagon p1 = new Wagon("11111111", WagonType.PASSENGER);
        Wagon p2 = new Wagon("22222222", WagonType.PASSENGER);

        assertTrue(train.canAccept(p1));
        train.addWagon(p1);
        train.updateTypeIfNeeded(p1);

        assertTrue(train.canAccept(p2)); // поезд уже PASSENGER
    }

    @Test
    void testCannotExceedMaxWagons() {
        train.setLocomotive(new Locomotive("ДЛ", 1));

        Wagon w1 = new Wagon("11111111", WagonType.FREIGHT);
        Wagon w2 = new Wagon("22222222", WagonType.FREIGHT);

        assertTrue(train.canAccept(w1));
        train.addWagon(w1);
        train.updateTypeIfNeeded(w1);

        assertFalse(train.canAccept(w2));
    }
}
