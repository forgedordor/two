package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbfu implements cazi {
    public final fdkf a;
    public kog b;
    public final eiju c = eiju.g(kol.a(new koi() { // from class: cbfs
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.koi
        public final Object a(kog kogVar) {
            this.a.b = kogVar;
            return fctx.a;
        }
    }));
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbfu(fdkf fdkfVar, fdjx fdjxVar) {
        this.a = fdkfVar;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazi
    public final eiju a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazi
    public final eiju b() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cbft(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kog c() {
        kog kogVar = this.b;
        if (kogVar != null) {
            return kogVar;
        }
        fdbq.c("completerForFirstAttempt");
        return null;
    }
}
