package com.google.android.apps.messaging.shared.datamodel.databasegen.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.UrlSearchQuery;
import defpackage.bmer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class UrlSearchResult extends UrlSearchQuery.BindData implements Parcelable {
    public static final Parcelable.Creator<UrlSearchResult> CREATOR = new bmer();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public UrlSearchResult() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.databasegen.queries.UrlSearchQuery.BindData, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public UrlSearchResult(Parcel parcel) {
        aB(parcel);
    }
}
