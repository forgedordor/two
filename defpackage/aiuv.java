package defpackage;

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aiuv implements aiur {
    private final fdjx a;
    private final fcyh b;
    private final aisp c;
    private final ConcurrentHashMap d;
    private final feav e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aiuv(fdjx fdjxVar, fcyh fcyhVar, aisp aispVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        aispVar.getClass();
        this.a = fdjxVar;
        this.b = fcyhVar;
        this.c = aispVar;
        this.d = new ConcurrentHashMap();
        this.e = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aiur
    public final void a(fhaz fhazVar, int i) {
        auvw.k(this.a, this.b, null, new aius(this, fhazVar, i, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aiur
    public final void b(fhaz fhazVar, int i) {
        auvw.k(this.a, this.b, null, new aiut(this, fhazVar, i, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fhaz fhazVar, int i, ajlq ajlqVar, fcxy fcxyVar) throws Throwable {
        aiuu aiuuVar;
        fdce fdceVar;
        feav feavVar;
        int i2;
        if (fcxyVar instanceof aiuu) {
            aiuuVar = (aiuu) fcxyVar;
            int i3 = aiuuVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiuuVar.d = i3 - Integer.MIN_VALUE;
            } else {
                aiuuVar = new aiuu(this, fcxyVar);
            }
        }
        Object obj = aiuuVar.b;
        fcyl fcylVar = fcyl.a;
        int i4 = aiuuVar.d;
        int i5 = 1;
        if (i4 == 0) {
            fctl.b(obj);
            fdceVar = new fdce();
            feavVar = this.e;
            aiuuVar.e = fhazVar;
            aiuuVar.f = ajlqVar;
            aiuuVar.g = fdceVar;
            aiuuVar.h = (feaz) feavVar;
            aiuuVar.a = i;
            aiuuVar.d = 1;
            if (feavVar.b(aiuuVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = aiuuVar.a;
            feaz feazVar = aiuuVar.h;
            fdce fdceVar2 = aiuuVar.g;
            ajlq ajlqVar2 = aiuuVar.f;
            fhaz fhazVar2 = aiuuVar.e;
            fctl.b(obj);
            feavVar = feazVar;
            fdceVar = fdceVar2;
            fhazVar = fhazVar2;
            ajlqVar = ajlqVar2;
        }
        try {
            ConcurrentHashMap concurrentHashMap = this.d;
            if (((ajlq) concurrentHashMap.get(fhazVar.b)) != ajlqVar) {
                concurrentHashMap.put(fhazVar.b, ajlqVar);
                fdceVar.a = true;
            }
            feavVar.d();
            if (fdceVar.a) {
                aisp aispVar = this.c;
                int iOrdinal = ajlqVar.ordinal();
                if (iOrdinal == 1) {
                    i2 = 195406;
                } else {
                    if (iOrdinal != 2) {
                        throw new IllegalArgumentException("Don't know how to log delivery status.");
                    }
                    i2 = 195407;
                }
                enkn enknVar = (enkn) enko.a.createBuilder();
                emxf emxfVar = (emxf) emxg.a.createBuilder();
                if (i == 0) {
                    i5 = 2;
                } else if (i == 1 || i == 2) {
                    i5 = 3;
                } else if (i == 3) {
                    i5 = 4;
                } else if (i == 4) {
                    i5 = 5;
                } else if (i == 7) {
                    i5 = 15;
                }
                emxfVar.copyOnWrite();
                emxg emxgVar = (emxg) emxfVar.instance;
                emxgVar.d = i5 - 1;
                emxgVar.b = 2 | emxgVar.b;
                emxg emxgVar2 = (emxg) emxfVar.build();
                enknVar.copyOnWrite();
                enko enkoVar = (enko) enknVar.instance;
                emxgVar2.getClass();
                enkoVar.e = emxgVar2;
                enkoVar.c |= 32;
                evsn evsnVarBuild = enknVar.build();
                evsnVarBuild.getClass();
                aispVar.a(i2, (enko) evsnVarBuild);
            }
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }
}
