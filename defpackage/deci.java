package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.search.ime.GetCorpusHandlesRegisteredForIMECall$Request;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deci implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = dclv.h(parcel);
        while (parcel.dataPosition() < iH) {
            dclv.C(parcel, parcel.readInt());
        }
        dclv.B(parcel, iH);
        return new GetCorpusHandlesRegisteredForIMECall$Request();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetCorpusHandlesRegisteredForIMECall$Request[i];
    }
}
