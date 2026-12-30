package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.StandardParcel;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StandardParcelTest {

    @Test
    public void shouldCalculateStandardParcelCost() {
        StandardParcel parcel = new StandardParcel("Книги", 5, "Минск", 1);
        assertEquals(10, parcel.calculateDeliveryCost());
    }
}
