package com.calendar.booking;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MicrosoftTeamsMeetService implements MeetService {
    private final String meetingUrl;

    public MicrosoftTeamsMeetService(@Value("${microsoft.teams.meeting-url:}") String meetingUrl) {
        this.meetingUrl = meetingUrl;
    }

    @Override
    public MeetEvent createMeeting(BookingRequest request) {
        String id = UUID.randomUUID().toString();
        String url = meetingUrl.isBlank()
            ? "https://teams.microsoft.com/l/meeting/new?subject=Consultation"
            : meetingUrl;
        return new MeetEvent(id, url);
    }
}
