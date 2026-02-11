package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class siy extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<siy> CREATOR = new siz();
    public final Bitmap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public siy(Bitmap bitmap) {
        this.a = bitmap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bitmap bitmap = this.a;
        int iA = dclw.a(parcel);
        dclw.k(parcel, 1, bitmap, i, false);
        dclw.c(parcel, iA);
    }
}
