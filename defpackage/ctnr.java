package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctnr extends owd {
    private static final cqce a = cqce.g("BugleContacts", "ContactListPagingSource");
    private final dzuc b;
    private final ajoy c;
    private final fdap d;
    private final ajox e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctnr(dzuc dzucVar, ajoy ajoyVar, fdap fdapVar) {
        this.b = dzucVar;
        this.c = ajoyVar;
        this.d = fdapVar;
        ajox ajoxVarA = ajoyVar.a();
        ajoxVarA.getClass();
        this.e = ajoxVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cqbd a(ovx ovxVar) {
        cqbd cqbdVarC = a.c();
        cqbdVarC.A("pagingKey", ovxVar.a());
        cqbdVarC.y("size", ovxVar.b);
        return cqbdVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.owd
    public final /* bridge */ /* synthetic */ Object b(owe oweVar) {
        Integer num = oweVar.b;
        ajow ajowVarA = num != null ? this.e.a(num) : null;
        cqbd cqbdVarC = a.c();
        Objects.toString(ajowVarA);
        cqbdVarC.I("Refreshing from key ".concat(String.valueOf(ajowVarA)));
        cqbdVarC.r();
        return ajowVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:104:0x0029 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x005f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x00b0 */
    /* JADX DEBUG: Type inference failed for r0v19. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011c A[Catch: all -> 0x00ac, Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:53:0x010f, B:54:0x0114, B:56:0x011c, B:58:0x0132, B:60:0x0138, B:62:0x0147, B:63:0x01ac, B:68:0x01ba, B:46:0x00de, B:35:0x00a6), top: B:104:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0138 A[Catch: all -> 0x00ac, Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:53:0x010f, B:54:0x0114, B:56:0x011c, B:58:0x0132, B:60:0x0138, B:62:0x0147, B:63:0x01ac, B:68:0x01ba, B:46:0x00de, B:35:0x00a6), top: B:104:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, ovx] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v4, types: [dzub] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v1, types: [dzuc] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [eieu] */
    @Override // defpackage.owd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ovx ovxVar, fcxy fcxyVar) throws Throwable {
        ctnq ctnqVar;
        Throwable th;
        ?? H;
        dzub dzubVarD;
        Object ovyVar;
        ?? r5;
        Throwable th2;
        Object obj;
        Object obj2;
        Object obj3;
        eieu eieuVar;
        ajpp ajppVar;
        eieu eieuVar2;
        dzub dzubVar;
        eieu eieuVar3;
        ovx ovxVar2 = ovxVar;
        if (fcxyVar instanceof ctnq) {
            ctnqVar = (ctnq) fcxyVar;
            int i = ctnqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctnqVar.d = i - Integer.MIN_VALUE;
            } else {
                ctnqVar = new ctnq(this, fcxyVar);
            }
        }
        Object objC = ctnqVar.b;
        Object obj4 = fcyl.a;
        int i2 = ctnqVar.d;
        try {
            try {
                try {
                } catch (Exception e) {
                    e = e;
                }
                if (i2 == 0) {
                    fctl.b(objC);
                    H = eiiy.h("ContactListPagingSource#load");
                    try {
                        dzubVarD = this.b.d();
                        ajow ajowVar = (ajow) ovxVar2.a();
                        int i3 = ovxVar2.b;
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            obj4 = H;
                            cqbd cqbdVarE = a.e();
                            cqbdVarE.A("pagingKey", ovxVar2.a());
                            cqbdVarE.y("size", ovxVar2.b);
                            cqbdVarE.I("couldn't load contacts");
                            cqbdVarE.s(e);
                            ovyVar = new ovy(e);
                            th2 = null;
                            this.b.f(dzubVarD, ajfo.y, null, dzua.SUCCESS);
                            r5 = obj4;
                            return ovyVar;
                        } catch (Throwable th3) {
                            th = th3;
                            ovxVar2 = dzubVarD;
                            this.b.f(ovxVar2, ajfo.y, null, dzua.SUCCESS);
                            throw th;
                        }
                        if (ovxVar2 instanceof ovw) {
                            cqbd cqbdVarA = a(ovxVar2);
                            cqbdVarA.I("Refresh loading contacts");
                            cqbdVarA.r();
                            eiju eijuVarD = this.e.d(ajowVar, i3);
                            eijuVarD.getClass();
                            ctnqVar.a = ovxVar2;
                            ctnqVar.f = H;
                            ctnqVar.e = dzubVarD;
                            ctnqVar.d = 1;
                            objC = fdxs.c(eijuVarD, ctnqVar);
                            if (objC != obj4) {
                                eieuVar3 = H;
                                obj = ovxVar2;
                                objC.getClass();
                                ajppVar = (ajpp) objC;
                                ovxVar2 = obj;
                                obj4 = eieuVar3;
                                long j = ajppVar.c;
                                if (j <= 0) {
                                }
                                long j2 = ajppVar.b;
                                ctnp ctnpVar = new ctnp(j2 <= 0 ? this.e.a(Integer.valueOf(((int) j2) - 1)) : null, ajowVarA);
                                ajow ajowVar2 = ctnpVar.a;
                                ajow ajowVar3 = ctnpVar.b;
                                cqbd cqbdVarA2 = a(ovxVar2);
                                ekgb ekgbVar = ajppVar.a;
                                cqbdVarA2.I("got " + ekgbVar.size() + " contacts. prev: " + ajowVar2 + ", next: " + ajowVar3 + ", beforeCount: " + j2 + ", afterCount: " + j);
                                cqbdVarA2.r();
                                fdap fdapVar = this.d;
                                ekgbVar.getClass();
                                fdapVar.invoke(ekgbVar);
                                ekgbVar.getClass();
                                ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
                                int i4 = 0;
                                while (r0.hasNext()) {
                                }
                                dzubVar = dzubVarD;
                                ovyVar = new owb(arrayList, ajowVar2, ajowVar3, (int) j2, (int) j);
                                this.b.f(dzubVar, ajfo.y, null, dzua.SUCCESS);
                                th2 = null;
                                r5 = obj4;
                                return ovyVar;
                            }
                        } else if (ovxVar2 instanceof ovv) {
                            cqbd cqbdVarA3 = a(ovxVar2);
                            cqbdVarA3.I("Prepend loading contacts");
                            cqbdVarA3.r();
                            ajox ajoxVar = this.e;
                            ajowVar.getClass();
                            eiju eijuVarE = ajoxVar.e(ajowVar, i3);
                            eijuVarE.getClass();
                            ctnqVar.a = ovxVar2;
                            ctnqVar.f = H;
                            ctnqVar.e = dzubVarD;
                            ctnqVar.d = 2;
                            objC = fdxs.c(eijuVarE, ctnqVar);
                            if (objC != obj4) {
                                eieuVar2 = H;
                                obj2 = ovxVar2;
                                objC.getClass();
                                ajppVar = (ajpp) objC;
                                ovxVar2 = obj2;
                                obj4 = eieuVar2;
                                long j3 = ajppVar.c;
                                if (j3 <= 0) {
                                }
                                long j22 = ajppVar.b;
                                ctnp ctnpVar2 = new ctnp(j22 <= 0 ? this.e.a(Integer.valueOf(((int) j22) - 1)) : null, ajowVarA);
                                ajow ajowVar22 = ctnpVar2.a;
                                ajow ajowVar32 = ctnpVar2.b;
                                cqbd cqbdVarA22 = a(ovxVar2);
                                ekgb ekgbVar2 = ajppVar.a;
                                cqbdVarA22.I("got " + ekgbVar2.size() + " contacts. prev: " + ajowVar22 + ", next: " + ajowVar32 + ", beforeCount: " + j22 + ", afterCount: " + j3);
                                cqbdVarA22.r();
                                fdap fdapVar2 = this.d;
                                ekgbVar2.getClass();
                                fdapVar2.invoke(ekgbVar2);
                                ekgbVar2.getClass();
                                ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar2, 10));
                                int i42 = 0;
                                while (r0.hasNext()) {
                                }
                                dzubVar = dzubVarD;
                                ovyVar = new owb(arrayList2, ajowVar22, ajowVar32, (int) j22, (int) j3);
                                this.b.f(dzubVar, ajfo.y, null, dzua.SUCCESS);
                                th2 = null;
                                r5 = obj4;
                                return ovyVar;
                            }
                        } else {
                            if (!(ovxVar2 instanceof ovu)) {
                                throw new fctg();
                            }
                            cqbd cqbdVarA4 = a(ovxVar2);
                            cqbdVarA4.I("Append loading contacts");
                            cqbdVarA4.r();
                            ajox ajoxVar2 = this.e;
                            ajowVar.getClass();
                            eiju eijuVarC = ajoxVar2.c(ajowVar, i3);
                            eijuVarC.getClass();
                            ctnqVar.a = ovxVar2;
                            ctnqVar.f = H;
                            ctnqVar.e = dzubVarD;
                            ctnqVar.d = 3;
                            objC = fdxs.c(eijuVarC, ctnqVar);
                            if (objC != obj4) {
                                eieuVar = H;
                                obj3 = ovxVar2;
                                objC.getClass();
                                ajppVar = (ajpp) objC;
                                ovxVar2 = obj3;
                                obj4 = eieuVar;
                                long j32 = ajppVar.c;
                                if (j32 <= 0) {
                                }
                                long j222 = ajppVar.b;
                                ctnp ctnpVar22 = new ctnp(j222 <= 0 ? this.e.a(Integer.valueOf(((int) j222) - 1)) : null, ajowVarA);
                                ajow ajowVar222 = ctnpVar22.a;
                                ajow ajowVar322 = ctnpVar22.b;
                                cqbd cqbdVarA222 = a(ovxVar2);
                                ekgb ekgbVar22 = ajppVar.a;
                                cqbdVarA222.I("got " + ekgbVar22.size() + " contacts. prev: " + ajowVar222 + ", next: " + ajowVar322 + ", beforeCount: " + j222 + ", afterCount: " + j32);
                                cqbdVarA222.r();
                                fdap fdapVar22 = this.d;
                                ekgbVar22.getClass();
                                fdapVar22.invoke(ekgbVar22);
                                ekgbVar22.getClass();
                                ArrayList arrayList22 = new ArrayList(fcva.p(ekgbVar22, 10));
                                int i422 = 0;
                                while (r0.hasNext()) {
                                }
                                dzubVar = dzubVarD;
                                ovyVar = new owb(arrayList22, ajowVar222, ajowVar322, (int) j222, (int) j32);
                                this.b.f(dzubVar, ajfo.y, null, dzua.SUCCESS);
                                th2 = null;
                                r5 = obj4;
                                return ovyVar;
                            }
                        }
                        return obj4;
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            fczl.a(H, th);
                        }
                    }
                }
                try {
                } catch (Exception e3) {
                    e = e3;
                    dzubVarD = ovxVar2;
                    ovxVar2 = ctnqVar;
                    cqbd cqbdVarE2 = a.e();
                    cqbdVarE2.A("pagingKey", ovxVar2.a());
                    cqbdVarE2.y("size", ovxVar2.b);
                    cqbdVarE2.I("couldn't load contacts");
                    cqbdVarE2.s(e);
                    ovyVar = new ovy(e);
                    th2 = null;
                    this.b.f(dzubVarD, ajfo.y, null, dzua.SUCCESS);
                    r5 = obj4;
                    return ovyVar;
                } catch (Throwable th5) {
                    th = th5;
                    this.b.f(ovxVar2, ajfo.y, null, dzua.SUCCESS);
                    throw th;
                }
                if (i2 == 1) {
                    dzub dzubVar2 = ctnqVar.e;
                    eieu eieuVar4 = ctnqVar.f;
                    Object obj5 = ctnqVar.a;
                    fctl.b(objC);
                    dzubVarD = dzubVar2;
                    obj = obj5;
                    eieuVar3 = eieuVar4;
                    objC.getClass();
                    ajppVar = (ajpp) objC;
                    ovxVar2 = obj;
                    obj4 = eieuVar3;
                    long j322 = ajppVar.c;
                    if (j322 <= 0) {
                    }
                    long j2222 = ajppVar.b;
                    ctnp ctnpVar222 = new ctnp(j2222 <= 0 ? this.e.a(Integer.valueOf(((int) j2222) - 1)) : null, ajowVarA);
                    ajow ajowVar2222 = ctnpVar222.a;
                    ajow ajowVar3222 = ctnpVar222.b;
                    cqbd cqbdVarA2222 = a(ovxVar2);
                    ekgb ekgbVar222 = ajppVar.a;
                    cqbdVarA2222.I("got " + ekgbVar222.size() + " contacts. prev: " + ajowVar2222 + ", next: " + ajowVar3222 + ", beforeCount: " + j2222 + ", afterCount: " + j322);
                    cqbdVarA2222.r();
                    fdap fdapVar222 = this.d;
                    ekgbVar222.getClass();
                    fdapVar222.invoke(ekgbVar222);
                    ekgbVar222.getClass();
                    ArrayList arrayList222 = new ArrayList(fcva.p(ekgbVar222, 10));
                    int i4222 = 0;
                    while (r0.hasNext()) {
                    }
                    dzubVar = dzubVarD;
                    ovyVar = new owb(arrayList222, ajowVar2222, ajowVar3222, (int) j2222, (int) j322);
                    this.b.f(dzubVar, ajfo.y, null, dzua.SUCCESS);
                    th2 = null;
                    r5 = obj4;
                    return ovyVar;
                }
                if (i2 == 2) {
                    dzub dzubVar3 = ctnqVar.e;
                    eieu eieuVar5 = ctnqVar.f;
                    Object obj6 = ctnqVar.a;
                    fctl.b(objC);
                    dzubVarD = dzubVar3;
                    obj2 = obj6;
                    eieuVar2 = eieuVar5;
                    objC.getClass();
                    ajppVar = (ajpp) objC;
                    ovxVar2 = obj2;
                    obj4 = eieuVar2;
                    long j3222 = ajppVar.c;
                    if (j3222 <= 0) {
                    }
                    long j22222 = ajppVar.b;
                    ctnp ctnpVar2222 = new ctnp(j22222 <= 0 ? this.e.a(Integer.valueOf(((int) j22222) - 1)) : null, ajowVarA);
                    ajow ajowVar22222 = ctnpVar2222.a;
                    ajow ajowVar32222 = ctnpVar2222.b;
                    cqbd cqbdVarA22222 = a(ovxVar2);
                    ekgb ekgbVar2222 = ajppVar.a;
                    cqbdVarA22222.I("got " + ekgbVar2222.size() + " contacts. prev: " + ajowVar22222 + ", next: " + ajowVar32222 + ", beforeCount: " + j22222 + ", afterCount: " + j3222);
                    cqbdVarA22222.r();
                    fdap fdapVar2222 = this.d;
                    ekgbVar2222.getClass();
                    fdapVar2222.invoke(ekgbVar2222);
                    ekgbVar2222.getClass();
                    ArrayList arrayList2222 = new ArrayList(fcva.p(ekgbVar2222, 10));
                    int i42222 = 0;
                    while (r0.hasNext()) {
                    }
                    dzubVar = dzubVarD;
                    ovyVar = new owb(arrayList2222, ajowVar22222, ajowVar32222, (int) j22222, (int) j3222);
                    this.b.f(dzubVar, ajfo.y, null, dzua.SUCCESS);
                    th2 = null;
                    r5 = obj4;
                    return ovyVar;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dzub dzubVar4 = ctnqVar.e;
                eieu eieuVar6 = ctnqVar.f;
                Object obj7 = ctnqVar.a;
                fctl.b(objC);
                dzubVarD = dzubVar4;
                obj3 = obj7;
                eieuVar = eieuVar6;
                objC.getClass();
                ajppVar = (ajpp) objC;
                ovxVar2 = obj3;
                obj4 = eieuVar;
                long j32222 = ajppVar.c;
                ajow ajowVarA = j32222 <= 0 ? this.e.a(Integer.valueOf(((int) ajppVar.b) + ajppVar.a.size())) : null;
                long j222222 = ajppVar.b;
                ctnp ctnpVar22222 = new ctnp(j222222 <= 0 ? this.e.a(Integer.valueOf(((int) j222222) - 1)) : null, ajowVarA);
                ajow ajowVar222222 = ctnpVar22222.a;
                ajow ajowVar322222 = ctnpVar22222.b;
                cqbd cqbdVarA222222 = a(ovxVar2);
                ekgb ekgbVar22222 = ajppVar.a;
                cqbdVarA222222.I("got " + ekgbVar22222.size() + " contacts. prev: " + ajowVar222222 + ", next: " + ajowVar322222 + ", beforeCount: " + j222222 + ", afterCount: " + j32222);
                cqbdVarA222222.r();
                fdap fdapVar22222 = this.d;
                ekgbVar22222.getClass();
                fdapVar22222.invoke(ekgbVar22222);
                ekgbVar22222.getClass();
                ArrayList arrayList22222 = new ArrayList(fcva.p(ekgbVar22222, 10));
                int i422222 = 0;
                for (Object obj8 : ekgbVar22222) {
                    try {
                        int i5 = i422222 + 1;
                        if (i422222 < 0) {
                            fcva.m();
                        }
                        ajou ajouVar = (ajou) obj8;
                        dzubVar = dzubVarD;
                        long j4 = i422222 + j222222;
                        try {
                            ajouVar.getClass();
                            arrayList22222.add(new ctnv(ajouVar, (int) j4));
                            dzubVarD = dzubVar;
                            i422222 = i5;
                        } catch (Exception e4) {
                            e = e4;
                            dzubVarD = dzubVar;
                            cqbd cqbdVarE22 = a.e();
                            cqbdVarE22.A("pagingKey", ovxVar2.a());
                            cqbdVarE22.y("size", ovxVar2.b);
                            cqbdVarE22.I("couldn't load contacts");
                            cqbdVarE22.s(e);
                            ovyVar = new ovy(e);
                            th2 = null;
                            this.b.f(dzubVarD, ajfo.y, null, dzua.SUCCESS);
                            r5 = obj4;
                            return ovyVar;
                        } catch (Throwable th6) {
                            th = th6;
                            dzubVarD = dzubVar;
                            ovxVar2 = dzubVarD;
                            this.b.f(ovxVar2, ajfo.y, null, dzua.SUCCESS);
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        cqbd cqbdVarE222 = a.e();
                        cqbdVarE222.A("pagingKey", ovxVar2.a());
                        cqbdVarE222.y("size", ovxVar2.b);
                        cqbdVarE222.I("couldn't load contacts");
                        cqbdVarE222.s(e);
                        ovyVar = new ovy(e);
                        th2 = null;
                        this.b.f(dzubVarD, ajfo.y, null, dzua.SUCCESS);
                        r5 = obj4;
                        return ovyVar;
                    } catch (Throwable th7) {
                        th = th7;
                        ovxVar2 = dzubVarD;
                        this.b.f(ovxVar2, ajfo.y, null, dzua.SUCCESS);
                        throw th;
                    }
                }
                dzubVar = dzubVarD;
                ovyVar = new owb(arrayList22222, ajowVar222222, ajowVar322222, (int) j222222, (int) j32222);
                this.b.f(dzubVar, ajfo.y, null, dzua.SUCCESS);
                th2 = null;
                r5 = obj4;
                return ovyVar;
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            H = obj4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.owd
    public final boolean d() {
        return true;
    }
}
