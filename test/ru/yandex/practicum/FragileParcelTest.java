package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.FragileParcel;

import static org.junit.jupiter.api.Assertions.*;

class FragileParcelTest {

    @Test
    public void shouldCalculateFragileParcelCost() {
        FragileParcel parcel = new FragileParcel("Ваза", 3, "Минск", 1);
        assertEquals(12, parcel.calculateDeliveryCost());
    }
}