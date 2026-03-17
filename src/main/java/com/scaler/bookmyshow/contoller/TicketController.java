package com.scaler.bookmyshow.contoller;

import com.scaler.bookmyshow.dto.TicketResponseDTO;
import com.scaler.bookmyshow.exception.ShowSeatNotAvailableException;
import com.rc.lld.bms.models.*;
import com.rc.lld.bms.service.*;
import com.scaler.bookmyshow.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @GetMapping(value = "region/{regionId}/theatre/{theatreId}/movie/{movieId}/show/{showId}/showseat/{showSeatId}/book")
    //region/1/theatre/1/movie/1/show/1/showseat
    public TicketResponseDTO bookTicket(@PathVariable("showId") Long showId, @PathVariable("showSeatId") Long showSeatId) throws ShowSeatNotAvailableException {
        List<Long> showseat = new ArrayList<>();
        showseat.add(showSeatId);
        long userID = 1L;
        TicketResponseDTO ticketResponseDTO = null;
        try {
            ticketResponseDTO = ticketService.bookTicket(userID,showId, showseat);
        }catch (ShowSeatNotAvailableException showSeatNotAvailableException){
            System.out.println("ShowSeatNotAvailableException : "+ showSeatNotAvailableException);
        }
        return ticketResponseDTO;
    }


}
