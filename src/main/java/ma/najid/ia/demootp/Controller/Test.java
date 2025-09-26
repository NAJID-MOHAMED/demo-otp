package ma.najid.ia.demootp.Controller;


import lombok.RequiredArgsConstructor;
import ma.najid.ia.demootp.Enum.OtpType;
import ma.najid.ia.demootp.Model.Otp;
import ma.najid.ia.demootp.Model.User;
import ma.najid.ia.demootp.Service.OtpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/t")
@RequiredArgsConstructor
public class Test {
     private  final OtpService otpService;
     @GetMapping("/g")
     public String   generatetest(){
         return otpService.generateOtp();
     }

    @GetMapping
    public ResponseEntity<Otp> createOtp(@RequestParam Long userId, @RequestParam OtpType otpType) {
        User user = new User();
        user.setId(userId); // Assuming userId is passed as a parameter
        Otp otp = otpService.createOtp(user, otpType);

        return ResponseEntity.ok(otp);
    }
}
