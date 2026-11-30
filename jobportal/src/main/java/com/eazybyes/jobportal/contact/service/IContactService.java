package com.eazybyes.jobportal.contact.service;

import com.eazybyes.jobportal.dto.ContactRequestDto;

public interface IContactService {
    boolean saveContact(ContactRequestDto contactRequestDto);
}
