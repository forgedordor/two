package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlsv implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        char c;
        parcel.getClass();
        String string = parcel.readString();
        String string2 = parcel.readString();
        int i = 4;
        switch (string2.hashCode()) {
            case -2130433380:
                if (!string2.equals("INTENT")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -975978826:
                if (string2.equals("INPUT_METHOD_EDITOR")) {
                    c = 2;
                    break;
                }
                break;
            case 433141802:
                if (string2.equals("UNKNOWN")) {
                    c = 0;
                    break;
                }
                break;
            case 1186196854:
                if (string2.equals("CLIPBOARD")) {
                    c = 3;
                    break;
                }
                break;
            case 1564508962:
                if (string2.equals("DRAG_AND_DROP")) {
                    c = 4;
                    break;
                }
                break;
        }
        if (c == 0) {
            i = 1;
        } else if (c == 1) {
            i = 2;
        } else if (c == 2) {
            i = 3;
        } else if (c != 3) {
            if (c != 4) {
                throw new IllegalArgumentException();
            }
            i = 5;
        }
        return new dlsx(string, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new dlsx[i];
    }
}
