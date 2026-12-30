package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.StandardParcel;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {
    private ParcelBox<StandardParcel> parcelBox;

    @BeforeEach
    public void beforeEach() {
        parcelBox = new ParcelBox<>(10);
    }

    @Test
    public void shouldAddParcelWhenWeightIsWithinLimit() {
        parcelBox.addParcel(new StandardParcel("Одежда", 7, "Минск", 1));

        assertEquals(1, parcelBox.getAllParcels().size());
    }

    @Test
    public void shouldAddParcelWhenWeightEqualsMaxLimit() {
        parcelBox.addParcel(new StandardParcel("Посылка 1", 6, "Минск", 1));
        parcelBox.addParcel(new StandardParcel("Посылка 2", 4, "Минск", 1));

        assertEquals(2, parcelBox.getAllParcels().size());
    }

    @Test
    public void shouldNotAddParcelWhenWeightExceedsMaxLimit() {
        parcelBox.addParcel(new StandardParcel("Тяжёлая посылка", 8, "Минск", 1));
        StandardParcel extraParcel = new StandardParcel("Лишняя посылка", 3, "Минск", 1);
        parcelBox.addParcel(extraParcel);

        assertEquals(1, parcelBox.getAllParcels().size());
    }
}
