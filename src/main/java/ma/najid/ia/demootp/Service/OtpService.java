package ma.najid.ia.demootp.Service;

import lombok.RequiredArgsConstructor;
import ma.najid.ia.demootp.Enum.OtpType;
import ma.najid.ia.demootp.Model.Otp;
import ma.najid.ia.demootp.Model.User;
import ma.najid.ia.demootp.Repo.OtpRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {

    private static final int OTP_LENGTH = 6;
    private static final int OTP_EXPIRATION_MINUTES = 5;

    private final OtpRepository otpRepository;

    public String generateOtp() {
        Random random = new Random();
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < OTP_LENGTH; i++) {
            otp.append(random.nextInt(10));
        }

        return otp.toString();
    }

    public Otp createOtp(User user, OtpType type) {
        // Clean up expired OTPs for this user
        cleanUpExpiredOtps(user.getId());

        // Generate and save new OTP
        String code = generateOtp();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiresAt = now.plusMinutes(OTP_EXPIRATION_MINUTES);

        Otp otp = new Otp();
        otp.setCode(code);
        otp.setCreatedAt(now);
        otp.setExpiresAt(expiresAt);
        otp.setVerified(false);
        otp.setType(type);
        otp.setUser(user);

        return otpRepository.save(otp);
    }

    public boolean validateOtp(User user, String code, OtpType type) {
        List<Otp> otps = otpRepository.findByUser_IdAndTypeAndVerifiedIsFalseOrderByCreatedAtDesc(user.getId(), type);

        if (otps.isEmpty()) {
            return false; // No unverified OTPs found
        }

        Otp latestOtp = otps.get(0);

        if (latestOtp.getExpiresAt().isBefore(LocalDateTime.now())) {
            return false; // OTP has expired
        }

        if (!latestOtp.getCode().equals(code)) {
            return false; // Invalid OTP code
        }

        latestOtp.setVerified(true);
        otpRepository.save(latestOtp);

        return true;
    }

    private void cleanUpExpiredOtps(Long userId) {
        LocalDateTime now = LocalDateTime.now();
        List<Otp> expiredOtps = otpRepository.findByUser_IdAndVerifiedIsFalseAndExpiresAtBefore(userId, now);
        otpRepository.deleteAll(expiredOtps);
    }
}
