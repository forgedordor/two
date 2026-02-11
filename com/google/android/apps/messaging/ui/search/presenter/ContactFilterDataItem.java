package com.google.android.apps.messaging.ui.search.presenter;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ContactFilterDataItem extends SearchFilterDataItem {
    public final Uri a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ContactFilterDataItem(SearchQuery.ParticipantSearchFilter participantSearchFilter, Uri uri, String str) {
        super(participantSearchFilter, str, str);
        this.a = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem
    public final /* bridge */ /* synthetic */ SearchQuery.SearchFilter a() {
        return (SearchQuery.ParticipantSearchFilter) this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dabr
    public final int b() {
        return 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.ui.search.presenter.SearchFilterDataItem, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.a, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ContactFilterDataItem(SearchQuery.ParticipantSearchFilter participantSearchFilter, String str, Parcel parcel) {
        super(participantSearchFilter, str, str);
        this.a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
