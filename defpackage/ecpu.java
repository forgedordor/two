package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecpu implements Parcelable {
    public static final Parcelable.Creator<ecpu> CREATOR = new ecpt();
    public final String a;
    public final String b;
    private final String c;
    private final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecpu(String str, String str2, String str3, int i) {
        this.a = str;
        this.c = str2;
        this.b = str3;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof ecpu)) {
            return false;
        }
        ecpu ecpuVar = (ecpu) obj;
        return Objects.equals(this.a, ecpuVar.a) && Objects.equals(this.c, ecpuVar.c) && Objects.equals(this.b, ecpuVar.b) && this.d == ecpuVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.a, this.c, this.b, Integer.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.c);
        parcel.writeString(this.b);
        int i2 = this.d;
        parcel.writeString(i2 != 1 ? i2 != 2 ? i2 != 3 ? "CONFIDENTIAL" : "STANDARD" : "DISABLED" : "NOT_SET");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ecpu(Parcel parcel) {
        char c;
        this.a = parcel.readString();
        this.c = parcel.readString();
        this.b = parcel.readString();
        String string = parcel.readString();
        int i = 3;
        switch (string.hashCode()) {
            case -1446966090:
                if (!string.equals("NOT_SET")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 364290440:
                if (string.equals("CONFIDENTIAL")) {
                    c = 3;
                    break;
                }
                break;
            case 1053567612:
                if (string.equals("DISABLED")) {
                    c = 1;
                    break;
                }
                break;
            case 2095255229:
                if (string.equals("STANDARD")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            i = 1;
        } else if (c == 1) {
            i = 2;
        } else if (c != 2) {
            if (c != 3) {
                throw new IllegalArgumentException();
            }
            i = 4;
        }
        this.d = i;
    }
}
