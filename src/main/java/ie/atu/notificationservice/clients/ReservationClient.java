package ie.atu.notificationservice.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="res")
public class ReservationClient {

    @GetMapping("/{id}")
    Reservation getReservation(@PathVariable Long id);
}
