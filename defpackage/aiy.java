package defpackage;

import android.app.appsearch.SearchResult;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aiy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static List<Double> a(SearchResult searchResult) {
        return searchResult.getInformationalRankingSignals();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Map<String, List<String>> b(SearchResult searchResult) {
        return searchResult.getParentTypeMap();
    }
}
