package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avie extends cayv {
    public static final eksp a = eksp.c("BugleContacts");
    public final cmfo b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final byeq g;
    private final fdjx h;
    private final fcyh i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avie(fdjx fdjxVar, fcyh fcyhVar, byeq byeqVar, cmfo cmfoVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        byeqVar.getClass();
        cmfoVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.h = fdjxVar;
        this.i = fcyhVar;
        this.g = byeqVar;
        this.b = cmfoVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.j = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        Object objE = avbs.f.e();
        objE.getClass();
        caxzVarL.c(((Number) objE).intValue());
        caxzVarL.f(pza.a);
        Object objE2 = avbs.g.e();
        objE2.getClass();
        caxzVarL.g(((Number) objE2).longValue());
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("ScheduleDeleteAndImportContactsHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = evrl.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ((evrl) evuhVar).getClass();
        return auvw.c(this.h, fcyi.a, fdjz.a, new avid(this, cayyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) {
        avic avicVar;
        ArrayList<avgs> arrayList;
        if (fcxyVar instanceof avic) {
            avicVar = (avic) fcxyVar;
            int i = avicVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                avicVar.d = i - Integer.MIN_VALUE;
            } else {
                avicVar = new avic(this, fcxyVar);
            }
        }
        Object obj = avicVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = avicVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList2 = new ArrayList();
            fcyh fcyhVarA = eicg.a(this.i);
            avib avibVar = new avib(null, arrayList2);
            avicVar.a = arrayList2;
            avicVar.d = 1;
            if (fdin.a(fcyhVarA, avibVar, avicVar) == fcylVar) {
                return fcylVar;
            }
            arrayList = arrayList2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = avicVar.a;
            fctl.b(obj);
            arrayList = obj2;
        }
        ArrayList arrayList3 = new ArrayList(fcva.p(arrayList, 10));
        for (avgs avgsVar : arrayList) {
            int size = arrayList.size();
            avgsVar.copyOnWrite();
            avgt avgtVar = (avgt) avgsVar.instance;
            avgt avgtVar2 = avgt.a;
            avgtVar.d = size;
            arrayList3.add((avgt) avgsVar.build());
        }
        return ekfv.a(arrayList3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        Object objB = this.d.b();
        objB.getClass();
        avbu.a((ains) objB, 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        fcsu fcsuVar = this.e;
        dzuc dzucVar = (dzuc) fcsuVar.b();
        dzfh dzfhVar = avbv.g;
        dzua dzuaVar = dzua.ERROR;
        dzucVar.g(dzfhVar, null, null, dzuaVar);
        ((dzuc) fcsuVar.b()).g(avbv.h, null, null, dzuaVar);
        ((awlc) this.j.b()).d(new Consumer() { // from class: avhy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                avhc avhcVar = (avhc) obj;
                eksp ekspVar = avie.a;
                avhcVar.getClass();
                avhcVar.b();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
