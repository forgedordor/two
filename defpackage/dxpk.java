package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxpk {
    public static final eksp a = eksp.c("GnpSdk");
    public final dxgy b;
    public final ejwi c;
    public final ejwi d;
    public final dxnh e;
    public final fcyh f;
    public final Context g;
    public final dxtx h;
    public final fcsu i;
    private final dxui j;
    private final fcyh k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxpk(dxgy dxgyVar, dxui dxuiVar, ejwi ejwiVar, ejwi ejwiVar2, dxnh dxnhVar, fcyh fcyhVar, fcyh fcyhVar2, Context context, dxtx dxtxVar, fcsu fcsuVar) {
        dxuiVar.getClass();
        dxnhVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        context.getClass();
        dxtxVar.getClass();
        fcsuVar.getClass();
        this.b = dxgyVar;
        this.j = dxuiVar;
        this.c = ejwiVar;
        this.d = ejwiVar2;
        this.e = dxnhVar;
        this.k = fcyhVar;
        this.f = fcyhVar2;
        this.g = context;
        this.h = dxtxVar;
        this.i = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dxhe dxheVar, ekhx ekhxVar, dxvw dxvwVar, dxha dxhaVar, fcxy fcxyVar) {
        dxpj dxpjVar;
        Object obj;
        evgc evgcVar;
        evgc evgcVar2;
        evgc evgcVar3;
        Object obj2;
        String strP;
        if (fcxyVar instanceof dxpj) {
            dxpjVar = (dxpj) fcxyVar;
            int i = dxpjVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxpjVar.f = i - Integer.MIN_VALUE;
            } else {
                dxpjVar = new dxpj(this, fcxyVar);
            }
        }
        Object objB = dxpjVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dxpjVar.f;
        if (i2 == 0) {
            fctl.b(objB);
            evgc evgcVarA = evgb.a((evfw) evfx.a.createBuilder());
            dxheVar.s();
            dxpjVar.a = dxheVar;
            dxpjVar.b = ekhxVar;
            dxpjVar.c = dxhaVar;
            dxpjVar.g = evgcVarA;
            dxpjVar.h = evgcVarA;
            dxpjVar.f = 1;
            Object objB2 = dxvwVar.b();
            if (objB2 != fcylVar) {
                obj = dxheVar;
                evgcVar = evgcVarA;
                objB = objB2;
                evgcVar2 = evgcVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evgcVar = dxpjVar.h;
            evgcVar3 = dxpjVar.g;
            evgcVar2 = (evgc) dxpjVar.c;
            dxhaVar = (dxha) dxpjVar.b;
            obj2 = dxpjVar.a;
            fctl.b(objB);
            evhf evhfVar = (evhf) objB;
            evhfVar.getClass();
            evfw evfwVar = evgcVar.a;
            evfwVar.copyOnWrite();
            evfx evfxVar = (evfx) evfwVar.instance;
            evfx evfxVar2 = evfx.a;
            evfxVar.f = evhfVar;
            evfxVar.b |= 4;
            dxhe dxheVar2 = (dxhe) obj2;
            strP = dxheVar2.p();
            if (strP != null && strP.length() != 0) {
                evfw evfwVar2 = evgcVar3.a;
                evfwVar2.copyOnWrite();
                evfx evfxVar3 = (evfx) evfwVar2.instance;
                evfxVar3.b |= 16;
                evfxVar3.g = strP;
            }
            dxhaVar.a();
            String strValueOf = String.valueOf(dxheVar2.e());
            strValueOf.getClass();
            evfw evfwVar3 = evgcVar3.a;
            evfwVar3.copyOnWrite();
            evfx evfxVar4 = (evfx) evfwVar3.instance;
            evfxVar4.b |= 32;
            evfxVar4.h = strValueOf;
            return evgcVar2.a();
        }
        evgcVar = dxpjVar.h;
        evgc evgcVar4 = dxpjVar.g;
        dxhaVar = (dxha) dxpjVar.c;
        ekhx ekhxVar2 = (ekhx) dxpjVar.b;
        obj = dxpjVar.a;
        fctl.b(objB);
        evgcVar2 = evgcVar4;
        ekhxVar = ekhxVar2;
        List list = (List) objB;
        if (list == null && dxhaVar.a()) {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            evfw evfwVar4 = evgcVar.a;
            DesugarCollections.unmodifiableList(((evfx) evfwVar4.instance).e).getClass();
            evfwVar4.copyOnWrite();
            evfx evfxVar5 = (evfx) evfwVar4.instance;
            evtg evtgVar = evfxVar5.e;
            if (!evtgVar.c()) {
                evfxVar5.e = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(list, evfxVar5.e);
        }
        dxui dxuiVar = this.j;
        dxvi dxviVarS = ((dxhe) obj).s();
        dxpjVar.a = obj;
        dxpjVar.b = dxhaVar;
        dxpjVar.c = evgcVar2;
        dxpjVar.g = evgcVar;
        dxpjVar.h = evgcVar;
        dxpjVar.f = 2;
        objB = dxuiVar.b(dxviVarS, ekhxVar, dxhaVar, dxpjVar);
        if (objB != fcylVar) {
            evgcVar3 = evgcVar;
            obj2 = obj;
            evhf evhfVar2 = (evhf) objB;
            evhfVar2.getClass();
            evfw evfwVar5 = evgcVar.a;
            evfwVar5.copyOnWrite();
            evfx evfxVar6 = (evfx) evfwVar5.instance;
            evfx evfxVar22 = evfx.a;
            evfxVar6.f = evhfVar2;
            evfxVar6.b |= 4;
            dxhe dxheVar22 = (dxhe) obj2;
            strP = dxheVar22.p();
            if (strP != null) {
                evfw evfwVar22 = evgcVar3.a;
                evfwVar22.copyOnWrite();
                evfx evfxVar32 = (evfx) evfwVar22.instance;
                evfxVar32.b |= 16;
                evfxVar32.g = strP;
            }
            dxhaVar.a();
            String strValueOf2 = String.valueOf(dxheVar22.e());
            strValueOf2.getClass();
            evfw evfwVar32 = evgcVar3.a;
            evfwVar32.copyOnWrite();
            evfx evfxVar42 = (evfx) evfwVar32.instance;
            evfxVar42.b |= 32;
            evfxVar42.h = strValueOf2;
            return evgcVar2.a();
        }
        return fcylVar;
    }
}
