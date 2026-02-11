package com.google.android.gms.kids;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dclc;
import defpackage.dclw;
import defpackage.ddhx;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class TrustedContactsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TrustedContactsRequest> CREATOR = new ddhx();
    public IndividualContactRequest[] a;
    public RequestContext b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TrustedContactsRequest() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrustedContactsRequest) {
            TrustedContactsRequest trustedContactsRequest = (TrustedContactsRequest) obj;
            if (Arrays.equals(this.a, trustedContactsRequest.a) && dclc.a(this.b, trustedContactsRequest.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.a)), this.b});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = dclw.a(parcel);
        dclw.E(parcel, 1, this.a, i);
        dclw.k(parcel, 2, this.b, i, false);
        dclw.c(parcel, iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TrustedContactsRequest(IndividualContactRequest[] individualContactRequestArr, RequestContext requestContext) {
        this.a = individualContactRequestArr;
        this.b = requestContext;
    }
}
