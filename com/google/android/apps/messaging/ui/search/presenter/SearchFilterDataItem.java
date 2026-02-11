package com.google.android.apps.messaging.ui.search.presenter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;
import defpackage.dabr;
import defpackage.dacg;
import defpackage.dach;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class SearchFilterDataItem implements Parcelable, dabr {
    public static final Parcelable.Creator<SearchFilterDataItem> CREATOR = new dacg();
    private final String a;
    protected final SearchQuery.SearchFilter b;
    public final boolean c;
    private final String d;

    /* compiled from: PG */
    public interface a {
        dach de();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SearchFilterDataItem(SearchQuery.SearchFilter searchFilter, String str, String str2) {
        this.b = searchFilter;
        this.a = str;
        this.d = str2;
        this.c = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SearchQuery.SearchFilter a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String e() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof SearchFilterDataItem) && this.b.equals(((SearchFilterDataItem) obj).b);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String f() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        return Objects.hash(this.b, this.a, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.a);
        parcel.writeInt(this.c ? 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SearchFilterDataItem(SearchQuery.SearchFilter searchFilter, String str, String str2, boolean z) {
        this.b = searchFilter;
        this.a = str;
        this.d = str2;
        this.c = z;
    }
}
