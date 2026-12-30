package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelTest {

    @Test
    public void shouldCalculatePerishableParcelCost() {
        PerishableParcel parcel = new PerishableParcel("Молоко", 4, "Минск", 1, 3);
        assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldReturnFalseWhenParcelIsNotExpired() {
        PerishableParcel parcel = new PerishableParcel("Йогурт", 2, "Минск", 10, 5);
        assertFalse(parcel.isExpired(14));
    }

    @Test
    public void shouldReturnFalseOnExactExpirationDay() {
        PerishableParcel parcel = new PerishableParcel("Йогурт", 2, "Минск", 10, 5);
        assertFalse(parcel.isExpired(15));
    }

    @Test
    public void shouldReturnTrueWhenParcelIsExpired() {
        PerishableParcel parcel = new PerishableParcel("Йогурт", 2, "Минск", 10, 5);
        assertTrue(parcel.isExpired(16));
    }
}
