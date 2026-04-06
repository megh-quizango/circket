package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Fixture {

    @SerializedName("AwayTeam")
    @Expose
    private AwayTeam awayTeam;

    @SerializedName("AwayTeamId")
    @Expose
    private Integer awayTeamId;

    @SerializedName("Competition")
    @Expose
    private Competition competition;

    @SerializedName("CompetitionId")
    @Expose
    private Integer competitionId;

    @SerializedName("EndDateTime")
    @Expose
    private String endDateTime;

    @SerializedName("FanHashTag")
    @Expose
    private String fanHashTag;

    @SerializedName("FanSocialEventId")
    @Expose
    private String fanSocialEventId;

    @SerializedName("Featured")
    @Expose
    private Boolean featured;

    @SerializedName("GameStatus")
    @Expose
    private String gameStatus;

    @SerializedName("GameStatusId")
    @Expose
    private String gameStatusId;

    @SerializedName("GameType")
    @Expose
    private String gameType;

    @SerializedName("GameTypeId")
    @Expose
    private Integer gameTypeId;

    @SerializedName("GamedayStatus")
    @Expose
    private String gamedayStatus;

    @SerializedName("HomeTeam")
    @Expose
    private HomeTeam homeTeam;

    @SerializedName("HomeTeamId")
    @Expose
    private Integer homeTeamId;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("IsCompleted")
    @Expose
    private Boolean isCompleted;

    @SerializedName("IsDuckworthLewis")
    @Expose
    private Boolean isDuckworthLewis;

    @SerializedName("IsEnableGameday")
    @Expose
    private Boolean isEnableGameday;

    @SerializedName("IsInProgress")
    @Expose
    private Boolean isInProgress;

    @SerializedName("IsLive")
    @Expose
    private Boolean isLive;

    @SerializedName("IsPublished")
    @Expose
    private Boolean isPublished;

    @SerializedName("IsVideoReplays")
    @Expose
    private Boolean isVideoReplays;

    @SerializedName("IsWomensMatch")
    @Expose
    private Boolean isWomensMatch;

    @SerializedName("LegacyFixtureId")
    @Expose
    private Integer legacyFixtureId;

    @SerializedName("MatchDay")
    @Expose
    private Integer matchDay;

    @SerializedName("MatchDayHomePageImageUrl")
    @Expose
    private String matchDayHomePageImageUrl;

    @SerializedName("MoreInfoUrl")
    @Expose
    private String moreInfoUrl;

    @SerializedName("Name")
    @Expose
    private String name;

    @SerializedName("NumberOfDays")
    @Expose
    private Integer numberOfDays;

    @SerializedName("Order")
    @Expose
    private Integer order;

    @SerializedName("OversRemaining")
    @Expose
    private String oversRemaining;

    @SerializedName("ResultText")
    @Expose
    private String resultText;

    @SerializedName("ResultType")
    @Expose
    private String resultType;

    @SerializedName("ResultTypeId")
    @Expose
    private String resultTypeId;

    @SerializedName("SocialEventId")
    @Expose
    private String socialEventId;

    @SerializedName("StartDateTime")
    @Expose
    private String startDateTime;

    @SerializedName("TicketUrl")
    @Expose
    private String ticketUrl;

    @SerializedName("TossDecision")
    @Expose
    private String tossDecision;

    @SerializedName("TossResult")
    @Expose
    private String tossResult;

    @SerializedName("TotalOvers")
    @Expose
    private String totalOvers;

    @SerializedName("TuneIn")
    @Expose
    private Boolean tuneIn;

    @SerializedName("TwitterHandle")
    @Expose
    private String twitterHandle;

    @SerializedName("Venue")
    @Expose
    private Venue venue;

    @SerializedName("VenueId")
    @Expose
    private Integer venueId;

    @SerializedName("WinType")
    @Expose
    private String winType;

    @SerializedName("WinTypeId")
    @Expose
    private String winTypeId;

    @SerializedName("WinningMargin")
    @Expose
    private Integer winningMargin;

    @SerializedName("Channels")
    @Expose
    private ArrayList<Channel> channels = null;

    @SerializedName("Innings")
    @Expose
    private ArrayList<Inning> innings = null;

    @SerializedName("Officials")
    @Expose
    private ArrayList<Official> officials = null;

    public AwayTeam getAwayTeam() {
        return this.awayTeam;
    }

    public Integer getAwayTeamId() {
        return this.awayTeamId;
    }

    public ArrayList<Channel> getChannels() {
        return this.channels;
    }

    public Competition getCompetition() {
        return this.competition;
    }

    public Integer getCompetitionId() {
        return this.competitionId;
    }

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public String getFanHashTag() {
        return this.fanHashTag;
    }

    public String getFanSocialEventId() {
        return this.fanSocialEventId;
    }

    public Boolean getFeatured() {
        return this.featured;
    }

    public String getGameStatus() {
        return this.gameStatus;
    }

    public String getGameStatusId() {
        return this.gameStatusId;
    }

    public String getGameType() {
        return this.gameType;
    }

    public Integer getGameTypeId() {
        return this.gameTypeId;
    }

    public String getGamedayStatus() {
        return this.gamedayStatus;
    }

    public HomeTeam getHomeTeam() {
        return this.homeTeam;
    }

    public Integer getHomeTeamId() {
        return this.homeTeamId;
    }

    public Integer getId() {
        return this.id;
    }

    public ArrayList<Inning> getInnings() {
        return this.innings;
    }

    public Boolean getIsCompleted() {
        return this.isCompleted;
    }

    public Boolean getIsDuckworthLewis() {
        return this.isDuckworthLewis;
    }

    public Boolean getIsEnableGameday() {
        return this.isEnableGameday;
    }

    public Boolean getIsInProgress() {
        return this.isInProgress;
    }

    public Boolean getIsLive() {
        return this.isLive;
    }

    public Boolean getIsPublished() {
        return this.isPublished;
    }

    public Boolean getIsVideoReplays() {
        return this.isVideoReplays;
    }

    public Boolean getIsWomensMatch() {
        return this.isWomensMatch;
    }

    public Integer getLegacyFixtureId() {
        return this.legacyFixtureId;
    }

    public Integer getMatchDay() {
        return this.matchDay;
    }

    public String getMatchDayHomePageImageUrl() {
        return this.matchDayHomePageImageUrl;
    }

    public String getMoreInfoUrl() {
        return this.moreInfoUrl;
    }

    public String getName() {
        return this.name;
    }

    public Integer getNumberOfDays() {
        return this.numberOfDays;
    }

    public ArrayList<Official> getOfficials() {
        return this.officials;
    }

    public Integer getOrder() {
        return this.order;
    }

    public String getOversRemaining() {
        return this.oversRemaining;
    }

    public String getResultText() {
        return this.resultText;
    }

    public String getResultType() {
        return this.resultType;
    }

    public String getResultTypeId() {
        return this.resultTypeId;
    }

    public String getSocialEventId() {
        return this.socialEventId;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public String getTicketUrl() {
        return this.ticketUrl;
    }

    public String getTossDecision() {
        return this.tossDecision;
    }

    public String getTossResult() {
        return this.tossResult;
    }

    public String getTotalOvers() {
        return this.totalOvers;
    }

    public Boolean getTuneIn() {
        return this.tuneIn;
    }

    public String getTwitterHandle() {
        return this.twitterHandle;
    }

    public Venue getVenue() {
        return this.venue;
    }

    public Integer getVenueId() {
        return this.venueId;
    }

    public String getWinType() {
        return this.winType;
    }

    public String getWinTypeId() {
        return this.winTypeId;
    }

    public Integer getWinningMargin() {
        return this.winningMargin;
    }

    public void setAwayTeam(AwayTeam awayTeam) {
        this.awayTeam = awayTeam;
    }

    public void setAwayTeamId(Integer num) {
        this.awayTeamId = num;
    }

    public void setChannels(ArrayList<Channel> arrayList) {
        this.channels = arrayList;
    }

    public void setCompetition(Competition competition) {
        this.competition = competition;
    }

    public void setCompetitionId(Integer num) {
        this.competitionId = num;
    }

    public void setEndDateTime(String str) {
        this.endDateTime = str;
    }

    public void setFanHashTag(String str) {
        this.fanHashTag = str;
    }

    public void setFanSocialEventId(String str) {
        this.fanSocialEventId = str;
    }

    public void setFeatured(Boolean bool) {
        this.featured = bool;
    }

    public void setGameStatus(String str) {
        this.gameStatus = str;
    }

    public void setGameStatusId(String str) {
        this.gameStatusId = str;
    }

    public void setGameType(String str) {
        this.gameType = str;
    }

    public void setGameTypeId(Integer num) {
        this.gameTypeId = num;
    }

    public void setGamedayStatus(String str) {
        this.gamedayStatus = str;
    }

    public void setHomeTeam(HomeTeam homeTeam) {
        this.homeTeam = homeTeam;
    }

    public void setHomeTeamId(Integer num) {
        this.homeTeamId = num;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setInnings(ArrayList<Inning> arrayList) {
        this.innings = arrayList;
    }

    public void setIsCompleted(Boolean bool) {
        this.isCompleted = bool;
    }

    public void setIsDuckworthLewis(Boolean bool) {
        this.isDuckworthLewis = bool;
    }

    public void setIsEnableGameday(Boolean bool) {
        this.isEnableGameday = bool;
    }

    public void setIsInProgress(Boolean bool) {
        this.isInProgress = bool;
    }

    public void setIsLive(Boolean bool) {
        this.isLive = bool;
    }

    public void setIsPublished(Boolean bool) {
        this.isPublished = bool;
    }

    public void setIsVideoReplays(Boolean bool) {
        this.isVideoReplays = bool;
    }

    public void setIsWomensMatch(Boolean bool) {
        this.isWomensMatch = bool;
    }

    public void setLegacyFixtureId(Integer num) {
        this.legacyFixtureId = num;
    }

    public void setMatchDay(Integer num) {
        this.matchDay = num;
    }

    public void setMatchDayHomePageImageUrl(String str) {
        this.matchDayHomePageImageUrl = str;
    }

    public void setMoreInfoUrl(String str) {
        this.moreInfoUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumberOfDays(Integer num) {
        this.numberOfDays = num;
    }

    public void setOfficials(ArrayList<Official> arrayList) {
        this.officials = arrayList;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setOversRemaining(String str) {
        this.oversRemaining = str;
    }

    public void setResultText(String str) {
        this.resultText = str;
    }

    public void setResultType(String str) {
        this.resultType = str;
    }

    public void setResultTypeId(String str) {
        this.resultTypeId = str;
    }

    public void setSocialEventId(String str) {
        this.socialEventId = str;
    }

    public void setStartDateTime(String str) {
        this.startDateTime = str;
    }

    public void setTicketUrl(String str) {
        this.ticketUrl = str;
    }

    public void setTossDecision(String str) {
        this.tossDecision = str;
    }

    public void setTossResult(String str) {
        this.tossResult = str;
    }

    public void setTotalOvers(String str) {
        this.totalOvers = str;
    }

    public void setTuneIn(Boolean bool) {
        this.tuneIn = bool;
    }

    public void setTwitterHandle(String str) {
        this.twitterHandle = str;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public void setVenueId(Integer num) {
        this.venueId = num;
    }

    public void setWinType(String str) {
        this.winType = str;
    }

    public void setWinTypeId(String str) {
        this.winTypeId = str;
    }

    public void setWinningMargin(Integer num) {
        this.winningMargin = num;
    }
}
