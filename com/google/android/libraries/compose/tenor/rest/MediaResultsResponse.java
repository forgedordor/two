package com.google.android.libraries.compose.tenor.rest;

import defpackage.fdbq;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class MediaResultsResponse {
    private final List<MediaResult> results;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaResultsResponse(List<MediaResult> list) {
        this.results = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.google.android.libraries.compose.tenor.rest.MediaResultsResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaResultsResponse copy$default(MediaResultsResponse mediaResultsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mediaResultsResponse.results;
        }
        return mediaResultsResponse.copy(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<MediaResult> component1() {
        return this.results;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MediaResultsResponse copy(List<MediaResult> list) {
        return new MediaResultsResponse(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MediaResultsResponse) && fdbq.f(this.results, ((MediaResultsResponse) obj).results);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<MediaResult> getResults() {
        return this.results;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        List<MediaResult> list = this.results;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "MediaResultsResponse(results=" + this.results + ")";
    }
}
