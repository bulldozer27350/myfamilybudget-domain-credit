package com.moe.myfamilybudget.domain.credit.core.persistence;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.moe.myfamilybudget.domain.credit.calculation.LoanAdviceParameters;
import com.moe.myfamilybudget.infra.jpa.workspace.MissingWorkspaceContextException;
import com.moe.myfamilybudget.infra.jpa.workspace.WorkspaceContext;

class JpaLoanAdviceSettingsStoreTest {

    private static final UUID WORKSPACE_ID = UUID.fromString("22222222-2222-2222-2222-222222222222");

    private LoanAdviceSettingsRepository repository;
    private ObjectMapper objectMapper;
    private JpaLoanAdviceSettingsStore store;

    @BeforeEach
    void setUp() {
        repository = mock(LoanAdviceSettingsRepository.class);
        objectMapper = new ObjectMapper();
        store = new JpaLoanAdviceSettingsStore(repository, objectMapper);
    }

    @Test
    @DisplayName("load() retourne vide quand aucune ligne n'est enregistrée pour le Workspace")
    void loadEmpty() {
        when(repository.findByWorkspaceId(WORKSPACE_ID)).thenReturn(Optional.empty());

        WorkspaceContext.runInWorkspace(WORKSPACE_ID, () ->
                assertThat(store.load()).isEmpty());
    }

    @Test
    @DisplayName("load() reconstruit les paramètres enregistrés pour le Workspace courant")
    void loadExisting() {
        LoanAdviceParameters params = LoanAdviceParameters.defaults(new BigDecimal("0.035"));
        String json = LoanAdviceSettingsCodec.toJson(params, objectMapper);
        when(repository.findByWorkspaceId(WORKSPACE_ID))
                .thenReturn(Optional.of(new LoanAdviceSettingsEntity(WORKSPACE_ID.toString(), json, Instant.now())));

        WorkspaceContext.runInWorkspace(WORKSPACE_ID, () ->
                assertThat(store.load()).contains(params));
    }

    @Test
    @DisplayName("load() retourne vide et logge un avertissement sur un payload corrompu")
    void loadCorrupted() {
        when(repository.findByWorkspaceId(WORKSPACE_ID))
                .thenReturn(Optional.of(new LoanAdviceSettingsEntity(WORKSPACE_ID.toString(), "not json", Instant.now())));

        WorkspaceContext.runInWorkspace(WORKSPACE_ID, () ->
                assertThat(store.load()).isEmpty());
    }

    @Test
    @DisplayName("save() persiste une entité LoanAdviceSettingsEntity scopée par Workspace")
    void save() {
        LoanAdviceParameters params = LoanAdviceParameters.defaults(new BigDecimal("0.035"));
        WorkspaceContext.runInWorkspace(WORKSPACE_ID, () -> store.save(params));

        ArgumentCaptor<LoanAdviceSettingsEntity> captor = ArgumentCaptor.forClass(LoanAdviceSettingsEntity.class);
        verify(repository).save(captor.capture());
        assertThat(captor.getValue().getId()).isEqualTo(WORKSPACE_ID.toString());
        assertThat(captor.getValue().getWorkspaceId()).isEqualTo(WORKSPACE_ID);
        assertThat(captor.getValue().getPayloadJson()).contains("0.035");
        assertThat(captor.getValue().getUpdatedAt()).isNotNull();
    }

    @Test
    @DisplayName("échoue immédiatement sans WorkspaceContext")
    void failsFastWithoutWorkspaceContext() {
        assertThatThrownBy(store::load).isInstanceOf(MissingWorkspaceContextException.class);
    }
}
