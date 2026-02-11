package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atsl extends fcyz implements fdat {
    int a;
    final /* synthetic */ atsm b;
    final /* synthetic */ auey c;
    final /* synthetic */ ConversationIdType d;
    final /* synthetic */ audr e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atsl(atsm atsmVar, auey aueyVar, ConversationIdType conversationIdType, audr audrVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = atsmVar;
        this.c = aueyVar;
        this.d = conversationIdType;
        this.e = audrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((atsl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (r1.b.a(r5, r2, r4) == r0) goto L16;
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
            return cbcw.i();
        }
        atsm atsmVar = this.b;
        aubq aubqVar = this.c.l;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        eiju eijuVarI = atsmVar.a.i(aubqVar, this.d);
        eijuVarI.getClass();
        this.a = 1;
        obj = fdxs.c(eijuVarI, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        atsm atsmVar2 = this.b;
        atrj atrjVar = (atrj) obj;
        atrjVar.getClass();
        audr audrVar = this.e;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new atsl(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
