package com.example.demo.services;

import com.example.demo.domain.exceptions.LocationNotFoundException;

public interface LocationService {

    byte[] getAreaGif(short locationHex) throws LocationNotFoundException;
}
