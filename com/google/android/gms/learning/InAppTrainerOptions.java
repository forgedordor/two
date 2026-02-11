package com.google.android.gms.learning;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dclw;
import defpackage.ddjf;
import defpackage.ejwh;
import defpackage.ejwl;
import defpackage.etpo;
import java.util.Arrays;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class InAppTrainerOptions extends BaseOptions {
    public static final Parcelable.Creator<InAppTrainerOptions> CREATOR = new ddjf();
    public final String a;
    public final int b;
    public final boolean c;
    public final String d;
    public final int e;
    public final Uri f;
    public final InAppTrainingConstraints g;
    public final long h;
    public final Uri i;
    public final TrainingInterval j;
    public final Uri k;
    public final Bundle l;
    public final byte[] m;
    private final byte[] n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InAppTrainerOptions(String str, int i, boolean z, String str2, int i2, Uri uri, InAppTrainingConstraints inAppTrainingConstraints, long j, Uri uri2, TrainingInterval trainingInterval, byte[] bArr, Uri uri3, Bundle bundle, byte[] bArr2) {
        boolean z2 = true;
        ejwl.a(!str.isEmpty());
        ejwl.a(i != 0);
        if (uri != null && str2 == null) {
            ejwl.a(i2 == 3);
            uri2.getClass();
            trainingInterval.getClass();
            if (uri3 == null && (bundle == null || bundle == Bundle.EMPTY)) {
                z2 = false;
            }
            ejwl.a(z2);
        } else {
            if (uri != null || str2 == null) {
                if (uri != null) {
                    throw new IllegalArgumentException("cannot call both #setFederatedOptions and #setPersonalizedOptions");
                }
                throw new IllegalArgumentException("must call exactly one of #setFederatedOptions or #setPersonalizedOptions");
            }
            ejwl.a(!str2.isEmpty());
            if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
                z2 = false;
            }
            ejwl.a(z2);
        }
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = str2;
        this.e = i2;
        this.f = uri;
        this.i = uri2;
        this.g = inAppTrainingConstraints;
        this.h = j;
        this.j = trainingInterval;
        this.n = bArr == null ? new byte[0] : bArr;
        this.k = uri3;
        this.l = bundle;
        this.m = bArr2 == null ? etpo.a.toByteArray() : bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] a() {
        byte[] bArr = this.n;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InAppTrainerOptions)) {
            return false;
        }
        InAppTrainerOptions inAppTrainerOptions = (InAppTrainerOptions) obj;
        if (ejwh.a(this.a, inAppTrainerOptions.a) && this.b == inAppTrainerOptions.b && this.c == inAppTrainerOptions.c && ejwh.a(this.d, inAppTrainerOptions.d) && this.e == inAppTrainerOptions.e && ejwh.a(this.f, inAppTrainerOptions.f) && ejwh.a(this.i, inAppTrainerOptions.i) && ejwh.a(this.g, inAppTrainerOptions.g) && this.h == inAppTrainerOptions.h && ejwh.a(this.j, inAppTrainerOptions.j) && Arrays.equals(this.n, inAppTrainerOptions.n) && ejwh.a(this.k, inAppTrainerOptions.k)) {
            Bundle bundle = this.l;
            Bundle bundle2 = inAppTrainerOptions.l;
            if (bundle == null || bundle2 == null) {
                if (bundle == bundle2) {
                    if (!Arrays.equals(this.m, inAppTrainerOptions.m)) {
                        return true;
                    }
                }
            } else if (bundle.size() == bundle2.size()) {
                Set<String> setKeySet = bundle.keySet();
                if (setKeySet.equals(bundle2.keySet())) {
                    for (String str : setKeySet) {
                        if (!ejwh.a(bundle.get(str), bundle2.get(str))) {
                            break;
                        }
                    }
                    if (!Arrays.equals(this.m, inAppTrainerOptions.m)) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Boolean.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, this.i, this.g, Long.valueOf(this.h), this.j, Integer.valueOf(Arrays.hashCode(this.n)), this.k, this.l, Integer.valueOf(Arrays.hashCode(this.m))});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = dclw.a(parcel);
        dclw.m(parcel, 1, str, false);
        dclw.i(parcel, 2, this.b);
        dclw.d(parcel, 3, this.c);
        dclw.m(parcel, 4, this.d, false);
        dclw.i(parcel, 5, this.e);
        dclw.k(parcel, 6, this.f, i, false);
        dclw.k(parcel, 9, this.g, i, false);
        dclw.j(parcel, 10, this.h);
        dclw.k(parcel, 11, this.i, i, false);
        dclw.k(parcel, 12, this.j, i, false);
        dclw.f(parcel, 13, a(), false);
        dclw.k(parcel, 14, this.k, i, false);
        dclw.p(parcel, 15, this.l);
        dclw.f(parcel, 16, this.m, false);
        dclw.c(parcel, iA);
    }
}
