package defpackage;

import j$.util.DesugarTimeZone;
import java.util.Calendar;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebnw extends ebob implements Cloneable {
    public Calendar a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebnw() {
        super("Date");
        this.a = Calendar.getInstance(DesugarTimeZone.getTimeZone("GMT"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
    @Override // defpackage.ebob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        StringBuffer stringBuffer = new StringBuffer();
        String string = null;
        switch (this.a.get(7)) {
            case 1:
                stringBuffer.append("Sun");
                break;
            case 2:
                stringBuffer.append("Mon");
                break;
            case 3:
                stringBuffer.append("Tue");
                break;
            case 4:
                stringBuffer.append("Wed");
                break;
            case 5:
                stringBuffer.append("Thu");
                break;
            case 6:
                stringBuffer.append("Fri");
                break;
            case 7:
                stringBuffer.append("Sat");
                break;
            default:
                if (string == null) {
                    return string;
                }
                throw new IllegalStateException("Encoding calendar would return null.");
        }
        int i = this.a.get(5);
        if (i < 10) {
            stringBuffer.append(a.g(i, ", 0"));
        } else {
            stringBuffer.append(a.g(i, ", "));
        }
        stringBuffer.append(" ");
        switch (this.a.get(2)) {
            case 0:
                stringBuffer.append("Jan");
                break;
            case 1:
                stringBuffer.append("Feb");
                break;
            case 2:
                stringBuffer.append("Mar");
                break;
            case 3:
                stringBuffer.append("Apr");
                break;
            case 4:
                stringBuffer.append("May");
                break;
            case 5:
                stringBuffer.append("Jun");
                break;
            case 6:
                stringBuffer.append("Jul");
                break;
            case 7:
                stringBuffer.append("Aug");
                break;
            case 8:
                stringBuffer.append("Sep");
                break;
            case 9:
                stringBuffer.append("Oct");
                break;
            case 10:
                stringBuffer.append("Nov");
                break;
            case 11:
                stringBuffer.append("Dec");
                break;
        }
        stringBuffer.append(" ");
        stringBuffer.append(this.a.get(1));
        stringBuffer.append(" ");
        int i2 = this.a.get(11);
        if (i2 < 10) {
            stringBuffer.append(a.g(i2, "0"));
        } else {
            stringBuffer.append(i2);
        }
        stringBuffer.append(":");
        int i3 = this.a.get(12);
        if (i3 < 10) {
            stringBuffer.append(a.g(i3, "0"));
        } else {
            stringBuffer.append(i3);
        }
        stringBuffer.append(":");
        int i4 = this.a.get(13);
        if (i4 < 10) {
            stringBuffer.append(a.g(i4, "0"));
        } else {
            stringBuffer.append(i4);
        }
        stringBuffer.append(" GMT");
        string = stringBuffer.toString();
        if (string == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob, defpackage.ebmd
    public final Object clone() {
        ebnw ebnwVar = new ebnw();
        ebnwVar.a.setTime(this.a.getTime());
        return ebnwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final ebmk d() {
        return null;
    }
}
