package com.google.android.apps.messaging.multishare.chip;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import defpackage.afms;
import defpackage.fdbk;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ChipData implements Parcelable {
    public static final Parcelable.Creator<ChipData> CREATOR = new afms();
    public final ChipId a;
    public final String b;
    public final String c;
    public final Uri d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ChipData(ChipId chipId, String str, String str2, Uri uri, boolean z) {
        chipId.getClass();
        str.getClass();
        this.a = chipId;
        this.b = str;
        this.c = str2;
        this.d = uri;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipData)) {
            return false;
        }
        ChipData chipData = (ChipData) obj;
        return fdbq.f(this.a, chipData.a) && fdbq.f(this.b, chipData.b) && fdbq.f(this.c, chipData.c) && fdbq.f(this.d, chipData.d) && this.e == chipData.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        String str = this.c;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.d;
        return ((iHashCode2 + (uri != null ? uri.hashCode() : 0)) * 31) + (true != this.e ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ChipData(chipId=" + this.a + ", text=" + this.b + ", lookupKey=" + this.c + ", photo=" + this.d + ", clip=" + this.e + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chip_id", this.a);
        bundle.putString(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, this.b);
        bundle.putString("lookup", this.c);
        bundle.putParcelable("photo", this.d);
        bundle.putBoolean("clip", this.e);
        parcel.writeBundle(bundle);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001a: CONSTRUCTOR 
      (r2v0 com.google.android.apps.messaging.multishare.chip.ChipId)
      (r3v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r7v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r4v0 java.lang.String))
      (wrap:android.net.Uri:?: TERNARY null = ((wrap:int:0x0006: ARITH (r7v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null android.net.Uri) : (r5v0 android.net.Uri))
      (wrap:boolean:0x0014: ARITH (wrap:boolean:NOT (wrap:boolean:?: TERNARY null = ((wrap:int:0x000b: ARITH (r7v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED]) | (r6v0 boolean) A[WRAPPED])
     A[MD:(com.google.android.apps.messaging.multishare.chip.ChipId, java.lang.String, java.lang.String, android.net.Uri, boolean):void (m)] (LINE:2) call: com.google.android.apps.messaging.multishare.chip.ChipData.<init>(com.google.android.apps.messaging.multishare.chip.ChipId, java.lang.String, java.lang.String, android.net.Uri, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ChipData(ChipId chipId, String str, String str2, Uri uri, boolean z, int i, fdbk fdbkVar) {
        this(chipId, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : uri, (!((i & 16) == 0)) | z);
    }
}
