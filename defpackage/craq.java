package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class craq implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i;
        i = 6;
        switch (parcel.readString()) {
            case "SPAM":
                i = 1;
                break;
            case "REMINDER":
                i = 2;
                break;
            case "BUSINESS_MESSAGE":
                i = 3;
                break;
            case "PENPAL_SPAM":
                i = 4;
                break;
            case "SCAM":
                i = 5;
                break;
            case "SPAM_JOB":
                break;
            case "SPAM_DELIVERY":
                i = 7;
                break;
            default:
                throw new IllegalArgumentException();
        }
        return new crar(i, parcel.readFloat(), parcel.readString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new crar[i];
    }
}
