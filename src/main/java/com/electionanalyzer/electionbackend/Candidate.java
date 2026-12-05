package com.electionanalyzer.electionbackend;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String party;

    @Column(name = "party_code", length = 10)
    private String partyCode;

    @Column(nullable = false, length = 100)
    private String constituency;

    private Integer age;

    private String education;

    @Column(name = "assets_lakhs", precision = 12, scale = 2)
    private BigDecimal assetsLakhs;

    @Column(name = "liabilities_lakhs", precision = 12, scale = 2)
    private BigDecimal liabilitiesLakhs;

    @Column(name = "criminal_cases")
    private Integer criminalCases = 0;

    @Column(name = "votes_received")
    private Integer votesReceived = 0;

    @Column(name = "vote_share", precision = 5, scale = 2)
    private BigDecimal voteShare;

    @Column(name = "win_margin")
    private Integer winMargin = 0;

    @Column(name = "elections_participated")
    private Integer electionsParticipated = 0;

    private Integer wins = 0;

    @Column(name = "turnout_percentage", precision = 5, scale = 2)
    private BigDecimal turnoutPercentage;

    @Column(name = "movable_assets_lakhs", precision = 12, scale = 2)
    private BigDecimal movableAssetsLakhs;

    @Column(name = "immovable_assets_lakhs", precision = 12, scale = 2)
    private BigDecimal immovableAssetsLakhs;

    @Column(name = "relation_name", length = 100)
    private String relationName;

    @Column(name = "self_income_source", length = 200)
    private String selfIncomeSource;

    @Column(name = "spouse_income_source", length = 200)
    private String spouseIncomeSource;

    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Candidate() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getParty() {
        return party;
    }

    public String getPartyCode() {
        return partyCode;
    }

    public String getConstituency() {
        return constituency;
    }

    public Integer getAge() {
        return age;
    }

    public String getEducation() {
        return education;
    }

    public BigDecimal getAssetsLakhs() {
        return assetsLakhs;
    }

    public BigDecimal getLiabilitiesLakhs() {
        return liabilitiesLakhs;
    }

    public Integer getCriminalCases() {
        return criminalCases;
    }

    public Integer getVotesReceived() {
        return votesReceived;
    }

    public BigDecimal getVoteShare() {
        return voteShare;
    }

    public Integer getWinMargin() {
        return winMargin;
    }

    public Integer getElectionsParticipated() {
        return electionsParticipated;
    }

    public Integer getWins() {
        return wins;
    }

    public BigDecimal getTurnoutPercentage() {
        return turnoutPercentage;
    }

    public BigDecimal getMovableAssetsLakhs() {
        return movableAssetsLakhs;
    }

    public BigDecimal getImmovableAssetsLakhs() {
        return immovableAssetsLakhs;
    }

    public String getRelationName() {
        return relationName;
    }

    public String getSelfIncomeSource() {
        return selfIncomeSource;
    }

    public String getSpouseIncomeSource() {
        return spouseIncomeSource;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
