package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecqp implements Parcelable {
    public static final Parcelable.Creator<ecqp> CREATOR = new ecqo();
    public exoz a;
    public String b;
    public expy c;
    public long d;
    public boolean e;
    public String f;
    public int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecqp() {
        this.a = exoz.a;
        this.g = 1;
        this.b = "";
        this.c = expy.a;
        this.d = 0L;
        this.e = false;
        this.f = "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeByteArray(this.a.toByteArray());
        int i2 = this.g;
        switch (i2) {
            case 1:
                str = "NOT_SET";
                break;
            case 2:
                str = "SURVEY_SHOWN";
                break;
            case 3:
                str = "SURVEY_ACCEPTED";
                break;
            case 4:
                str = "INVITATION_ANSWERED";
                break;
            case 5:
                str = "QUESTION_ANSWERED";
                break;
            case 6:
                str = "SURVEY_CLOSED";
                break;
            default:
                str = "null";
                break;
        }
        if (i2 == 0) {
            throw null;
        }
        parcel.writeString(str);
        parcel.writeString(this.b);
        parcel.writeByteArray(this.c.toByteArray());
        parcel.writeLong(this.d);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeString(this.f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ecqp(Parcel parcel) {
        char c;
        exoz exozVar;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (ecrz.b != null) {
            ecsj ecsjVar = ecrz.c;
            if (ecrz.b(fble.b(ecrz.b))) {
                if (bArrCreateByteArray != null) {
                    exozVar = (exoz) ecse.c(exoz.a, bArrCreateByteArray);
                } else {
                    exozVar = exoz.a;
                }
                this.a = exozVar;
            } else {
                this.a = (exoz) ecse.c(exoz.a, bArrCreateByteArray);
            }
        }
        String string = parcel.readString();
        int i = 5;
        switch (string.hashCode()) {
            case -1446966090:
                if (!string.equals("NOT_SET")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case -1226895677:
                if (string.equals("INVITATION_ANSWERED")) {
                    c = 3;
                    break;
                }
                break;
            case -904377066:
                if (string.equals("QUESTION_ANSWERED")) {
                    c = 4;
                    break;
                }
                break;
            case -801661455:
                if (string.equals("SURVEY_CLOSED")) {
                    c = 5;
                    break;
                }
                break;
            case -541898004:
                if (string.equals("SURVEY_ACCEPTED")) {
                    c = 2;
                    break;
                }
                break;
            case 127344588:
                if (string.equals("SURVEY_SHOWN")) {
                    c = 1;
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
        } else if (c == 3) {
            i = 4;
        } else if (c != 4) {
            if (c != 5) {
                throw new IllegalArgumentException();
            }
            i = 6;
        }
        this.g = i;
        this.b = parcel.readString();
        byte[] bArrCreateByteArray2 = parcel.createByteArray();
        if (bArrCreateByteArray2 != null) {
            this.c = (expy) ecse.c(expy.a, bArrCreateByteArray2);
        } else {
            this.c = expy.a;
        }
        this.d = parcel.readLong();
        this.e = parcel.readInt() > 0;
        this.f = parcel.readString();
    }
}
