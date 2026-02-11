package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvme implements bvll {
    public static final egyj a = new egyb("CAN_DEVICE_REGISTER_WITH_GAIA_PAIRING_KEY");
    public final egzh b;
    private final cmfo c;
    private final eosc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvme(cmfo cmfoVar, eosc eoscVar, egzh egzhVar) {
        this.c = cmfoVar;
        this.d = eoscVar;
        this.b = egzhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean q(bvlj bvljVar) {
        return bvljVar.c && (bvljVar.b & 2) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final ehaw a() {
        return new bvmd(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju b() {
        return this.c.h().h(new ejvr() { // from class: bvlr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Boolean.valueOf(((bvlj) obj).g);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju c() {
        return this.c.j(new ejvr() { // from class: bvma
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvli bvliVar = (bvli) ((bvlj) obj).toBuilder();
                bvliVar.copyOnWrite();
                bvlj bvljVar = (bvlj) bvliVar.instance;
                bvljVar.b &= -5;
                bvljVar.e = 0L;
                return (bvlj) bvliVar.build();
            }
        }).h(new ejvr() { // from class: bvmb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvlj bvljVar = (bvlj) obj;
                this.a.p();
                return bvljVar;
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju d() {
        return this.c.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju e() {
        return this.c.h().h(new ejvr() { // from class: bvlz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((bvlj) obj).d;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju f() {
        return this.c.h().h(new ejvr() { // from class: bvlt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvlj bvljVar = (bvlj) obj;
                return bvme.q(bvljVar) ? bvljVar.d : "";
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju g() {
        return this.c.h().h(new ejvr() { // from class: bvln
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Boolean.valueOf(((bvlj) obj).c);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju h() {
        return this.c.h().h(new ejvr() { // from class: bvls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Boolean.valueOf(((bvlj) obj).f);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju i() {
        return this.c.h().h(new ejvr() { // from class: bvly
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Long.valueOf(((bvlj) obj).e);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju j() {
        return this.c.h().h(new ejvr() { // from class: bvlq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Boolean.valueOf(bvme.q((bvlj) obj));
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju k(final boolean z) {
        return this.c.j(new ejvr() { // from class: bvlw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvli bvliVar = (bvli) ((bvlj) obj).toBuilder();
                bvliVar.copyOnWrite();
                bvlj bvljVar = (bvlj) bvliVar.instance;
                bvljVar.b |= 8;
                bvljVar.f = z;
                return (bvlj) bvliVar.build();
            }
        }).h(new ejvr() { // from class: bvlx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final eiju l(final long j) {
        return this.c.j(new ejvr() { // from class: bvlm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvli bvliVar = (bvli) ((bvlj) obj).toBuilder();
                bvliVar.copyOnWrite();
                bvlj bvljVar = (bvlj) bvliVar.instance;
                bvljVar.b |= 4;
                bvljVar.e = j;
                return (bvlj) bvliVar.build();
            }
        }).h(new ejvr() { // from class: bvlu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final void m() {
        this.c.m(new ejvr() { // from class: bvmc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvli bvliVar = (bvli) ((bvlj) obj).toBuilder();
                bvliVar.copyOnWrite();
                bvlj bvljVar = (bvlj) bvliVar.instance;
                bvljVar.b &= -3;
                bvljVar.d = bvlj.a.d;
                bvliVar.copyOnWrite();
                bvlj bvljVar2 = (bvlj) bvliVar.instance;
                bvljVar2.b |= 1;
                bvljVar2.c = false;
                return (bvlj) bvliVar.build();
            }
        });
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final void n(final String str) {
        this.c.m(new ejvr() { // from class: bvlv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvli bvliVar = (bvli) ((bvlj) obj).toBuilder();
                bvliVar.copyOnWrite();
                bvlj bvljVar = (bvlj) bvliVar.instance;
                String str2 = str;
                str2.getClass();
                bvljVar.b |= 2;
                bvljVar.d = str2;
                bvliVar.copyOnWrite();
                bvlj bvljVar2 = (bvlj) bvliVar.instance;
                bvljVar2.b |= 1;
                bvljVar2.c = true;
                return (bvlj) bvliVar.build();
            }
        });
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvll
    public final void o() {
        this.c.j(new ejvr() { // from class: bvlo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvli bvliVar = (bvli) ((bvlj) obj).toBuilder();
                bvliVar.copyOnWrite();
                bvlj bvljVar = (bvlj) bvliVar.instance;
                bvljVar.b |= 16;
                bvljVar.g = true;
                return (bvlj) bvliVar.build();
            }
        }).h(new ejvr() { // from class: bvlp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bvme bvmeVar = this.a;
                bvmeVar.b.a(eijx.e(null), bvme.a);
                bvmeVar.p();
                return null;
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p() {
        this.b.a(eijx.e(null), "DEVICE_PAIRING_SETTINGS_KEY");
    }
}
