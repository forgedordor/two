package defpackage;

import com.android.vcard.VCardBuilder;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ebob extends ebmd {
    public String c;
    public String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebob() {
    }

    public abstract String a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebmd
    public String c() {
        return this.c + ": " + a() + VCardBuilder.VCARD_END_OF_LINE;
    }

    public abstract ebmk d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ebob)) {
            return false;
        }
        ebob ebobVar = (ebob) obj;
        if (ejwh.a(this.c, ebobVar.c)) {
            return ejwh.a(this.d, ebobVar.d);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h(int i) {
        try {
            return Integer.parseInt(a());
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        String str = this.c;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.d;
        return str2 != null ? (iHashCode * 37) + str2.hashCode() : iHashCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ebob(String str) {
        this.c = str;
    }

    @Override // defpackage.ebmd
    public Object clone() {
        return this;
    }
}
