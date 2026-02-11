package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbmx {
    public final cbfv a;
    public final cogw b;
    public final fcsu c;
    public final fduf d;
    public final fdue e;
    private final fduf f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbmx(cbfv cbfvVar, cogw cogwVar, fcsu fcsuVar) {
        cbfvVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        this.a = cbfvVar;
        this.b = cogwVar;
        this.c = fcsuVar;
        this.d = fdvf.a(fcvp.a);
        this.e = fdun.e(0, 0, 0, 7);
        this.f = fdvf.a(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fcxy fcxyVar) throws Exception {
        cbmv cbmvVar;
        if (fcxyVar instanceof cbmv) {
            cbmvVar = (cbmv) fcxyVar;
            int i = cbmvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbmvVar.c = i - Integer.MIN_VALUE;
            } else {
                cbmvVar = new cbmv(this, fcxyVar);
            }
        }
        Object obj = cbmvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbmvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.f.g(false, true)) {
                    cbmvVar.c = 1;
                    if (fdapVar.invoke(cbmvVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        } catch (Exception e) {
            this.f.g(true, false);
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fe, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, long j, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        cbmw cbmwVar;
        Object objC;
        Map mapM;
        String str2;
        cbmm cbmmVar;
        fdue fdueVar;
        cbmn cbmnVar;
        Object obj;
        String str3;
        Object objC2;
        Map mapM2;
        int i;
        fduf fdufVar;
        Object objC3;
        Map mapM3;
        if (fcxyVar instanceof cbmw) {
            cbmwVar = (cbmw) fcxyVar;
            int i2 = cbmwVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cbmwVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cbmwVar = new cbmw(this, fcxyVar);
            }
        }
        Object obj2 = cbmwVar.b;
        Object obj3 = fcyl.a;
        int i3 = cbmwVar.d;
        int i4 = 2;
        if (i3 == 0) {
            fctl.b(obj2);
            ((ains) this.c.b()).c("Bugle.Pwq.WorkQueueTikTokWorker.Start.Count");
            cbmm cbmmVar2 = new cbmm(this, fdvf.a(new cbmk(j, fcvo.a, 0)));
            fduf fdufVar2 = this.d;
            do {
                objC = fdufVar2.c();
                Map map = (Map) objC;
                if (map.containsKey(str)) {
                    throw new cbmo(str);
                }
                mapM = fcwa.m(map);
                mapM.put(str, cbmmVar2);
            } while (!fdufVar2.g(objC, mapM));
            cbmwVar.e = str;
            cbmwVar.a = cbmmVar2;
            cbmwVar.d = 1;
            Object objA = fdatVar.a(cbmmVar2, cbmwVar);
            if (objA != obj3) {
                str2 = str;
                cbmmVar = cbmmVar2;
                obj2 = objA;
                fdueVar = this.e;
                cbmnVar = new cbmn(str2, cbmmVar.a().a, cbmmVar.a().c, ((cbnl) obj2).c);
                cbmwVar.e = str2;
                cbmwVar.a = obj2;
                cbmwVar.d = 2;
                if (fdueVar.fO(cbmnVar, cbmwVar) != obj3) {
                }
            }
            return obj3;
        }
        if (i3 == 1) {
            cbmmVar = (cbmm) cbmwVar.a;
            String str4 = cbmwVar.e;
            try {
                fctl.b(obj2);
                str2 = str4;
                try {
                    fdueVar = this.e;
                    cbmnVar = new cbmn(str2, cbmmVar.a().a, cbmmVar.a().c, ((cbnl) obj2).c);
                    cbmwVar.e = str2;
                    cbmwVar.a = obj2;
                    cbmwVar.d = 2;
                    if (fdueVar.fO(cbmnVar, cbmwVar) != obj3) {
                        obj = obj2;
                        str3 = str2;
                        cbnl cbnlVar = (cbnl) obj;
                        i = cbnlVar.c;
                        if (i == 1) {
                        }
                        ((ains) this.c.b()).e("Bugle.Pwq.WorkQueueTikTokWorker.Completed.Count", i4 - 1);
                        fdufVar = this.d;
                        do {
                            objC3 = fdufVar.c();
                            mapM3 = fcwa.m((Map) objC3);
                            mapM3.remove(str3);
                        } while (!fdufVar.g(objC3, mapM3));
                        return cbnlVar;
                    }
                    return obj3;
                } catch (Throwable th) {
                    th = th;
                    str = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                str = str4;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = cbmwVar.a;
            str3 = cbmwVar.e;
            try {
                fctl.b(obj2);
                try {
                    cbnl cbnlVar2 = (cbnl) obj;
                    i = cbnlVar2.c;
                    if (i == 1) {
                        if (i == 2) {
                        }
                        fdufVar = this.d;
                        do {
                            objC3 = fdufVar.c();
                            mapM3 = fcwa.m((Map) objC3);
                            mapM3.remove(str3);
                        } while (!fdufVar.g(objC3, mapM3));
                        return cbnlVar2;
                    }
                    i4 = i;
                    ((ains) this.c.b()).e("Bugle.Pwq.WorkQueueTikTokWorker.Completed.Count", i4 - 1);
                    fdufVar = this.d;
                    do {
                        objC3 = fdufVar.c();
                        mapM3 = fcwa.m((Map) objC3);
                        mapM3.remove(str3);
                    } while (!fdufVar.g(objC3, mapM3));
                    return cbnlVar2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        str = str3;
        fduf fdufVar3 = this.d;
        do {
            objC2 = fdufVar3.c();
            mapM2 = fcwa.m((Map) objC2);
            mapM2.remove(str);
        } while (!fdufVar3.g(objC2, mapM2));
        throw th;
    }
}
