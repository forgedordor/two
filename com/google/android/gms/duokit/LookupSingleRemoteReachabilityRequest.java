package com.google.android.gms.duokit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dclc;
import defpackage.dclw;
import defpackage.dcum;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class LookupSingleRemoteReachabilityRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LookupSingleRemoteReachabilityRequest> CREATOR = new dcum();
    public DuoId a;
    public String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LookupSingleRemoteReachabilityRequest() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LookupSingleRemoteReachabilityRequest) {
            LookupSingleRemoteReachabilityRequest lookupSingleRemoteReachabilityRequest = (LookupSingleRemoteReachabilityRequest) obj;
            if (dclc.a(this.a, lookupSingleRemoteReachabilityRequest.a) && dclc.a(this.b, lookupSingleRemoteReachabilityRequest.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = dclw.a(parcel);
        dclw.k(parcel, 1, this.a, i, false);
        dclw.m(parcel, 2, this.b, false);
        dclw.c(parcel, iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LookupSingleRemoteReachabilityRequest(DuoId duoId, String str) {
        this.a = duoId;
        this.b = str;
    }
}
