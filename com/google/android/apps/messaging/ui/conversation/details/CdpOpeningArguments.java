package com.google.android.apps.messaging.ui.conversation.details;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cvuq;
import defpackage.fdbk;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class CdpOpeningArguments implements Parcelable {
    public static final Parcelable.Creator<CdpOpeningArguments> CREATOR = new cvuq();
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CdpOpeningArguments() {
        this(0, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CdpOpeningArguments(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:int:?: TERNARY null = ((1 int) == (wrap:int:0x0001: ARITH (r2v0 int) & (1 int) A[WRAPPED])) ? (0 int) : (r1v0 int))
     A[MD:(int):void (m)] (LINE:3) call: com.google.android.apps.messaging.ui.conversation.details.CdpOpeningArguments.<init>(int):void type: THIS */
    public /* synthetic */ CdpOpeningArguments(int i, int i2, fdbk fdbkVar) {
        this(1 == (i2 & 1) ? 0 : i);
    }
}
