package backend.polgs.LocalFix.service;

import backend.polgs.LocalFix.model.PersonalLocationResponse;

public interface PersonalLocationService {

    PersonalLocationResponse getPersonalLocationByUserId(Long userId);
    
}
