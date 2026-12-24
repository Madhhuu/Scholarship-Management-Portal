package com.scholarship.day41;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ScholarshipApplicationServiceTest {

    @Mock
    private ApplicationRepository applicationRepository;

    @Mock
    private NotificationSender notificationSender;

    @InjectMocks
    private ScholarshipApplicationService applicationService;

    @Test
    void submitApplication_success_savesApplicationAndSendsNotification() {
        // Arrange
        Long studentId = 101L;
        Long schemeId = 501L;
        Application saved = new Application(studentId, schemeId, "SUBMITTED");
        when(applicationRepository.existsByStudentIdAndSchemeId(studentId, schemeId))
                .thenReturn(false);
        when(applicationRepository.save(any(Application.class))).thenReturn(saved);

        // Act
        Application result = applicationService.submitApplication(studentId, schemeId);

        // Assert result
        assertNotNull(result);
        assertEquals("SUBMITTED", result.getStatus());

        // Capture and inspect the entity sent to save(...)
        ArgumentCaptor<Application> captor = ArgumentCaptor.forClass(Application.class);
        verify(applicationRepository, times(1)).save(captor.capture());

        Application captured = captor.getValue();
        assertEquals(studentId, captured.getStudentId());
        assertEquals(schemeId, captured.getSchemeId());
        assertEquals("SUBMITTED", captured.getStatus());

        // Verify interactions
        verify(applicationRepository, times(1))
                .existsByStudentIdAndSchemeId(studentId, schemeId);
        verify(notificationSender, times(1))
                .sendApplicationSubmitted(studentId, schemeId);
        verifyNoMoreInteractions(notificationSender);
    }

    @Test
    void submitApplication_duplicate_throwsExceptionAndDoesNotSaveOrNotify() {
        // Arrange
        Long studentId = 101L;
        Long schemeId = 501L;
        when(applicationRepository.existsByStudentIdAndSchemeId(studentId, schemeId))
                .thenReturn(true);

        // Act + Assert
        assertThrows(DuplicateApplicationException.class,
                () -> applicationService.submitApplication(studentId, schemeId));

        verify(applicationRepository, never()).save(any(Application.class));
        verify(notificationSender, never()).sendApplicationSubmitted(anyLong(), anyLong());
    }

    @Test
    void submitApplication_repositoryFailure_propagatesExceptionAndDoesNotNotify() {
        // Arrange
        Long studentId = 101L;
        Long schemeId = 501L;
        when(applicationRepository.existsByStudentIdAndSchemeId(studentId, schemeId))
                .thenReturn(false);
        when(applicationRepository.save(any(Application.class)))
                .thenThrow(new IllegalStateException("Repository unavailable"));

        // Act + Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> applicationService.submitApplication(studentId, schemeId));

        assertEquals("Repository unavailable", exception.getMessage());
        verify(applicationRepository, times(1)).save(any(Application.class));
        verify(notificationSender, never()).sendApplicationSubmitted(anyLong(), anyLong());
    }

    @Test
    void submitApplication_bdd_success_usesGivenAndThen() {
        // BDDMockito style: given = arrange, when = act, then = verify
        Long studentId = 202L;
        Long schemeId = 602L;
        Application saved = new Application(studentId, schemeId, "SUBMITTED");

        given(applicationRepository.existsByStudentIdAndSchemeId(studentId, schemeId))
                .willReturn(false);
        given(applicationRepository.save(any(Application.class))).willReturn(saved);

        Application result = applicationService.submitApplication(studentId, schemeId);

        assertEquals("SUBMITTED", result.getStatus());
        then(applicationRepository).should(times(1)).save(any(Application.class));
        then(notificationSender).should(times(1))
                .sendApplicationSubmitted(studentId, schemeId);
    }
}
