package com.google.android.gms.search.corpora;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dclw;
import defpackage.debm;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class GetCorpusInfoCall$Request extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetCorpusInfoCall$Request> CREATOR = new debm();
    public String a;
    public String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GetCorpusInfoCall$Request() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = dclw.a(parcel);
        dclw.m(parcel, 1, this.a, false);
        dclw.m(parcel, 2, this.b, false);
        dclw.c(parcel, iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public GetCorpusInfoCall$Request(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
