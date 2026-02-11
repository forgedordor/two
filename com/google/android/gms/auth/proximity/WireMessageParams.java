package com.google.android.gms.auth.proximity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dbvy;
import defpackage.dclw;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class WireMessageParams extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WireMessageParams> CREATOR = new dbvy();
    final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WireMessageParams(int i, String str, byte[] bArr, String str2) {
        this.a = i;
        this.b = str;
        this.c = bArr;
        this.d = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.b;
        int iA = dclw.a(parcel);
        dclw.m(parcel, 1, str, false);
        dclw.f(parcel, 2, this.c, false);
        dclw.m(parcel, 3, this.d, false);
        dclw.i(parcel, 10000, this.a);
        dclw.c(parcel, iA);
    }
}
