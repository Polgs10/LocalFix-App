package backend.polgs.LocalFix.service.impl;

import org.springframework.stereotype.Service;

import backend.polgs.LocalFix.domain.entity.PersonalLocationEntity;
import backend.polgs.LocalFix.domain.repository.PersonalLocationRepository;
import backend.polgs.LocalFix.model.PersonalLocationResponse;
import backend.polgs.LocalFix.service.PersonalLocationService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonalLocationServiceImpl implements PersonalLocationService {

    private final PersonalLocationRepository personalLocationRepository;


    @Override
    public PersonalLocationResponse getPersonalLocationByUserId(Long userId) {
        PersonalLocationEntity personalLocation = personalLocationRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Personal location not found for user ID: " + userId));

        PersonalLocationResponse response = new PersonalLocationResponse();
        response.setId(personalLocation.getId());
        response.setAddress(personalLocation.getAddress());
        response.setCity(personalLocation.getCity());
        response.setPostalCode(personalLocation.getPostalCode());
        response.setCountry(personalLocation.getCountry());
        response.setProvince(personalLocation.getProvince());
                
        return response;
    }

}
