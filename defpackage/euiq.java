package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class euiq implements Parcelable {
    public static final Parcelable.Creator<euiq> CREATOR = new euip();
    private final String a;
    private final String b;
    private final float c;
    private final float d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public euiq(String str, String str2, float f, float f2) {
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("textclassifier.extras.BroaderUserInterest.MID", this.a);
        bundle.putString("textclassifier.extras.BroaderUserInterest.NAME", this.b);
        bundle.putFloat("textclassifier.extras.BroaderUserInterest.IMPORTANCE", this.c);
        bundle.putFloat("textclassifier.extras.BroaderUserInterest.CONFIDENCE", this.d);
        bundle.writeToParcel(parcel, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public euiq(Parcel parcel) {
        Bundle bundle = new Bundle();
        bundle.readFromParcel(parcel);
        this.a = bundle.getString("textclassifier.extras.BroaderUserInterest.MID");
        this.b = bundle.getString("textclassifier.extras.BroaderUserInterest.NAME");
        this.c = bundle.getFloat("textclassifier.extras.BroaderUserInterest.IMPORTANCE");
        this.d = bundle.getFloat("textclassifier.extras.BroaderUserInterest.CONFIDENCE");
    }
}
