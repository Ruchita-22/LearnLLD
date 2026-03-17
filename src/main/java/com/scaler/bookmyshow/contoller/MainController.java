package com.scaler.bookmyshow.contoller;

import com.scaler.bookmyshow.dto.ShowResponseDTO;
import com.scaler.bookmyshow.dto.ShowSeatResponseDTO;
import com.scaler.bookmyshow.dto.TicketResponseDTO;
import com.scaler.bookmyshow.models.Region;
import com.scaler.bookmyshow.models.User;
import com.scaler.bookmyshow.service.InitService1;
import com.scaler.bookmyshow.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MainController {
    @Autowired
    private InitService1 initService1;
    @Autowired
    private MainService mainService;
    @GetMapping(value = "init")
    public ResponseEntity getInit(){
        Region region = initService1.createObject();
        User user = initService1.createUser("Ruchita", "ruchita22@gmail.com","admin@1234");
        return  ResponseEntity.ok(region);
    }
    @GetMapping("region/{regionId}/theatre/{theatreId}/movie/{movieId}/show")
    //region/1/theatre/1/movie/1/show
    public List<ShowResponseDTO> findAllShowOfMovie(@PathVariable("movieId") Long movieId ){
        List<ShowResponseDTO> showResponseDTOS = mainService.findAllShowOfMovie(movieId);
        return showResponseDTOS;
    }

    @GetMapping(value = "region/{regionId}/theatre/{theatreId}/movie/{movieId}/show/{showId}/showseat")
    //region/1/theatre/1/movie/1/show/1/showseat
    public List<ShowSeatResponseDTO> findAllShowSeatOfShow(@PathVariable("showId") Long showId){
        List<ShowSeatResponseDTO> showSeatResponseDTOS  = mainService.findAllShowSeatOfShow(showId);
        return showSeatResponseDTOS;
    }

    @GetMapping("user/{userId}/ticket")
    public List<TicketResponseDTO> showTicketOfUser(@PathVariable("userId") Long userId){
        return mainService.showTicketOfUser(userId);
    }


}
