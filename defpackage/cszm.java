package defpackage;

import android.content.Context;
import android.telecom.TelecomManager;
import j$.time.Duration;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cszm {
    private final Context a;
    private final ejya b;
    private final crma c;
    private final cszj d;
    private final TelecomManager e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cszm(Context context, ejya ejyaVar, crma crmaVar, cszj cszjVar) {
        context.getClass();
        crmaVar.getClass();
        this.a = context;
        this.b = ejyaVar;
        this.c = crmaVar;
        this.d = cszjVar;
        this.e = (TelecomManager) context.getSystemService(TelecomManager.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long b(ejxm ejxmVar) {
        long seconds = ejxmVar.d().toSeconds();
        return seconds - (seconds % 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (r2 != false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cszl cszlVar;
        eoco eocoVar;
        boolean zK;
        ejxm ejxmVarC;
        final eoco eocoVar2;
        Throwable th;
        boolean z;
        ejxm ejxmVar;
        if (fcxyVar instanceof cszl) {
            cszlVar = (cszl) fcxyVar;
            int i = cszlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cszlVar.d = i - Integer.MIN_VALUE;
            } else {
                cszlVar = new cszl(this, fcxyVar);
            }
        }
        Object obj = cszlVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cszlVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            eocoVar = (eoco) eocr.a.createBuilder();
            eocoVar.a(eocq.VIDEO_CALLING_SERVICE_TYPE_WHATSAPP);
            eocoVar.copyOnWrite();
            eocr eocrVar = (eocr) eocoVar.instance;
            eocrVar.d = eocp.a(6);
            eocrVar.b |= 2;
            crma crmaVar = this.c;
            ejya ejyaVar = this.b;
            zK = crmaVar.k();
            ejxmVarC = ejxm.c(ejyaVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = cszlVar.a;
                ejxmVar = cszlVar.f;
                eocoVar2 = cszlVar.e;
                try {
                    fctl.b(obj);
                    throw new fcta();
                } catch (Throwable th2) {
                    th = th2;
                    ejxmVar.g();
                    ejxmVar.getClass();
                    long jB = b(ejxmVar);
                    eocoVar2.copyOnWrite();
                    eocr eocrVar2 = (eocr) eocoVar2.instance;
                    eocr eocrVar3 = eocr.a;
                    eocrVar2.b |= 8;
                    eocrVar2.g = jB;
                    if (z) {
                    }
                    this.d.a(new Supplier() { // from class: cszk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return (eocr) eocoVar2.build();
                        }
                    });
                    throw th;
                }
            }
            zK = cszlVar.a;
            ejxmVarC = cszlVar.f;
            eoco eocoVar3 = cszlVar.e;
            try {
                fctl.b(obj);
                eocoVar = eocoVar3;
            } catch (Throwable th3) {
                th = th3;
                z = zK;
                ejxmVar = ejxmVarC;
                eocoVar2 = eocoVar3;
                ejxmVar.g();
                ejxmVar.getClass();
                long jB2 = b(ejxmVar);
                eocoVar2.copyOnWrite();
                eocr eocrVar22 = (eocr) eocoVar2.instance;
                eocr eocrVar32 = eocr.a;
                eocrVar22.b |= 8;
                eocrVar22.g = jB2;
                if (z) {
                    eocr eocrVar4 = (eocr) eocoVar2.instance;
                    if ((eocrVar4.b & 4) == 0) {
                        long j = eocrVar4.g;
                        eocoVar2.copyOnWrite();
                        eocr eocrVar5 = (eocr) eocoVar2.instance;
                        eocrVar5.b |= 4;
                        eocrVar5.f = j;
                    }
                }
                this.d.a(new Supplier() { // from class: cszk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return (eocr) eocoVar2.build();
                    }
                });
                throw th;
            }
        }
        while (this.e.isInCall()) {
            try {
                Duration durationG = eoob.g(1);
                cszlVar.e = eocoVar;
                cszlVar.f = ejxmVarC;
                cszlVar.a = zK;
                cszlVar.d = 1;
                if (eooa.a(durationG, cszlVar) == fcylVar) {
                    break;
                }
            } catch (Throwable th4) {
                eocoVar2 = eocoVar;
                th = th4;
                z = zK;
                ejxmVar = ejxmVarC;
                ejxmVar.g();
                ejxmVar.getClass();
                long jB22 = b(ejxmVar);
                eocoVar2.copyOnWrite();
                eocr eocrVar222 = (eocr) eocoVar2.instance;
                eocr eocrVar322 = eocr.a;
                eocrVar222.b |= 8;
                eocrVar222.g = jB22;
                if (z) {
                }
                this.d.a(new Supplier() { // from class: cszk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return (eocr) eocoVar2.build();
                    }
                });
                throw th;
            }
        }
        ejxmVarC.getClass();
        long jB3 = b(ejxmVarC);
        eocoVar.copyOnWrite();
        eocr eocrVar6 = (eocr) eocoVar.instance;
        eocr eocrVar7 = eocr.a;
        eocrVar6.b |= 4;
        eocrVar6.f = jB3;
        cszlVar.e = eocoVar;
        cszlVar.f = ejxmVarC;
        cszlVar.a = zK;
        cszlVar.d = 2;
        if (fdkj.b(cszlVar) != fcylVar) {
            eocoVar2 = eocoVar;
            z = zK;
            ejxmVar = ejxmVarC;
            throw new fcta();
        }
        return fcylVar;
    }
}
