package com.example.Nfx.Servieces;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class LoveIdService {

    public String generateLoveId() {
        return "LOVE-" + (100000 + new Random().nextInt(900000));
    }
}