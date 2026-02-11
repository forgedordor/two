package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aoik implements aoip {
    public final dgiq a;
    private final fctc b;
    private final fctc c;
    private final fctc d;
    private final fctc e;
    private final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoik(cqmp cqmpVar, fcsu fcsuVar, cqej cqejVar, dgiq dgiqVar) {
        cqmpVar.getClass();
        fcsuVar.getClass();
        cqejVar.getClass();
        this.a = dgiqVar;
        this.b = fctd.a(new fdae() { // from class: aoif
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(aoij.a(cqej.d(Optional.of(this.a.a))));
            }
        });
        this.c = fctd.a(new fdae() { // from class: aoig
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(aoij.a(cqej.e(Optional.of(this.a.a))));
            }
        });
        this.d = fctd.a(new fdae() { // from class: aoih
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(aoij.a(cqej.c(Optional.of(this.a.a))));
            }
        });
        this.e = fctd.a(new fdae() { // from class: aoii
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(cqmp.c(this.a.a));
            }
        });
        this.f = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoip
    public final int a() {
        return ((Number) this.b.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoip
    public final int b() {
        return ((Number) this.d.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoip
    public final int c() {
        return ((Number) this.e.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoip
    public final int d() {
        return ((Number) this.c.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoip
    public final boolean e() {
        return this.f;
    }
}
