package org.example.soutenancesservices.dto;




import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * DTO pour recevoir une proposition de jury.
 */
public class JuryProposalDTO {

    @NotNull
    private Long defenseRequestId;

    @NotEmpty(message = "La liste des membres du jury ne peut pas être vide.")
    @Valid // Valide chaque objet dans la liste
    private List<JuryMemberProposalDTO> members;


    public JuryProposalDTO() {}

    public static class JuryMemberProposalDTO {
        @NotNull
        private String name;

        @NotNull
        private org.example.soutenancesservices.enums.JuryRole role;


        public JuryMemberProposalDTO() {}

    }
}
