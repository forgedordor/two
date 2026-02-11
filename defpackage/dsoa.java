package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.pseudonymous.PseudonymousIdToken;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsoa implements dsna {
    public static final eksp a = eksp.c("GnpSdk");
    public final dxgg b;
    public final dxgg c;
    public final drzl d;
    public final String e;
    public final Map f;
    public final ejwi g;
    public final fcsu h;
    public final eygg i;
    public final fdjx j;
    public final fcyh k;
    private final Context l;
    private final ListenableFuture m;
    private final dsgs n;
    private final ejwi o;
    private final ejwi p;
    private final diep q;
    private final Set r;
    private final dxva s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsoa(Context context, ListenableFuture listenableFuture, dxgg dxggVar, dxgg dxggVar2, dsgs dsgsVar, drzl drzlVar, String str, ejwi ejwiVar, ejwi ejwiVar2, dxva dxvaVar, diep diepVar, Map map, Set set, ejwi ejwiVar3, fcsu fcsuVar, eygg eyggVar, fdjx fdjxVar, fcyh fcyhVar) {
        context.getClass();
        listenableFuture.getClass();
        dxggVar.getClass();
        dxggVar2.getClass();
        dsgsVar.getClass();
        drzlVar.getClass();
        str.getClass();
        ejwiVar.getClass();
        ejwiVar2.getClass();
        dxvaVar.getClass();
        diepVar.getClass();
        fcsuVar.getClass();
        eyggVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        this.l = context;
        this.m = listenableFuture;
        this.b = dxggVar;
        this.c = dxggVar2;
        this.n = dsgsVar;
        this.d = drzlVar;
        this.e = str;
        this.o = ejwiVar;
        this.p = ejwiVar2;
        this.s = dxvaVar;
        this.q = diepVar;
        this.f = map;
        this.r = set;
        this.g = ejwiVar3;
        this.h = fcsuVar;
        this.i = eyggVar;
        this.j = fdjxVar;
        this.k = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsna
    public final Object a(evje evjeVar, fcxy fcxyVar) {
        return fdin.a(this.k, new dsnx(evjeVar, this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final etgy b() {
        etgx etgxVar = (etgx) etgy.a.createBuilder();
        etgxVar.getClass();
        etgk etgkVar = (etgk) etgm.a.createBuilder();
        etgkVar.getClass();
        etgkVar.copyOnWrite();
        etgm etgmVar = (etgm) etgkVar.instance;
        etgmVar.c = 6;
        etgmVar.b |= 1;
        etgkVar.copyOnWrite();
        etgm etgmVar2 = (etgm) etgkVar.instance;
        etgmVar2.b |= 2;
        etgmVar2.d = 757365213;
        etge etgeVar = (etge) etgf.a.createBuilder();
        etgeVar.getClass();
        etgeVar.copyOnWrite();
        etgf etgfVar = (etgf) etgeVar.instance;
        etgfVar.c = 4;
        etgfVar.d = this.e;
        ejwi ejwiVar = this.o;
        if (ejwiVar.g()) {
            String strValueOf = String.valueOf(((Number) ejwiVar.c()).intValue());
            strValueOf.getClass();
            etgeVar.copyOnWrite();
            etgf etgfVar2 = (etgf) etgeVar.instance;
            etgfVar2.b |= 1;
            etgfVar2.e = strValueOf;
        }
        ejwi ejwiVar2 = this.p;
        if (ejwiVar2.g()) {
            String str = (String) ejwiVar2.c();
            etgeVar.copyOnWrite();
            etgf etgfVar3 = (etgf) etgeVar.instance;
            etgfVar3.b |= 2;
            etgfVar3.f = str;
        }
        evsn evsnVarBuild = etgeVar.build();
        evsnVarBuild.getClass();
        etgkVar.copyOnWrite();
        etgm etgmVar3 = (etgm) etgkVar.instance;
        etgmVar3.e = (etgf) evsnVarBuild;
        etgmVar3.b |= 4;
        evsn evsnVarBuild2 = etgkVar.build();
        evsnVarBuild2.getClass();
        etgxVar.copyOnWrite();
        etgy etgyVar = (etgy) etgxVar.instance;
        etgyVar.d = (etgm) evsnVarBuild2;
        etgyVar.b |= 1;
        etgr etgrVar = (etgr) etgu.a.createBuilder();
        etgrVar.getClass();
        String strA = dsbe.a(this.l);
        if (strA == null) {
            strA = "";
        }
        etgrVar.copyOnWrite();
        etgu etguVar = (etgu) etgrVar.instance;
        etguVar.b |= 4;
        etguVar.f = strA;
        etgrVar.copyOnWrite();
        etgu etguVar2 = (etgu) etgrVar.instance;
        etguVar2.g = 1;
        etguVar2.b |= 8;
        String strValueOf2 = String.valueOf(Build.VERSION.SDK_INT);
        strValueOf2.getClass();
        etgrVar.copyOnWrite();
        etgu etguVar3 = (etgu) etgrVar.instance;
        etguVar3.b |= 16;
        etguVar3.h = strValueOf2;
        etgp etgpVar = (etgp) etgq.a.createBuilder();
        etgpVar.getClass();
        String str2 = Build.BRAND;
        str2.getClass();
        etgpVar.copyOnWrite();
        etgq etgqVar = (etgq) etgpVar.instance;
        etgqVar.b = 1 | etgqVar.b;
        etgqVar.c = str2;
        String str3 = Build.DISPLAY;
        str3.getClass();
        etgpVar.copyOnWrite();
        etgq etgqVar2 = (etgq) etgpVar.instance;
        etgqVar2.b |= 2;
        etgqVar2.d = str3;
        String str4 = Build.MODEL;
        str4.getClass();
        etgpVar.copyOnWrite();
        etgq etgqVar3 = (etgq) etgpVar.instance;
        etgqVar3.b = 4 | etgqVar3.b;
        etgqVar3.e = str4;
        evsn evsnVarBuild3 = etgpVar.build();
        evsnVarBuild3.getClass();
        etgrVar.copyOnWrite();
        etgu etguVar4 = (etgu) etgrVar.instance;
        etguVar4.d = (etgq) evsnVarBuild3;
        etguVar4.c = 7;
        String strE = fbdp.a.get().e();
        if (strE.length() != 0) {
            etgrVar.copyOnWrite();
            etgu etguVar5 = (etgu) etgrVar.instance;
            etguVar5.b |= 2;
            etguVar5.e = strE;
        }
        evsn evsnVarBuild4 = etgrVar.build();
        evsnVarBuild4.getClass();
        etgxVar.copyOnWrite();
        etgy etgyVar2 = (etgy) etgxVar.instance;
        etgyVar2.e = (etgu) evsnVarBuild4;
        etgyVar2.b |= 2;
        return etgv.a(etgxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0122, code lost:
    
        if (r12 == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ListenableFuture listenableFuture, etgy etgyVar, String str, evje evjeVar, fcxy fcxyVar) throws Throwable {
        dsnn dsnnVar;
        String str2;
        dxft dxftVar;
        if (fcxyVar instanceof dsnn) {
            dsnnVar = (dsnn) fcxyVar;
            int i = dsnnVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsnnVar.d = i - Integer.MIN_VALUE;
            } else {
                dsnnVar = new dsnn(this, fcxyVar);
            }
        }
        Object objC = dsnnVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dsnnVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            dsnnVar.a = etgyVar;
            dsnnVar.e = str;
            dsnnVar.f = evjeVar;
            dsnnVar.d = 1;
            objC = fdxs.c(listenableFuture, dsnnVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            evjeVar = dsnnVar.f;
            str = dsnnVar.e;
            etgyVar = (etgy) dsnnVar.a;
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return dxfv.a((List) objC, a);
            }
            str2 = (String) dsnnVar.a;
            fctl.b(objC);
            dxftVar = (dxft) objC;
            if (dxftVar instanceof dxfx) {
                if (dxftVar instanceof dxfo) {
                    return (dxfo) dxftVar;
                }
                throw new fctg();
            }
            ethn ethnVar = (ethn) ((dxfx) dxftVar).a;
            ArrayList arrayList = new ArrayList();
            fdjx fdjxVar = this.j;
            arrayList.add(fdil.c(fdjxVar, null, new dsno(this, str2, null), 3));
            Set set = this.r;
            ArrayList arrayList2 = new ArrayList(fcva.p(set, 10));
            ekqg ekqgVarListIterator = ((ekph) set).listIterator();
            while (ekqgVarListIterator.hasNext()) {
                arrayList2.add(fdil.c(fdjxVar, null, new dsnp((dstf) ekqgVarListIterator.next(), str2, ethnVar, null), 3));
            }
            arrayList.addAll(arrayList2);
            arrayList.add(fdil.c(fdjxVar, null, new dsnq(this, ethnVar, str2, null), 3));
            dsnnVar.a = null;
            dsnnVar.d = 3;
            objC = fdii.a(arrayList, dsnnVar);
        }
        ethc ethcVar = (ethc) ethh.a.createBuilder();
        ethcVar.getClass();
        etgyVar.getClass();
        ethcVar.copyOnWrite();
        ethh ethhVar = (ethh) ethcVar.instance;
        ethhVar.c = etgyVar;
        ethhVar.b |= 1;
        DesugarCollections.unmodifiableList(ethhVar.d).getClass();
        Collection collectionValues = ((Map) objC).values();
        collectionValues.getClass();
        ethcVar.copyOnWrite();
        ethh ethhVar2 = (ethh) ethcVar.instance;
        evtg evtgVar = ethhVar2.d;
        if (!evtgVar.c()) {
            ethhVar2.d = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(collectionValues, ethhVar2.d);
        evsn evsnVarBuild = ethcVar.build();
        evsnVarBuild.getClass();
        dsnnVar.a = str;
        dsnnVar.e = null;
        dsnnVar.f = null;
        dsnnVar.d = 2;
        objC = this.n.a((ethh) evsnVarBuild, str, evjeVar, dsnnVar);
        if (objC != fcylVar) {
            str2 = str;
            dxftVar = (dxft) objC;
            if (dxftVar instanceof dxfx) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(evje evjeVar, fcxy fcxyVar) throws Throwable {
        dsny dsnyVar;
        if (fcxyVar instanceof dsny) {
            dsnyVar = (dsny) fcxyVar;
            int i = dsnyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsnyVar.c = i - Integer.MIN_VALUE;
            } else {
                dsnyVar = new dsny(this, fcxyVar);
            }
        }
        dsny dsnyVar2 = dsnyVar;
        Object objC = dsnyVar2.a;
        Object obj = fcyl.a;
        int i2 = dsnyVar2.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.s.a();
            dsnyVar2.d = evjeVar;
            dsnyVar2.c = 1;
            objC = fdxs.c(listenableFutureA, dsnyVar2);
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        evjeVar = dsnyVar2.d;
        fctl.b(objC);
        evje evjeVar2 = evjeVar;
        String str = ((PseudonymousIdToken) objC).a;
        if (str == null) {
            ((eksl) a.j()).q("Not syncing signed out user - token is null - can happen if device just started");
            return new dxfx(fctx.a);
        }
        ListenableFuture listenableFutureC = ((dski) this.b.a(null)).c();
        listenableFutureC.getClass();
        etgx etgxVar = (etgx) b().toBuilder();
        etgxVar.getClass();
        etgxVar.copyOnWrite();
        ((etgy) etgxVar.instance).c = str;
        etgy etgyVarA = etgv.a(etgxVar);
        dsnyVar2.d = null;
        dsnyVar2.c = 2;
        Object objC2 = c(listenableFutureC, etgyVarA, null, evjeVar2, dsnyVar2);
        return objC2 == obj ? obj : objC2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dsnz dsnzVar;
        if (fcxyVar instanceof dsnz) {
            dsnzVar = (dsnz) fcxyVar;
            int i = dsnzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsnzVar.c = i - Integer.MIN_VALUE;
            } else {
                dsnzVar = new dsnz(this, fcxyVar);
            }
        }
        Object objC = dsnzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsnzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFuture = this.m;
            dsnzVar.c = 1;
            objC = fdxs.c(listenableFuture, dsnzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        SharedPreferences.Editor editorEdit = ((SharedPreferences) objC).edit();
        editorEdit.putString("SYNC_LANGUAGE", dsbe.a(this.l)).putLong("LAST_SYNC_TIME", this.q.f().toEpochMilli());
        editorEdit.apply();
        return new dxfx(fctx.a);
    }
}
