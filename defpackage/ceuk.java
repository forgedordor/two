package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ceuk implements cesd {
    public final cmfo a;
    public final crqv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceuk(cmgk cmgkVar, crqv crqvVar) {
        this.b = crqvVar;
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.TACHYON_ANONYMOUS);
        cmggVarC.f(cetc.a);
        cmggVarC.c(new Supplier() { // from class: ceuh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ceuj();
            }
        });
        this.a = cmgkVar.a(cmggVarC.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cesd
    public final eiju a() {
        return this.a.j(new ejvr() { // from class: ceue
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cetb cetbVar = (cetb) ((cetc) obj).toBuilder();
                cetbVar.copyOnWrite();
                ((cetc) cetbVar.instance).c = cetc.a.c;
                return (cetc) cetbVar.build();
            }
        }).h(new ejvr() { // from class: ceuf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cesd
    public final eiju b() {
        return this.a.h().h(new ejvr() { // from class: ceub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Long.valueOf(((cetc) obj).d);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cesd
    public final eiju c() {
        return this.a.h().h(new ejvr() { // from class: ceug
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((cetc) obj).c.I();
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cesd
    public final eiju d(final long j) {
        return this.a.j(new ejvr() { // from class: ceui
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cetb cetbVar = (cetb) ((cetc) obj).toBuilder();
                cetbVar.copyOnWrite();
                ((cetc) cetbVar.instance).d = j;
                return (cetc) cetbVar.build();
            }
        }).h(new ejvr() { // from class: cets
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cesd
    public final eiju e(final byte[] bArr) {
        return this.a.j(new ejvr() { // from class: cetw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cetb cetbVar = (cetb) ((cetc) obj).toBuilder();
                evqs evqsVarX = evqs.x(bArr);
                cetbVar.copyOnWrite();
                ((cetc) cetbVar.instance).c = evqsVarX;
                return (cetc) cetbVar.build();
            }
        }).h(new ejvr() { // from class: cetx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f() {
        return this.a.h().h(new ejvr() { // from class: cetr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cetc cetcVar = (cetc) obj;
                return Long.valueOf(cetcVar != null ? cetcVar.g : 0L);
            }
        }, eoqg.a);
    }
}
