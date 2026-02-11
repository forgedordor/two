package defpackage;

import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ufx extends aivg {
    private final apvx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ufx(fcsu fcsuVar, ufp ufpVar, Executor executor, apvx apvxVar) {
        super(fcsuVar, ufpVar, executor);
        fcsuVar.getClass();
        executor.getClass();
        this.a = apvxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r5
      0x003a: PHI (r5v6 int) = (r5v0 int), (r5v1 int), (r5v2 int), (r5v3 int) binds: [B:17:0x0038, B:22:0x0041, B:28:0x004a, B:33:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047 A[PHI: r6
      0x0047: PHI (r6v3 int) = (r6v0 int), (r6v1 int) binds: [B:25:0x0045, B:36:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void d(ufx ufxVar, int i, int i2, int i3, int i4, boolean z, int i5) {
        int i6;
        if ((i5 & 8) != 0) {
            if ((i5 & 16) != 0) {
                i4 = 1;
            }
            if (i4 != 0) {
                if ((i5 & 2) != 0) {
                    i2 = -1;
                }
                final emsu emsuVar = (emsu) emsy.a.createBuilder();
                emsuVar.copyOnWrite();
                emsy emsyVar = (emsy) emsuVar.instance;
                emsyVar.c = i - 1;
                emsyVar.b |= 1;
                if (i2 == 0) {
                    i6 = 15;
                } else if (i2 == 1) {
                    i6 = 2;
                } else {
                    int i7 = 3;
                    if (i2 != 2) {
                        if (i2 == 3) {
                            i6 = 4;
                        } else {
                            i7 = 5;
                            if (i2 == 4) {
                                i6 = i7;
                            } else {
                                int i8 = 6;
                                if (i2 == 5) {
                                    i6 = i8;
                                } else {
                                    i7 = 7;
                                    if (i2 != 6) {
                                        if (i2 == 7) {
                                            i6 = 8;
                                        } else {
                                            i7 = 9;
                                            if (i2 != 8) {
                                                i8 = 10;
                                                if (i2 != 9) {
                                                    i6 = (i2 < 10 || i2 >= 20) ? (i2 < 20 || i2 >= 50) ? (i2 < 50 || i2 >= 100) ? i2 >= 100 ? 14 : 1 : 13 : 12 : 11;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                emsuVar.copyOnWrite();
                emsy emsyVar2 = (emsy) emsuVar.instance;
                emsyVar2.d = i6 - 1;
                emsyVar2.b |= 2;
                emsuVar.copyOnWrite();
                emsy emsyVar3 = (emsy) emsuVar.instance;
                emsyVar3.e = i3 - 1;
                emsyVar3.b = 4 | emsyVar3.b;
                emsuVar.copyOnWrite();
                emsy emsyVar4 = (emsy) emsuVar.instance;
                emsyVar4.f = 0;
                emsyVar4.b |= 8;
                if (ufxVar.a.a()) {
                    boolean z2 = (i5 & 32) == 0;
                    emsuVar.copyOnWrite();
                    emsy emsyVar5 = (emsy) emsuVar.instance;
                    emsyVar5.g = i4 - 1;
                    emsyVar5.b |= 16;
                    emsuVar.copyOnWrite();
                    emsy emsyVar6 = (emsy) emsuVar.instance;
                    emsyVar6.b |= 32;
                    emsyVar6.h = z2 & z;
                }
                ufxVar.b(new fdap() { // from class: ufq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ennk ennkVar = (ennk) obj;
                        ennkVar.getClass();
                        evsn evsnVarBuild = emsuVar.build();
                        evsnVarBuild.getClass();
                        emsz emszVar = ennkVar.a;
                        emszVar.copyOnWrite();
                        emta emtaVar = (emta) emszVar.instance;
                        emta emtaVar2 = emta.a;
                        emtaVar.c = (emsy) evsnVarBuild;
                        emtaVar.b = 3;
                        return fctx.a;
                    }
                });
                return;
            }
        }
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aivg
    public final BiConsumer a() {
        return new ufw(ufv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final fdap fdapVar) {
        k(new Supplier() { // from class: ufs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                emsz emszVar = (emsz) emta.a.createBuilder();
                emszVar.getClass();
                ennk ennkVar = new ennk(emszVar);
                fdapVar.invoke(ennkVar);
                evsn evsnVarBuild = ennkVar.a.build();
                evsnVarBuild.getClass();
                return (emta) evsnVarBuild;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final int i, final int i2) {
        b(new fdap() { // from class: ufr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ennk ennkVar = (ennk) obj;
                ennkVar.getClass();
                emtb emtbVar = (emtb) emtd.a.createBuilder();
                emtbVar.copyOnWrite();
                emtd emtdVar = (emtd) emtbVar.instance;
                emtdVar.c = i - 1;
                emtdVar.b |= 1;
                emtbVar.copyOnWrite();
                emtd emtdVar2 = (emtd) emtbVar.instance;
                emtdVar2.d = i2 - 1;
                emtdVar2.b |= 2;
                evsn evsnVarBuild = emtbVar.build();
                evsnVarBuild.getClass();
                emsz emszVar = ennkVar.a;
                emszVar.copyOnWrite();
                emta emtaVar = (emta) emszVar.instance;
                emta emtaVar2 = emta.a;
                emtaVar.c = (emtd) evsnVarBuild;
                emtaVar.b = 4;
                return fctx.a;
            }
        });
    }
}
