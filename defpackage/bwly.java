package defpackage;

import j$.util.DesugarCollections;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwly extends fcyz implements fdat {
    int a;
    final /* synthetic */ bwlz b;
    final /* synthetic */ Set c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwly(bwlz bwlzVar, Set set, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bwlzVar;
        this.c = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwly) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007e, code lost:
    
        if (r8 == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            obj.getClass();
            return obj;
        }
        bwlv bwlvVar = (bwlv) this.b.b.b();
        Set set = this.c;
        bwma bwmaVar = (bwma) bwmd.a.createBuilder();
        bwmaVar.getClass();
        DesugarCollections.unmodifiableList(((bwmd) bwmaVar.instance).b).getClass();
        bwmaVar.copyOnWrite();
        bwmd bwmdVar = (bwmd) bwmaVar.instance;
        evtg evtgVar = bwmdVar.b;
        if (!evtgVar.c()) {
            bwmdVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(set, bwmdVar.b);
        evsn evsnVarBuild = bwmaVar.build();
        evsnVarBuild.getClass();
        eiju eijuVarB = ((cazj) bwlvVar.a.b()).b(cbcu.f("encrypted_message_delete", (bwmd) evsnVarBuild));
        this.a = 1;
        obj = fdxs.c(eijuVarB, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        eiju eijuVarB2 = ((cazi) obj).b();
        eijuVarB2.getClass();
        this.a = 2;
        obj = fdxs.c(eijuVarB2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bwly(this.b, this.c, fcxyVar);
    }
}
