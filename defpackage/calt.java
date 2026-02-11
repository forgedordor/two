package defpackage;

import android.content.Context;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class calt {
    public static final cqce a = cqce.g("BugleCms", "CmsRestorePageExecutor");
    private static final dzfh o = new dzfh("CmsRestorePageExecutor");
    public final fdjx b;
    public final bzmo c;
    public final cogw d;
    public final Context e;
    public final fcsu f;
    public final appc g;
    public final aurx h;
    public final bzaa i;
    public final bykl j;
    public final cajw k;
    public final fcsu l;
    public final bmra m;
    public final String n;
    private final dzpl p;
    private final aikp q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public calt(fdjx fdjxVar, bzmo bzmoVar, cogw cogwVar, Context context, fcsu fcsuVar, appc appcVar, aurx aurxVar, dzpl dzplVar, aikp aikpVar, bzaa bzaaVar, bykl byklVar, cajw cajwVar, fcsu fcsuVar2, bmra bmraVar, String str) {
        this.b = fdjxVar;
        this.c = bzmoVar;
        this.d = cogwVar;
        this.e = context;
        this.f = fcsuVar;
        this.g = appcVar;
        this.h = aurxVar;
        this.p = dzplVar;
        this.q = aikpVar;
        this.i = bzaaVar;
        this.j = byklVar;
        this.k = cajwVar;
        this.l = fcsuVar2;
        this.m = bmraVar;
        this.n = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0024 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r11 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009d, code lost:
    
        if (r11 != r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, Optional optional, boolean z, fcxy fcxyVar) throws Throwable {
        cala calaVar;
        if (fcxyVar instanceof cala) {
            calaVar = (cala) fcxyVar;
            int i = calaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                calaVar.d = i - Integer.MIN_VALUE;
            } else {
                calaVar = new cala(this, fcxyVar);
            }
        }
        Object objA = calaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = calaVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                bykl byklVar = this.j;
                if (byklVar.c()) {
                    eiju eijuVarA = byklVar.a(ekfv.a(list), optional, z);
                    eijuVarA.getClass();
                    calaVar.a = list;
                    calaVar.d = 1;
                    objA = fdxs.c(eijuVarA, calaVar);
                    list = list;
                } else {
                    cakw cakwVar = new cakw(new cakz(new fdpr(list), this));
                    calaVar.d = 2;
                    objA = fdqb.a(cakwVar, new ArrayList(), calaVar);
                }
                return fcylVar;
            }
            if (i2 == 1) {
                Object obj = calaVar.a;
                fctl.b(objA);
                list = obj;
                objA.getClass();
                return (Map) objA;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            Iterable<fcti> iterable = (Iterable) objA;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
            for (fcti fctiVar : iterable) {
                Object obj2 = fctiVar.a;
                Throwable thC = fctk.c(((fctk) fctiVar.b).a);
                thC.getClass();
                if (!(thC instanceof Exception)) {
                    throw thC;
                }
                fcti fctiVar2 = new fcti(obj2, thC);
                linkedHashMap.put(fctiVar2.a, fctiVar2.b);
            }
            return linkedHashMap;
        } catch (Exception e) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashMap2.put(it.next(), e);
            }
            return linkedHashMap2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x006d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0022 */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        if (r0 == r7) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v3, types: [cajw] */
    /* JADX WARN: Type inference failed for: r11v0, types: [calt] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [cajn] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, Optional optional, cajn cajnVar, fcxy fcxyVar) throws Throwable {
        calc calcVar;
        Exception exc;
        eieu eieuVarH;
        cajn cajnVar2;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof calc) {
            calcVar = (calc) fcxyVar;
            int i = calcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                calcVar.d = i - Integer.MIN_VALUE;
            } else {
                calcVar = new calc(this, fcxyVar);
            }
        }
        calc calcVar2 = calcVar;
        Object objA = calcVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = calcVar2.d;
        ?? r3 = 1;
        try {
        } catch (Exception e) {
            e = e;
            exc = e;
            ?? r0 = this.k;
            calcVar2.a = exc;
            calcVar2.e = null;
            calcVar2.d = 2;
            objA = r0.a(exc, r3, calcVar2);
        }
        if (i2 == 0) {
            fctl.b(objA);
            try {
                eieuVarH = eiiy.h("restorePageFromCmsToBugleDb");
            } catch (Exception e2) {
                e = e2;
                r3 = cajnVar;
                exc = e;
                ?? r02 = this.k;
                calcVar2.a = exc;
                calcVar2.e = null;
                calcVar2.d = 2;
                objA = r02.a(exc, r3, calcVar2);
            }
            try {
                calcVar2.a = cajnVar;
                calcVar2.e = eieuVarH;
                calcVar2.d = 1;
                objA = c(new calr(this, optional, cajnVar, str, null), calcVar2);
                if (objA != fcylVar) {
                    cajnVar2 = cajnVar;
                    eieuVar = eieuVarH;
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                r3 = cajnVar;
                th = th;
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            exc = (Exception) calcVar2.a;
            fctl.b(objA);
            String str2 = this.n;
            fcsu fcsuVar = this.l;
            cpyz cpyzVar = (cpyz) objA;
            ((ains) fcsuVar.b()).e(cakn.a(str2), 2);
            if (cpyzVar == cpyz.NO_RETRY) {
                cqbd cqbdVarB = a.b();
                cqbdVarB.I("Fatal error while restoring page");
                cqbdVarB.A("typeName", str2);
                cqbdVarB.s(exc);
                return new cakq(exc);
            }
            cqbd cqbdVarB2 = a.b();
            cqbdVarB2.I("Retriable error while restoring page");
            cqbdVarB2.A("typeName", str2);
            cqbdVarB2.s(exc);
            return new caks(exc);
        }
        eieuVar = calcVar2.e;
        cajnVar2 = (cajn) calcVar2.a;
        try {
            fctl.b(objA);
            cajnVar2 = cajnVar2;
        } catch (Throwable th3) {
            th = th3;
            eieuVarH = eieuVar;
            r3 = cajnVar2;
            th = th;
            try {
                throw th;
            } catch (Throwable th4) {
                fczl.a(eieuVarH, th);
                throw th4;
            }
        }
        cakt caktVar = (cakt) objA;
        fczl.a(eieuVar, null);
        return caktVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        calb calbVar;
        if (fcxyVar instanceof calb) {
            calbVar = (calb) fcxyVar;
            int i = calbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                calbVar.c = i - Integer.MIN_VALUE;
            } else {
                calbVar = new calb(this, fcxyVar);
            }
        }
        Object objInvoke = calbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = calbVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                this.p.f(o);
                calbVar.c = 1;
                objInvoke = fdapVar.invoke(calbVar);
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objInvoke);
            }
            return objInvoke;
        } finally {
            this.p.k(o, this.q.b());
        }
    }
}
