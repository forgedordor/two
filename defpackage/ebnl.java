package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ebnl extends ebog {
    public String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebnl(String str) {
        super(str);
        this.e.b = ",";
        this.a = "Digest";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final String a() {
        return this.a + " " + this.e.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob, defpackage.ebmd
    public final Object clone() {
        try {
            ebnl ebnlVar = (ebnl) getClass().newInstance();
            String str = this.a;
            if (str != null) {
                ebnlVar.a = str;
            }
            ebmk ebmkVar = this.e;
            if (ebmkVar != null) {
                ebnlVar.e = (ebmk) ebmkVar.clone();
            }
            return ebnlVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebog, defpackage.ebob
    public final boolean equals(Object obj) {
        if (!(obj instanceof ebnl)) {
            return false;
        }
        ebnl ebnlVar = (ebnl) obj;
        return this.a.equalsIgnoreCase(ebnlVar.a) && this.e.equals(ebnlVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebog, defpackage.ebob
    public final int hashCode() {
        return 34765;
    }
}
