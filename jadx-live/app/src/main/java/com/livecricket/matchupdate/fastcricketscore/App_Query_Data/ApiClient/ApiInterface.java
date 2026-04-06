package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient;

import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.StoriesResponse;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.CommentsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.MatchFix;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Scorecard;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.series.SeriesMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings.StandingsMain;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary.Summary;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiInterface {
    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/fixtures")
    Call<MatchFix> getFixturesList(@Query("UpcomingFixturesCount") String str, @Query("InProgressFixturesCount") String str2, @Query("CompletedFixturesCount") String str3);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/fixtures")
    Call<MatchFix> getFixturesListByCompetition(@Query("CompetitionId") String str, @Query("UpcomingFixturesCount") String str2, @Query("InProgressFixturesCount") String str3, @Query("CompletedFixturesCount") String str4);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/comments")
    Call<CommentsMain> getMatchComments(@Query("FixtureId") String str, @Query("InningNumber") String str2);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/comments")
    Call<CommentsMain> getMatchCommentsByOver(@Query("FixtureId") String str, @Query("InningNumber") String str2, @Query("LastOverNumber") String str3);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/scorecard")
    Call<Scorecard> getMatchScorecard(@Query("FixtureId") String str);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/summary")
    Call<Summary> getMatchSummary(@Query("FixtureId") String str);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("competitions/current")
    Call<SeriesMain> getSeriesList();

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("mobile/views/standings")
    Call<StandingsMain> getStandings(@Query("CompetitionId") String str);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("news")
    Call<StoriesResponse> getStories();
}
