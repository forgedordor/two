package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebnz extends ebog {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebnz() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final String a() {
        ebmk ebmkVar = this.e;
        if (ebmkVar == null || ebmkVar.h()) {
            return ejwk.b(this.d);
        }
        return this.d + ";" + this.e.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebog, defpackage.ebob
    public final ebmk d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ebnz(String str, String str2) {
        super(str);
        this.d = str2;
    }
}
