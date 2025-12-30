package org.example.soutenancesservices.enums;


/**
 * Représente le statut d'un membre de jury dans le processus de soutenance.
 */
public enum JuryMemberStatus {
    /**
     * Le membre a été proposé par le directeur de thèse, en attente de validation.
     */
    PROPOSE,

    /**
     * Le membre a accepté de faire partie du jury (ou a été validé par l'administration).
     */
    ACCEPTE,

    /**
     * Le membre a refusé l'invitation ou a été refusé par l'administration.
     */
    REFUSE
}