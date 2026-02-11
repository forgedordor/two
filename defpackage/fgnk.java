package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fgnk implements fgnh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgnk() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        long millis = getMillis();
        long millis2 = ((fgnh) obj).getMillis();
        if (millis < millis2) {
            return -1;
        }
        return millis > millis2 ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fgnh) && getMillis() == ((fgnh) obj).getMillis();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long millis = getMillis();
        return (int) (millis ^ (millis >>> 32));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:14:0x0035) to fix multi-entry loop: BACK_EDGE: B:14:0x0035 -> B:22:0x0021 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() throws IOException {
        long millis = getMillis();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        int i = (int) millis;
        int i2 = fgqb.a;
        try {
            if (i == millis) {
                fgqb.d(stringBuffer, i);
            } else {
                stringBuffer.append((CharSequence) Long.toString(millis));
            }
        } catch (IOException unused) {
        }
        if (stringBuffer.length() >= (millis >= 0 ? 7 : 6)) {
            if (millis < 0) {
                stringBuffer.insert(3, "0");
            } else {
                stringBuffer.insert(2, "0");
            }
            if (stringBuffer.length() >= (millis >= 0 ? 7 : 6)) {
                if ((millis / 1000) * 1000 == millis) {
                    stringBuffer.setLength(stringBuffer.length() - 3);
                } else {
                    stringBuffer.insert(stringBuffer.length() - 3, ".");
                }
                stringBuffer.append('S');
                return stringBuffer.toString();
            }
        }
    }
}
