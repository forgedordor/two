package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmbv implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        char c;
        int i;
        int i2;
        parcel.getClass();
        dmbu dmbuVar = (dmbu) Enum.valueOf(dmbu.class, parcel.readString());
        String string = parcel.readString();
        int iHashCode = string.hashCode();
        char c2 = 65535;
        if (iHashCode != 2030823) {
            if (iHashCode != 67167753) {
                c = (iHashCode == 433141802 && string.equals("UNKNOWN")) ? (char) 0 : (char) 65535;
            } else if (string.equals("FRONT")) {
                c = 2;
            }
        } else if (string.equals("BACK")) {
            c = 1;
        }
        int i3 = 3;
        if (c == 0) {
            i = 3;
            i3 = 1;
        } else if (c == 1) {
            i = 3;
            i3 = 2;
        } else {
            if (c != 2) {
                throw new IllegalArgumentException();
            }
            i = 3;
        }
        String string2 = parcel.readString();
        int iHashCode2 = string2.hashCode();
        if (iHashCode2 != -77725029) {
            if (iHashCode2 != 433141802) {
                if (iHashCode2 == 1511893915 && string2.equals("PORTRAIT")) {
                    c2 = 1;
                }
            } else if (string2.equals("UNKNOWN")) {
                c2 = 0;
            }
        } else if (string2.equals("LANDSCAPE")) {
            c2 = 2;
        }
        if (c2 == 0) {
            i2 = 1;
        } else if (c2 == 1) {
            i2 = 2;
        } else {
            if (c2 != 2) {
                throw new IllegalArgumentException();
            }
            i2 = i;
        }
        return new dmbx(dmbuVar, i3, i2, parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new dmbx[i];
    }
}
