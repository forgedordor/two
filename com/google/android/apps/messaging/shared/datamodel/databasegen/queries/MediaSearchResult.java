package com.google.android.apps.messaging.shared.datamodel.databasegen.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.MediaSearchQuery;
import defpackage.biwm;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class MediaSearchResult extends MediaSearchQuery.BindData implements Parcelable {
    public static final Parcelable.Creator<MediaSearchResult> CREATOR = new biwm();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaSearchResult() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.databasegen.queries.MediaSearchQuery.BindData, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        aA(18, "_id");
        return this.d > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MediaSearchResult(Parcel parcel) {
        aB(parcel);
    }
}
