package com.google.android.apps.messaging.shared.datamodel.databasegen.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.LocationSearchQuery;
import defpackage.bbmp;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class AnnotationSearchResult extends LocationSearchQuery.BindData implements Parcelable {
    public static final Parcelable.Creator<AnnotationSearchResult> CREATOR = new bbmp();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnnotationSearchResult() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.databasegen.queries.LocationSearchQuery.BindData, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AnnotationSearchResult(Parcel parcel) {
        aB(parcel);
    }
}
