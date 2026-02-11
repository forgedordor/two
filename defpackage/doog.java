package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doog implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        char c;
        parcel.getClass();
        String string = parcel.readString();
        int i = 4;
        switch (string.hashCode()) {
            case -1271056834:
                if (string.equals("UNKNOWN_REQUEST_FAILURE_REASON")) {
                    c = 0;
                    break;
                } else {
                    c = 65535;
                    break;
                }
            case 478131041:
                if (string.equals("REQUEST_CANCELLED")) {
                    c = 3;
                    break;
                }
                break;
            case 573789423:
                if (string.equals("UNRECOGNIZED")) {
                    c = 4;
                    break;
                }
                break;
            case 660924809:
                if (string.equals("SOME_MEDIA_FAILED_TO_UPLOAD")) {
                    c = 1;
                    break;
                }
                break;
            case 1554701229:
                if (string.equals("ALBUM_CREATION_FAILED")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            i = 2;
        } else if (c == 1) {
            i = 3;
        } else if (c != 2) {
            if (c == 3) {
                i = 5;
            } else {
                if (c != 4) {
                    throw new IllegalArgumentException();
                }
                i = 1;
            }
        }
        int i2 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
        for (int i3 = 0; i3 != i2; i3++) {
            linkedHashMap.put(parcel.readString(), eaid.c(parcel.readString()));
        }
        return new dooh(i, linkedHashMap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new dooh[i];
    }
}
